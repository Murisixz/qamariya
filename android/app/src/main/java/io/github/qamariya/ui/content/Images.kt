// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.content

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas as ACanvas
import android.graphics.Color as AColor
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import android.util.LruCache
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.caverock.androidsvg.SVG
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.io.File

/** Decodes package images (raster or SVG) at the size they are shown, with a shared memory cache. */
object ImageLoader {
    private val cache = object : LruCache<String, Bitmap>(((Runtime.getRuntime().maxMemory() / 8).coerceAtMost(96L * 1024 * 1024)).toInt()) {
        override fun sizeOf(key: String, value: Bitmap) = value.allocationByteCount
    }

    fun cached(file: File, widthPx: Int): Bitmap? = cache.get("${file.path}@${bucket(widthPx)}")

    private fun bucket(w: Int) = ((w + 255) / 256) * 256

    suspend fun load(file: File, widthPx: Int): Bitmap? = withContext(Dispatchers.IO) {
        val key = "${file.path}@${bucket(widthPx)}"
        cache.get(key)?.let { return@withContext it }
        val bmp = runCatching {
            if (file.name.endsWith(".svg", true)) decodeSvg(file, bucket(widthPx)) else decodeRaster(file, bucket(widthPx))
        }.getOrNull()
        if (bmp != null) cache.put(key, bmp)
        bmp
    }

    private fun decodeRaster(file: File, target: Int): Bitmap? {
        val o = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        BitmapFactory.decodeFile(file.path, o)
        var sample = 1
        while (o.outWidth / (sample * 2) >= target) sample *= 2
        return BitmapFactory.decodeFile(file.path, BitmapFactory.Options().apply { inSampleSize = sample })
    }

    private fun decodeSvg(file: File, target: Int): Bitmap? {
        val svg = file.inputStream().use { SVG.getFromInputStream(it) }
        val vw = svg.documentViewBox?.width() ?: svg.documentWidth.takeIf { it > 0 } ?: 300f
        val vh = svg.documentViewBox?.height() ?: svg.documentHeight.takeIf { it > 0 } ?: 200f
        val w = target.coerceAtMost(2048)
        val h = (w * vh / vw).toInt().coerceIn(1, 4096)
        svg.setDocumentWidth(w.toFloat()); svg.setDocumentHeight(h.toFloat())
        val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        svg.renderToCanvas(ACanvas(bmp))
        return bmp
    }

    fun clear() = cache.evictAll()
}

/** An image from the book package. Shows a calm placeholder while decoding. */
@Composable
fun PackageImage(file: File?, contentDescription: String?, modifier: Modifier = Modifier, contentScale: ContentScale = ContentScale.FillWidth, fallbackRatio: Float = 1.5f) {
    BoxWithConstraints(modifier) {
        val widthPx = with(LocalDensity.current) { maxWidth.toPx().toInt().coerceAtLeast(64) }
        val bmp by produceState<ImageBitmap?>(file?.let { ImageLoader.cached(it, widthPx)?.asImageBitmap() }, file, widthPx) {
            if (value == null && file != null) value = ImageLoader.load(file, widthPx)?.asImageBitmap()
        }
        val b = bmp
        if (b != null) {
            Image(b, contentDescription, Modifier.fillMaxWidth().aspectRatio(b.width.toFloat() / b.height), contentScale = contentScale)
        } else {
            Box(Modifier.fillMaxWidth().aspectRatio(fallbackRatio).background(MaterialTheme.colorScheme.surfaceVariant), contentAlignment = Alignment.Center) {
                if (file == null) Text("الصورة غير متوفرة", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

/**
 * Renders pages of the original textbook PDF. PdfRenderer allows one open page at a time,
 * so access is serialised; rendered pages are cached by size.
 */
class PdfPages(private val file: File) : AutoCloseable {
    private val mutex = Mutex()
    private var fd: ParcelFileDescriptor? = null
    private var renderer: PdfRenderer? = null
    private val cache = object : LruCache<String, Bitmap>(((Runtime.getRuntime().maxMemory() / 6).coerceAtMost(160L * 1024 * 1024)).toInt()) {
        override fun sizeOf(key: String, value: Bitmap) = value.allocationByteCount
    }
    private val ratios = HashMap<Int, Float>()

    private fun open(): PdfRenderer {
        renderer?.let { return it }
        val f = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
        fd = f
        return PdfRenderer(f).also { renderer = it }
    }

    suspend fun pageCount(): Int = mutex.withLock { withContext(Dispatchers.IO) { open().pageCount } }

    /** Height / width of a page (1-based). */
    suspend fun ratio(page: Int): Float = ratios[page] ?: mutex.withLock {
        withContext(Dispatchers.IO) {
            val r = open()
            r.openPage((page - 1).coerceIn(0, r.pageCount - 1)).use { it.height.toFloat() / it.width }.also { ratios[page] = it }
        }
    }

    fun cached(page: Int, widthPx: Int): Bitmap? = cache.get("$page@${bucket(widthPx)}")

    private fun bucket(w: Int) = ((w + 127) / 128) * 128

    suspend fun render(page: Int, widthPx: Int): Bitmap? {
        val w = bucket(widthPx).coerceIn(128, 3200)
        val key = "$page@$w"
        cache.get(key)?.let { return it }
        return mutex.withLock {
            cache.get(key) ?: withContext(Dispatchers.IO) {
                runCatching {
                    val r = open()
                    r.openPage((page - 1).coerceIn(0, r.pageCount - 1)).use { p ->
                        ratios[page] = p.height.toFloat() / p.width
                        val h = (w * p.height.toFloat() / p.width).toInt().coerceAtLeast(1)
                        val bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
                        bmp.eraseColor(AColor.WHITE)
                        p.render(bmp, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                        cache.put(key, bmp)
                        bmp
                    }
                }.getOrNull()
            }
        }
    }

    override fun close() {
        runCatching { renderer?.close() }
        runCatching { fd?.close() }
        renderer = null; fd = null
        cache.evictAll()
    }
}

@Composable
fun SkeletonBox(modifier: Modifier = Modifier) {
    Box(modifier.fillMaxWidth().height(120.dp).background(MaterialTheme.colorScheme.surfaceVariant))
}
