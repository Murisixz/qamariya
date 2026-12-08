// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.scene

import android.annotation.SuppressLint
import android.net.Uri
import android.os.Handler
import android.os.Looper
import android.webkit.JavascriptInterface
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.navigation.NavHostController
import androidx.webkit.WebViewAssetLoader
import io.github.qamariya.BuildConfig
import io.github.qamariya.data.LoadedBook
import io.github.qamariya.format.Block
import io.github.qamariya.format.Lesson
import io.github.qamariya.format.RichText
import io.github.qamariya.format.flatten
import io.github.qamariya.ui.SceneRoute
import io.github.qamariya.ui.back
import io.github.qamariya.ui.common.LoadingState
import io.github.qamariya.ui.common.MessageState
import io.github.qamariya.ui.common.QTopBar
import io.github.qamariya.ui.common.WithBook
import io.github.qamariya.ui.theme.LocalDigits
import io.github.qamariya.ui.theme.Palette
import org.json.JSONObject
import java.io.ByteArrayInputStream

/** Scene and model blocks of a lesson, in reading order (the index used by [SceneRoute]). */
fun Lesson.viewables(): List<Block> = blocks.flatten().filter { it is Block.Scene3D || it is Block.Model3D }

private const val HOST = "appassets.androidplatform.net"
private val NIGHT = Color(0xFF0E1626)

@Composable
fun SceneScreen(nav: NavHostController, route: SceneRoute) {
    WithBook(route.bookId, onBack = { nav.back() }) { lb ->
        val lesson = lb.book.lesson(route.lessonId)
        val block = lesson?.viewables()?.getOrNull(route.index)
        Column(Modifier.fillMaxSize().background(NIGHT)) {
            val title = when (block) { is Block.Scene3D -> block.title; is Block.Model3D -> block.title; else -> null }
            QTopBar(title?.let { RichText.plain(it) } ?: "مشهد ثلاثي الأبعاد", subtitle = lesson?.title, onBack = { nav.back() }, container = NIGHT, content = Palette.Gypsum)
            if (block == null) {
                Surface(color = MaterialTheme.colorScheme.background) { MessageState("المشهد غير موجود", "ربما تغيّر الكتاب بعد تحديثه.") }
            } else {
                SceneView(lb, block, Modifier.fillMaxSize().navigationBarsPadding())
            }
        }
    }
}

private sealed interface SceneState {
    data object Loading : SceneState
    data object Ready : SceneState
    data class Failed(val message: String) : SceneState
}

/** Receives events from the page. Called on a WebView thread. */
class SceneBridge(private val onEvent: (String, String) -> Unit) {
    private val main = Handler(Looper.getMainLooper())
    @JavascriptInterface
    fun onEvent(type: String, json: String) { main.post { onEvent.invoke(type, json) } }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun SceneView(lb: LoadedBook, block: Block, modifier: Modifier = Modifier) {
    val digits = if (LocalDigits.current.eastern) "eastern" else "western"
    var state by remember(block) { mutableStateOf<SceneState>(SceneState.Loading) }
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    var webView by remember { mutableStateOf<WebView?>(null) }

    // A scene stored in the package is fetched by the page itself; inline scenes and plain models are handed over once the page is ready.
    val (src, inline) = remember(block) {
        when (block) {
            is Block.Scene3D -> if (block.scenePath != null) block.scenePath to null else null to block.inlineJson
            is Block.Model3D -> null to JSONObject().apply {
                put("format", "qscene"); put("version", 1); put("title", block.title ?: "")
                put("camera", JSONObject().put("autoRotate", block.autoRotate))
                put("environment", JSONObject().put("background", "#0E1626").put("light", "studio"))
                put("objects", org.json.JSONArray().put(JSONObject().put("type", "model").put("src", block.src).put("animation", true)))
            }.toString()
            else -> null to null
        }
    }

    Box(modifier) {
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { ctx ->
                WebView.setWebContentsDebuggingEnabled(BuildConfig.DEBUG)
                val loader = WebViewAssetLoader.Builder()
                    .setDomain(HOST)
                    .addPathHandler("/assets/", WebViewAssetLoader.AssetsPathHandler(ctx))
                    .addPathHandler("/book/", WebViewAssetLoader.InternalStoragePathHandler(ctx, lb.dir))
                    .build()
                WebView(ctx).apply {
                    // Exact size, not WRAP_CONTENT: otherwise Chromium may size the CSS viewport from
                    // the content and `vh` units collapse to zero.
                    layoutParams = android.view.ViewGroup.LayoutParams(android.view.ViewGroup.LayoutParams.MATCH_PARENT, android.view.ViewGroup.LayoutParams.MATCH_PARENT)
                    setBackgroundColor(android.graphics.Color.parseColor("#0E1626"))
                    settings.javaScriptEnabled = true
                    settings.allowFileAccess = false
                    settings.allowContentAccess = false
                    settings.domStorageEnabled = false
                    settings.setGeolocationEnabled(false)
                    settings.mediaPlaybackRequiresUserGesture = true
                    settings.builtInZoomControls = false
                    settings.setSupportZoom(false)
                    addJavascriptInterface(SceneBridge { type, json ->
                        when (type) {
                            "ready" -> state = SceneState.Ready
                            "error" -> state = SceneState.Failed(runCatching { JSONObject(json).optString("message") }.getOrNull().orEmpty())
                            "waiting" -> if (inline != null) evaluateJavascript("window.QScene.load(${JSONObject.quote(inline)}, '/book/')", null)
                        }
                    }, "QamariyaHost")
                    webViewClient = object : WebViewClient() {
                        override fun shouldInterceptRequest(view: WebView, request: WebResourceRequest): WebResourceResponse? {
                            val url = request.url
                            if (url.host == HOST) loader.shouldInterceptRequest(url)?.let { return it }
                            // Everything else is refused: scenes work entirely offline and never reach the network.
                            return WebResourceResponse("text/plain", "utf-8", 403, "Forbidden", emptyMap(), ByteArrayInputStream(ByteArray(0)))
                        }
                        override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest) = true
                        override fun onPageFinished(view: WebView, url: String?) {
                            if (src == null && inline == null) state = SceneState.Failed("لا يحتوي هذا العنصر على مشهد.")
                        }
                    }
                    val q = StringBuilder("https://$HOST/assets/qscene/index.html?digits=$digits")
                    if (src != null) q.append("&src=").append(Uri.encode("/book/$src", "/")).append("&base=").append(Uri.encode("/book/", "/"))
                    loadUrl(q.toString())
                    webView = this
                }
            },
        )
        when (val s = state) {
            SceneState.Loading -> Box(Modifier.fillMaxSize().background(NIGHT)) { androidx.compose.runtime.CompositionLocalProvider(androidx.compose.material3.LocalContentColor provides Palette.Gypsum) { LoadingState("جارٍ تجهيز المشهد…") } }
            is SceneState.Failed -> Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                MessageState("تعذّر عرض المشهد", s.message.ifBlank { "حدث خطأ غير متوقع." })
            }
            SceneState.Ready -> Unit
        }
    }

    DisposableEffect(lifecycle) {
        val obs = LifecycleEventObserver { _, e ->
            when (e) {
                Lifecycle.Event.ON_PAUSE -> { webView?.onPause(); webView?.evaluateJavascript("window.QScene&&QScene.setPlaying(false)", null) }
                Lifecycle.Event.ON_RESUME -> webView?.onResume()
                else -> Unit
            }
        }
        lifecycle.addObserver(obs)
        onDispose {
            lifecycle.removeObserver(obs)
            webView?.apply { stopLoading(); removeJavascriptInterface("QamariyaHost"); destroy() }
            webView = null
        }
    }
}
