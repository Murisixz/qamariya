// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.pages

import io.github.qamariya.ui.common.StatusBarIcons
import android.graphics.Bitmap
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChanged
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import io.github.qamariya.data.LoadedBook
import io.github.qamariya.format.ArabicText
import io.github.qamariya.format.OriginalBook
import io.github.qamariya.format.RichText
import io.github.qamariya.ui.LessonRoute
import io.github.qamariya.ui.LocalContainer
import io.github.qamariya.ui.PagesRoute
import io.github.qamariya.ui.QuizRoute
import io.github.qamariya.ui.SceneRoute
import io.github.qamariya.ui.back
import io.github.qamariya.ui.common.MessageState
import io.github.qamariya.ui.common.WithBook
import io.github.qamariya.ui.content.Ar
import io.github.qamariya.ui.content.ImageLoader
import io.github.qamariya.ui.content.PdfPages
import io.github.qamariya.ui.content.count
import io.github.qamariya.ui.content.digits
import io.github.qamariya.ui.content.num
import io.github.qamariya.ui.scene.viewables
import io.github.qamariya.ui.theme.Palette
import io.github.qamariya.ui.theme.QIcons
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.io.File

private val DESK = Color(0xFF26241F)
private val GLASS = Color(0xE61A1814)
private val INK = Palette.Gypsum

/** Source of original page bitmaps: the PDF itself, or one image per page. */
private class PageSource(lb: LoadedBook, o: OriginalBook) : AutoCloseable {
    private val pdf: PdfPages? = if (o.type == OriginalBook.Type.PDF) lb.file(o.file)?.let { PdfPages(it) } else null
    private val images: List<File?> = if (o.type == OriginalBook.Type.IMAGES) o.pages.map { lb.file(it) } else emptyList()
    /** Pages the platform renderer cannot draw faithfully (annotation covers): use the package's rendering. */
    private val overrides: Map<Int, File> = o.pageImages.mapNotNull { (p, path) -> lb.file(path)?.let { p to it } }.toMap()
    val available = pdf != null || images.any { it != null }
    fun cached(page: Int, w: Int): Bitmap? = overrides[page]?.let { ImageLoader.cached(it, w) }
        ?: pdf?.cached(page, w) ?: images.getOrNull(page - 1)?.let { ImageLoader.cached(it, w) }
    suspend fun render(page: Int, w: Int): Bitmap? = overrides[page]?.let { ImageLoader.load(it, w) }
        ?: pdf?.render(page, w) ?: images.getOrNull(page - 1)?.let { ImageLoader.load(it, w) }
    override fun close() { pdf?.close() }
}

@Composable
fun PagesScreen(nav: NavHostController, route: PagesRoute) {
    WithBook(route.bookId, onBack = { nav.back() }) { lb ->
        val o = lb.book.original
        if (o == null) MessageState("لا يتضمن هذا الكتاب نسخة أصلية", "أُنشئت هذه الحزمة دون صفحات الكتاب الأصلي.")
        else PagesContent(nav, lb, o, route.page)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PagesContent(nav: NavHostController, lb: LoadedBook, o: OriginalBook, startPage: Int) {
    val c = LocalContainer.current
    val book = lb.book
    val source = remember(lb) { PageSource(lb, o) }
    DisposableEffect(source) { onDispose { source.close() } }
    if (!source.available) { MessageState("ملف الكتاب الأصلي مفقود", "الحزمة تشير إلى ملف غير موجود."); return }

    val pageCount = lb.pages.pageCount.coerceAtLeast(1)
    val initial by produceState<Int?>(if (startPage > 0) startPage else null) {
        if (value == null) value = c.books.observe(book.id).first()?.lastPage ?: 1
    }
    val first = initial ?: return
    val pager = rememberPagerState(initialPage = (first - 1).coerceIn(0, pageCount - 1)) { pageCount }
    val scope = rememberCoroutineScope()
    var chrome by remember { mutableStateOf(true) }
    var zoomed by remember { mutableStateOf(false) }
    var grid by remember { mutableStateOf(false) }
    var goTo by remember { mutableStateOf(false) }
    val page = pager.currentPage + 1

    LaunchedEffect(pager.settledPage) { c.books.setLastPage(book.id, pager.settledPage + 1) }

    Box(Modifier.fillMaxSize().background(DESK)) {
        HorizontalPager(pager, Modifier.fillMaxSize(), beyondViewportPageCount = 1, userScrollEnabled = !zoomed, key = { it }) { index ->
            val printed = lb.pages.label(index + 1)
            val description = if (printed.isNotEmpty()) "صفحة ${digits(printed)} من الكتاب الأصلي" else "الصفحة ${num(index + 1)} من الملف"
            ZoomablePage(source, index + 1, description, onTap = { chrome = !chrome }, onZoom = { z -> if (index == pager.currentPage) zoomed = z })
        }
        AnimatedVisibility(chrome, enter = fadeIn(), exit = fadeOut(), modifier = Modifier.align(Alignment.TopCenter)) {
            StatusBarIcons(dark = false)
            Row(Modifier.fillMaxWidth().background(GLASS).statusBarsPadding().padding(horizontal = 4.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                IconButton({ nav.back() }) { Icon(QIcons.Back, "رجوع", tint = INK) }
                Column(Modifier.weight(1f)) {
                    Text("الكتاب الأصلي", style = MaterialTheme.typography.labelMedium, color = INK.copy(alpha = 0.7f))
                    val label = lb.pages.label(page)
                    Text(if (label.isNotEmpty()) "صفحة ${digits(label)}" else "الصفحة ${num(page)} من الملف", style = MaterialTheme.typography.titleMedium, color = INK)
                }
                Text("${num(page)} / ${num(pageCount)}", style = MaterialTheme.typography.labelMedium, color = INK.copy(alpha = 0.6f))
                IconButton({ goTo = true }) { Icon(QIcons.Search, "اذهب إلى صفحة", tint = INK) }
                IconButton({ grid = true }) { Icon(QIcons.Grid, "كل الصفحات", tint = INK) }
            }
        }
        AnimatedVisibility(chrome, enter = fadeIn(), exit = fadeOut(), modifier = Modifier.align(Alignment.BottomCenter)) {
            RelatedBar(nav, lb, page)
        }
    }

    if (grid) {
        val sheet = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet({ grid = false }, sheetState = sheet, containerColor = DESK) {
            val gs = rememberLazyGridState(initialFirstVisibleItemIndex = (page - 1).coerceAtLeast(0))
            Text("صفحات الكتاب", style = MaterialTheme.typography.titleLarge, color = INK, modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp))
            LazyVerticalGrid(GridCells.Adaptive(96.dp), state = gs, contentPadding = PaddingValues(12.dp), modifier = Modifier.fillMaxSize()) {
                items(pageCount) { i ->
                    Thumb(source, lb, i + 1, selected = i + 1 == page) { scope.launch { pager.scrollToPage(i) }; grid = false }
                }
            }
        }
    }
    if (goTo) GoToPageDialog(lb, pageCount, onDismiss = { goTo = false }) { p -> goTo = false; scope.launch { pager.scrollToPage(p - 1) } }
}

@Composable
private fun ZoomablePage(source: PageSource, page: Int, description: String, onTap: () -> Unit, onZoom: (Boolean) -> Unit) {
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }
    BoxWithConstraints(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        val density = LocalDensity.current
        val wPx = with(density) { maxWidth.toPx() }
        val hPx = with(density) { maxHeight.toPx() }
        // Sharper rendering once zoomed in.
        val target = (wPx * if (scale > 1.4f) 2.4f else 1f).toInt()
        val bmp by produceState(source.cached(page, target) ?: source.cached(page, wPx.toInt()), page, target) {
            source.render(page, target)?.let { value = it }
        }
        fun clamp(o: Offset, s: Float): Offset {
            val mx = (wPx * (s - 1)) / 2
            val my = (hPx * (s - 1)) / 2
            return Offset(o.x.coerceIn(-mx, mx), o.y.coerceIn(-my, my))
        }
        Box(
            Modifier.fillMaxSize()
                .pointerInput(page) {
                    detectTapGestures(
                        onTap = { onTap() },
                        onDoubleTap = { p ->
                            if (scale > 1.05f) { scale = 1f; offset = Offset.Zero; onZoom(false) }
                            else { scale = 2.5f; offset = clamp(Offset((wPx / 2 - p.x) * 1.5f, (hPx / 2 - p.y) * 1.5f), 2.5f); onZoom(true) }
                        },
                    )
                }
                .pointerInput(page) {
                    awaitEachGesture {
                        awaitFirstDown(requireUnconsumed = false)
                        do {
                            val e = awaitPointerEvent()
                            if (e.changes.size > 1 || scale > 1.01f) {
                                val z = e.calculateZoom()
                                val newScale = (scale * z).coerceIn(1f, 5f)
                                offset = clamp(offset + e.calculatePan(), newScale)
                                scale = newScale
                                e.changes.forEach { if (it.positionChanged()) it.consume() }
                            }
                        } while (e.changes.any { it.pressed })
                        if (scale < 1.03f) { scale = 1f; offset = Offset.Zero }
                        onZoom(scale > 1.01f)
                    }
                },
            contentAlignment = Alignment.Center,
        ) {
            val b = bmp
            val layer = Modifier.graphicsLayer(scaleX = scale, scaleY = scale, translationX = offset.x, translationY = offset.y)
            if (b != null) {
                Image(b.asImageBitmap(), description, layer.fillMaxSize().padding(horizontal = 2.dp), contentScale = ContentScale.Fit)
            } else {
                Box(layer.fillMaxWidth(0.92f).aspectRatio(0.7f).background(Color(0xFFF4F1EA)), contentAlignment = Alignment.Center) {
                    Text(num(page), style = MaterialTheme.typography.displaySmall, color = Color(0x33000000))
                }
            }
        }
    }
}

/** Links from the current original page to everything in the package that explains it. */
@Composable
private fun RelatedBar(nav: NavHostController, lb: LoadedBook, page: Int) {
    val book = lb.book
    val lessons = remember(page) { lb.pages.lessonsFor(page) }
    val scenes = remember(page) { lb.pages.scenesFor(page) }
    val questions = remember(page) { lb.pages.questionsFor(page) }
    Column(Modifier.fillMaxWidth().background(GLASS).navigationBarsPadding().padding(vertical = 10.dp)) {
        if (lessons.isEmpty() && scenes.isEmpty() && questions.isEmpty()) {
            Text(
                lb.pages.unitFor(page)?.let { "هذه الصفحة من «${it.title}»، ولا يرتبط بها شرح مباشر." } ?: "لا يرتبط بهذه الصفحة شرح أو أسئلة.",
                style = MaterialTheme.typography.bodySmall, color = INK.copy(alpha = 0.7f), modifier = Modifier.padding(horizontal = 16.dp),
            )
            return@Column
        }
        Text("مرتبط بهذه الصفحة", style = MaterialTheme.typography.labelMedium, color = Palette.Saffron, modifier = Modifier.padding(horizontal = 16.dp))
        Spacer(Modifier.height(6.dp))
        Row(Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            lessons.forEach { l ->
                Chip(QIcons.Book, "الشرح: ${l.title}", Palette.Gypsum) {
                    nav.navigate(LessonRoute(book.id, l.id, lb.pages.blockFor(page, l.id) ?: -1))
                }
            }
            scenes.forEach { s ->
                val idx = s.lesson.viewables().indexOf(s.block)
                Chip(QIcons.Cube, s.block.title?.let { RichText.plain(it) } ?: "مشهد ثلاثي الأبعاد", Palette.Turquoise) {
                    if (idx >= 0) nav.navigate(SceneRoute(book.id, s.lesson.id, idx))
                }
            }
            if (questions.isNotEmpty()) {
                Chip(QIcons.Quiz, "أسئلة هذه الصفحة (${count(questions.size, Ar.QUESTION)})", Palette.Saffron) {
                    val label = lb.pages.label(page).ifEmpty { page.toString() }
                    nav.navigate(QuizRoute(book.id, "أسئلة الصفحة ${ArabicText.easternDigits(label)}", questionIds = questions.joinToString(",") { it.id },
                        count = questions.size, seed = System.currentTimeMillis()))
                }
            }
        }
    }
}

@Composable
private fun Chip(icon: ImageVector, text: String, color: Color, onClick: () -> Unit) {
    Surface(onClick = onClick, shape = RoundedCornerShape(14.dp), color = color.copy(alpha = 0.14f), border = BorderStroke(1.dp, color.copy(alpha = 0.35f))) {
        Row(Modifier.padding(horizontal = 12.dp, vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, Modifier.size(18.dp), tint = color)
            Spacer(Modifier.width(8.dp))
            Text(text, style = MaterialTheme.typography.labelLarge, color = INK, maxLines = 1, overflow = TextOverflow.Ellipsis, modifier = Modifier.padding(end = 2.dp).widthIn(max = 240.dp))
        }
    }
}

@Composable
private fun Thumb(source: PageSource, lb: LoadedBook, page: Int, selected: Boolean, onClick: () -> Unit) {
    val w = with(LocalDensity.current) { 110.dp.toPx().toInt() }
    val bmp by produceState(source.cached(page, w), page) { if (value == null) value = source.render(page, w) }
    Column(Modifier.padding(6.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(onClick = onClick, shape = RoundedCornerShape(6.dp), border = BorderStroke(if (selected) 3.dp else 0.dp, Palette.Saffron), color = Color(0xFFF4F1EA)) {
            Box(Modifier.fillMaxWidth().aspectRatio(0.7f)) {
                bmp?.let { Image(it.asImageBitmap(), null, Modifier.fillMaxSize(), contentScale = ContentScale.Fit) }
            }
        }
        val label = lb.pages.label(page)
        // Unnumbered pages show the file position in parentheses: a "·" prefix looks like Arabic zero (٠).
        Text(if (label.isNotEmpty()) digits(label) else "(${num(page)})", style = MaterialTheme.typography.labelSmall, color = if (selected) Palette.Saffron else INK.copy(alpha = 0.7f), modifier = Modifier.padding(top = 4.dp))
    }
}

@Composable
private fun GoToPageDialog(lb: LoadedBook, pageCount: Int, onDismiss: () -> Unit, onGo: (Int) -> Unit) {
    var text by remember { mutableStateOf("") }
    // Students know printed page numbers; fall back to the file's page index.
    fun resolve(): Int? {
        val t = ArabicText.westernDigits(text.trim())
        if (t.isEmpty()) return null
        (1..pageCount).firstOrNull { lb.pages.label(it) == t }?.let { return it }
        return t.toIntOrNull()?.takeIf { it in 1..pageCount }
    }
    AlertDialog(
        onDismissRequest = onDismiss, shape = RoundedCornerShape(24.dp),
        title = { Text("اذهب إلى صفحة", style = MaterialTheme.typography.titleLarge) },
        text = {
            Column {
                Text("اكتب رقم الصفحة كما هو مطبوع في الكتاب.", style = MaterialTheme.typography.bodySmall)
                Spacer(Modifier.height(10.dp))
                OutlinedTextField(text, { text = it }, singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), shape = RoundedCornerShape(14.dp))
            }
        },
        confirmButton = { TextButton({ resolve()?.let(onGo) }, enabled = resolve() != null) { Text("اذهب") } },
        dismissButton = { TextButton(onDismiss) { Text("إلغاء") } },
    )
}
