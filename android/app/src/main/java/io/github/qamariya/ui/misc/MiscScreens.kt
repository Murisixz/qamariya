// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.misc

import androidx.lifecycle.compose.dropUnlessResumed
import io.github.qamariya.ui.AboutRoute
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.graphics.vector.ImageVector
import io.github.qamariya.ui.common.IconDisc
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import io.github.qamariya.BuildConfig
import io.github.qamariya.data.ReadingFont
import io.github.qamariya.data.Settings
import io.github.qamariya.data.ThemeMode
import io.github.qamariya.format.ArabicText
import io.github.qamariya.ui.GlossaryRoute
import io.github.qamariya.ui.ImageRoute
import io.github.qamariya.ui.LessonRoute
import io.github.qamariya.ui.LocalContainer
import io.github.qamariya.ui.back
import io.github.qamariya.ui.common.QCard
import io.github.qamariya.ui.common.QTopBar
import io.github.qamariya.ui.common.SectionHeader
import io.github.qamariya.ui.common.WithBook
import io.github.qamariya.ui.content.PackageImage
import io.github.qamariya.ui.content.RichText
import io.github.qamariya.ui.content.digits
import io.github.qamariya.ui.theme.Frieze
import io.github.qamariya.ui.theme.LocalReading
import io.github.qamariya.ui.theme.Palette
import io.github.qamariya.ui.theme.Q
import io.github.qamariya.ui.theme.QIcons
import io.github.qamariya.ui.theme.QamariyaWindow
import kotlinx.coroutines.launch

// ------------------------------------------------------------------ glossary

@Composable
fun GlossaryScreen(nav: NavHostController, route: GlossaryRoute) {
    WithBook(route.bookId, onBack = { nav.back() }) { lb ->
        var query by remember { mutableStateOf("") }
        val all = lb.book.glossary
        val q = ArabicText.normalize(query)
        val list = if (q.isEmpty()) all else all.filter {
            ArabicText.normalize(it.term).contains(q) || (it.en?.lowercase()?.contains(query.trim().lowercase()) == true) || ArabicText.normalize(it.definition.orEmpty()).contains(q)
        }
        Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
            QTopBar("المصطلحات العلمية", subtitle = lb.book.title, onBack = { nav.back() })
            OutlinedTextField(
                query, { query = it }, Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp), singleLine = true,
                placeholder = { Text("ابحث بالعربية أو الإنجليزية") }, leadingIcon = { Icon(QIcons.Search, null) }, shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest, focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
            )
            LazyColumn(contentPadding = PaddingValues(16.dp)) {
                if (list.isEmpty()) item { Text("لا توجد نتائج.", color = Q.colors.muted, modifier = Modifier.padding(8.dp)) }
                items(list, key = { it.term + (it.en ?: "") + (it.page ?: 0) }) { g ->
                    Column(Modifier.fillMaxWidth().clickable(enabled = g.lesson != null) { g.lesson?.let { nav.navigate(LessonRoute(lb.book.id, it)) } }.padding(vertical = 10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            RichText(g.term, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = Q.colors.teal, modifier = Modifier.weight(1f))
                            g.en?.let { Text(it, style = MaterialTheme.typography.labelLarge, color = Q.colors.muted) }
                        }
                        g.definition?.let { RichText(it, style = LocalReading.current.body, modifier = Modifier.padding(top = 2.dp)) }
                        val where = listOfNotNull(g.lesson?.let { lb.book.lesson(it)?.title }, g.page?.let { "ص ${digits(lb.pages.label(it).ifEmpty { it.toString() })}" })
                        if (where.isNotEmpty()) Text(where.joinToString(" · "), style = MaterialTheme.typography.labelSmall, color = Q.colors.muted, modifier = Modifier.padding(top = 2.dp))
                    }
                    HorizontalDivider(color = Q.colors.cardBorder)
                }
            }
        }
    }
}

// ------------------------------------------------------------------ image viewer

@Composable
fun ImageViewerScreen(nav: NavHostController, route: ImageRoute) {
    WithBook(route.bookId, onBack = { nav.back() }) { lb ->
        var scale by remember { mutableFloatStateOf(1f) }
        var offset by remember { mutableStateOf(Offset.Zero) }
        Box(Modifier.fillMaxSize().background(Color(0xFF111111))) {
            Box(
                Modifier.fillMaxSize()
                    .pointerInput(Unit) { detectTransformGestures { _, pan, zoom, _ -> scale = (scale * zoom).coerceIn(1f, 6f); offset = if (scale > 1f) offset + pan else Offset.Zero } }
                    .pointerInput(Unit) { detectTapGestures(onDoubleTap = { if (scale > 1f) { scale = 1f; offset = Offset.Zero } else scale = 2.5f }) },
                contentAlignment = Alignment.Center,
            ) {
                Box(Modifier.background(Color.White).graphicsLayer(scaleX = scale, scaleY = scale, translationX = offset.x, translationY = offset.y)) {
                    PackageImage(lb.file(route.path), route.caption, Modifier.fillMaxWidth().padding(4.dp))
                }
            }
            Column(Modifier.align(Alignment.TopCenter)) {
                QTopBar(route.caption?.let { io.github.qamariya.format.RichText.plain(it) } ?: "صورة", onBack = { nav.back() }, container = Color(0xCC111111), content = Palette.Gypsum)
            }
        }
    }
}

// ------------------------------------------------------------------ settings

@Composable
fun SettingsScreen(nav: NavHostController) {
    val c = LocalContainer.current
    val scope = rememberCoroutineScope()
    val s by c.settings.settings.collectAsStateWithLifecycle(initialValue = Settings())
    fun upd(f: (Settings) -> Settings) { scope.launch { c.settings.update(f) } }
    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        QTopBar("الإعدادات", onBack = { nav.back() })
        Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp)) {
            FreeNotice()
            Spacer(Modifier.height(12.dp))
            QCard(Modifier.fillMaxWidth()) {
                LinkRow(QIcons.Import, "تحميل التطبيق والكتب مجاناً", QLinks.BOOKS, QLinks.BOOKS_LABEL, Q.colors.teal)
                HorizontalDivider(color = Q.colors.cardBorder)
                LinkRow(QIcons.Camera, "تواصل معنا على إنستغرام", QLinks.INSTAGRAM, QLinks.INSTAGRAM_LABEL, Q.colors.saffron)
                Text("تُفتح الروابط في متصفح جهازك أو في التطبيق المناسب لها؛ قمرية نفسها لا تتصل بالإنترنت.", style = MaterialTheme.typography.bodySmall,
                    color = Q.colors.muted, modifier = Modifier.padding(top = 4.dp))
            }
            Spacer(Modifier.height(12.dp))
            IndependenceNotice()
            Spacer(Modifier.height(16.dp))
            SectionHeader("المظهر")
            Segmented(listOf("حسب النظام", "فاتح", "داكن"), ThemeMode.entries.indexOf(s.theme)) { i -> upd { it.copy(theme = ThemeMode.entries[i]) } }
            Spacer(Modifier.height(16.dp))
            SectionHeader("القراءة")
            Text("خط النص", style = MaterialTheme.typography.labelLarge, color = Q.colors.muted)
            Spacer(Modifier.height(6.dp))
            Segmented(listOf("نسخ (كلاسيكي)", "حديث"), if (s.readingFont == ReadingFont.NASKH) 0 else 1) { i -> upd { it.copy(readingFont = if (i == 0) ReadingFont.NASKH else ReadingFont.SANS) } }
            Spacer(Modifier.height(12.dp))
            Text("حجم الخط", style = MaterialTheme.typography.labelLarge, color = Q.colors.muted)
            Slider(s.textScale, { v -> upd { it.copy(textScale = v) } }, valueRange = 0.85f..1.5f, steps = 12)
            QCard(Modifier.fillMaxWidth()) {
                RichText("**مثال:** تُعطى كمية التحرك بالعلاقة \$ت = ك × ع\$ حيث ك الكتلة وع السرعة.", style = LocalReading.current.body)
            }
            Spacer(Modifier.height(16.dp))
            SectionHeader("الأرقام")
            SwitchRow("أرقام عربية مشرقية في الواجهة", "١٢٣ بدلاً من 123 في العدادات والنتائج", s.easternDigits) { v -> upd { it.copy(easternDigits = v) } }
            SwitchRow("توحيد الأرقام في نصوص الكتاب", "تحويل الأرقام في الشروح إلى النمط المختار أعلاه", s.convertContentDigits) { v -> upd { it.copy(convertContentDigits = v) } }
            Spacer(Modifier.height(16.dp))
            SectionHeader("خصوصيتك")
            Text(
                "قمرية لا تطلب إذن الإنترنت أصلاً، فلا يُرسل التطبيق نفسه أي بيانات إلى أي مكان. الكتب ونتائج الاختبارات وتقدّمك محفوظة في ذاكرة التطبيق على هذا الجهاز. وإن كان النسخ الاحتياطي في أندرويد مفعّلاً، فقد يحفظ النظام نتائجك وتقدّمك وإعداداتك (دون الكتب) في حسابك على Google ليعيدها إن ثبّتّ التطبيق من جديد.",
                style = MaterialTheme.typography.bodyMedium, color = Q.colors.muted,
            )
            Spacer(Modifier.height(16.dp))
            SectionHeader("عن قمرية")
            QCard(Modifier.fillMaxWidth(), onClick = dropUnlessResumed { nav.navigate(AboutRoute) }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconDisc(QIcons.Info, Q.colors.teal)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("عن قمرية والتراخيص", style = MaterialTheme.typography.titleSmall)
                        Text("الإصدار، ورخصة التطبيق، وتراخيص الخطوط والمكوّنات", style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
                    }
                    Icon(QIcons.ChevronEnd, null, tint = Q.colors.muted)
                }
            }
            Spacer(Modifier.navigationBarsPadding())
        }
    }
}

@Composable
private fun Segmented(options: List<String>, selected: Int, onSelect: (Int) -> Unit) {
    Row(Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(14.dp)).padding(4.dp)) {
        options.forEachIndexed { i, o ->
            val sel = i == selected
            Surface(onClick = { onSelect(i) }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(10.dp),
                color = if (sel) MaterialTheme.colorScheme.surfaceContainerLowest else Color.Transparent) {
                Text(o, style = MaterialTheme.typography.labelLarge, color = if (sel) MaterialTheme.colorScheme.primary else Q.colors.muted,
                    modifier = Modifier.padding(vertical = 10.dp), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
            }
        }
    }
}

@Composable
private fun SwitchRow(title: String, sub: String, on: Boolean, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().clickable { onChange(!on) }.padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(sub, style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
        }
        Spacer(Modifier.width(8.dp))
        Switch(on, onChange)
    }
}

// ------------------------------------------------------------------ about

@Composable
fun AboutScreen(nav: NavHostController) {
    val ctx = LocalContext.current
    val licenses by produceState(emptyList<Pair<String, String>>()) {
        value = runCatching {
            ctx.assets.list("licenses").orEmpty().sorted().map { it.removeSuffix(".txt") to ctx.assets.open("licenses/$it").bufferedReader().readText() }
        }.getOrDefault(emptyList())
    }
    var openLicense by remember { mutableStateOf<String?>(null) }
    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        QTopBar("عن قمرية", onBack = { nav.back() })
        Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(64.dp).background(Q.colors.hero, RoundedCornerShape(18.dp)).padding(12.dp)) { QamariyaWindow(Modifier.fillMaxSize(), frame = Palette.Gypsum) }
                Spacer(Modifier.width(14.dp))
                Column {
                    Text("قمرية", style = MaterialTheme.typography.headlineMedium)
                    Text("الإصدار ${digits(BuildConfig.VERSION_NAME)}", style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(
                "تطبيق دراسي حرّ ومفتوح المصدر. سُمّي باسم «القمرية»، النافذة المقوّسة ذات الزجاج الملوّن في بيوت صنعاء القديمة، التي تُدخل الضوء ألواناً.",
                style = LocalReading.current.body,
            )
            Frieze(Modifier.padding(vertical = 16.dp, horizontal = 40.dp), height = 6.dp)
            Promise(QIcons.Shield, "دون حساب ولا اشتراك ولا دفع", "افتح التطبيق وادرس مباشرة. لا تسجيل ولا تفعيل.")
            Promise(QIcons.Layers, "يعمل دون إنترنت بالكامل", "التطبيق لا يملك إذن الوصول إلى الإنترنت أصلاً. كل ما في الكتاب محفوظ داخل ملفه.")
            Promise(QIcons.Book, "الكتاب الأصلي وشرحه في ملف واحد", "حزمة ‎.qbook‎ تضم صفحات الكتاب الأصلي والشروح والمشاهد ثلاثية الأبعاد والأسئلة وإجاباتها.")
            Spacer(Modifier.height(12.dp))
            SectionHeader("كيف أحصل على كتاب أو أصنعه؟")
            Text(
                "• حمّل ملف ‎.qbook‎ مجاناً من صفحتنا على GitHub (الرابط أدناه) أو خذه من معلّمك أو زميلك، ثم اضغط «استيراد كتاب» في المكتبة، أو افتح الملف مباشرة من مدير الملفات.\n" +
                    "• صيغة QBook مفتوحة وموثّقة بالكامل، ويستطيع أي شخص صنع حزمة لأي كتاب مدرسي.\n" +
                    "• يرافق مشروع قمرية «موجّه جاهز» (prompt) تعطيه لـ Claude مع كتابك المدرسي، فيُعدّ لك حزمة متوافقة تستوردها مباشرة. تجده في مجلد \u2066prompt/\u2069 في مستودع المشروع، والتوثيق الكامل في \u2066format/SPEC.md\u2069.",
                style = MaterialTheme.typography.bodyMedium,
            )
            LinkRow(QIcons.Import, "تحميل التطبيق والكتب مجاناً", QLinks.BOOKS, QLinks.BOOKS_LABEL, Q.colors.teal)
            Spacer(Modifier.height(12.dp))
            SectionHeader("الترخيص")
            Text(
                "قمرية برنامج حرّ، حقوق النسخ © ٢٠٢٦ مساهمو قمرية (\u2066The Qamariya contributors\u2069)، مرخّص برخصة GNU GPL الإصدار ٣ أو أحدث: يحق لك استخدامه ودراسته وتعديله وتوزيعه، ويأتي دون أي ضمان. نص الرخصة في القائمة أدناه، والشيفرة المصدرية لكل إصدار في ‎github.com/Murisixz/qamariya‎. مواصفات صيغة الكتب وأدواتها والموجّه الجاهز مرخّصة برخصة MIT ليسهل على الجميع صنع الكتب. حقوق الكتاب الأصلي لأصحابها، وإضافاتنا عليه مرخّصة برخصة CC BY-SA 4.0، كما هو مذكور في صفحة «حول الكتاب».",
                style = MaterialTheme.typography.bodyMedium,
            )
            Spacer(Modifier.height(12.dp))
            SectionHeader("مكوّنات من أطراف أخرى")
            Text("خطوط: ريم كوفي، IBM Plex Sans Arabic، Noto Naskh Arabic (رخصة SIL OFL 1.1). محرّك ثلاثي الأبعاد: three.js (رخصة MIT). AndroidSVG (Apache 2.0). مكتبات AndroidX وKotlin (Apache 2.0). Protocol Buffers (BSD 3-Clause).",
                style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
            licenses.forEach { (name, text) ->
                Column(Modifier.fillMaxWidth().clickable { openLicense = if (openLicense == name) null else name }.padding(vertical = 8.dp)) {
                    Text(name, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    if (openLicense == name) Text(text, style = MaterialTheme.typography.bodySmall.copy(textDirection = androidx.compose.ui.text.style.TextDirection.Ltr), color = Q.colors.muted)
                }
            }
            Spacer(Modifier.navigationBarsPadding())
        }
    }
}

@Composable
private fun Promise(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, body: String) {
    Row(Modifier.padding(vertical = 8.dp)) {
        Box(Modifier.size(40.dp).background(Q.colors.tealSoft, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) { Icon(icon, null, tint = Q.colors.teal) }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(body, style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
        }
    }
}

/** The app-wide independence notice (the owner's exact wording): in Settings after the free notice and the links, and at the foot of the library. */
const val INDEPENDENCE_NOTICE = "تطبيق قمرية تطبيق مستقل، ولا يتبع وزارة التربية والتعليم أو أي جهة أخرى، ولا يرتبط بها أو يحظى بتأييدها."

@Composable
fun IndependenceNotice(modifier: Modifier = Modifier) {
    QCard(modifier.fillMaxWidth(), color = Q.colors.saffronSoft, border = androidx.compose.ui.graphics.Color.Transparent) {
        Text("تنبيه", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(4.dp))
        Text(INDEPENDENCE_NOTICE, style = MaterialTheme.typography.bodyMedium)
    }
}

/** Every outside link in the app, in one place. They open in the device's browser; the app itself has no internet permission. */
object QLinks {
    const val BOOKS = "https://github.com/Murisixz/qamariya/releases/latest"
    const val BOOKS_LABEL = "github.com/Murisixz/qamariya"
    const val INSTAGRAM = "https://instagram.com/5nax"
    const val INSTAGRAM_LABEL = "instagram.com/5nax"
}

/**
 * The app and its books are free. Worded to match the licences: GPL-3.0 (app), CC BY-SA 4.0 and MIT allow
 * anyone to charge for copies, so this is our policy and a warning to students, not a legal ban on selling.
 */
const val FREE_NOTICE = "قمرية تطبيق مجاني بالكامل، وكل الكتب التي ننشرها له مجانية أيضاً. نحن لا نبيع التطبيق ولا كتبه، ولا نطلب مقابلها مالاً من أحد."
const val NOT_FOR_SALE = "قمرية ليست للبيع: إن طلب منك أحد مالاً مقابل التطبيق أو أي كتاب من كتبه فلا تدفع، وحمّلها مجاناً من صفحتنا على GitHub."
const val LICENSE_NOTE = "هذه سياستنا نحن، وليست شرطاً إضافياً في الرخصة: شيفرة قمرية المصدرية مفتوحة بموجب رخصة GNU GPL (الإصدار ٣ أو أحدث)، وهي تسمح لأي أحد بإعادة توزيع التطبيق، وتضمن لكل من يحصل على نسخة منه الحق في الحصول على شيفرته المصدرية وفي نسخه ومشاركته؛ فلا يحتاج أحد أبداً إلى أن يدفع مالاً مقابل قمرية."

@Composable
fun FreeNotice(modifier: Modifier = Modifier) {
    QCard(modifier.fillMaxWidth(), color = Q.colors.successSoft, border = Color.Transparent) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconDisc(QIcons.Gift, Q.colors.teal)
            Spacer(Modifier.width(12.dp))
            Text("قمرية مجانية، وكتبها مجانية", style = MaterialTheme.typography.titleMedium)
        }
        Spacer(Modifier.height(8.dp))
        Text(FREE_NOTICE, style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(6.dp))
        Text(NOT_FOR_SALE, style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(6.dp))
        Text(LICENSE_NOTE, style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
    }
}

@Composable
private fun LinkRow(icon: ImageVector, title: String, url: String, label: String, tint: Color) {
    val ctx = LocalContext.current
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp))
            .clickable(onClickLabel = "فتح الرابط", role = Role.Button, onClick = dropUnlessResumed { openLink(ctx, url) })
            .padding(vertical = 10.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconDisc(icon, tint)
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text("\u2066$label\u2069", style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
        }
        Icon(QIcons.External, null, tint = Q.colors.muted, modifier = Modifier.size(20.dp))
    }
}

/** Opens [url] in the browser; says so plainly if the device has none. */
fun openLink(ctx: Context, url: String) {
    try {
        ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    } catch (e: RuntimeException) { // ActivityNotFoundException, SecurityException
        Toast.makeText(ctx, "تعذّر فتح الرابط على هذا الجهاز.", Toast.LENGTH_LONG).show()
    }
}
