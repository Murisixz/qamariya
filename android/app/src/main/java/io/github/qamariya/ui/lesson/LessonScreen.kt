// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.lesson

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import io.github.qamariya.data.LoadedBook
import io.github.qamariya.data.ReadingFont
import io.github.qamariya.data.Settings
import io.github.qamariya.format.Block
import io.github.qamariya.format.BookUnit
import io.github.qamariya.format.Grader
import io.github.qamariya.format.Lesson
import io.github.qamariya.format.QuizBuilder
import io.github.qamariya.format.Response
import io.github.qamariya.ui.ImageRoute
import io.github.qamariya.ui.LessonRoute
import io.github.qamariya.ui.LocalContainer
import io.github.qamariya.ui.PagesRoute
import io.github.qamariya.ui.QuizRoute
import io.github.qamariya.ui.SceneRoute
import io.github.qamariya.ui.back
import io.github.qamariya.ui.book.pageRange
import io.github.qamariya.ui.book.unitLabel
import io.github.qamariya.ui.common.MessageState
import io.github.qamariya.ui.common.PrimaryButton
import io.github.qamariya.ui.common.QCard
import io.github.qamariya.ui.common.QTopBar
import io.github.qamariya.ui.common.SoftButton
import io.github.qamariya.ui.common.Tag
import io.github.qamariya.ui.common.WithBook
import io.github.qamariya.ui.common.toColor
import io.github.qamariya.ui.content.Ar
import io.github.qamariya.ui.content.BlockActions
import io.github.qamariya.ui.content.BlockView
import io.github.qamariya.ui.content.PackageImage
import io.github.qamariya.ui.content.PageMarker
import io.github.qamariya.ui.content.RichText
import io.github.qamariya.ui.content.count
import io.github.qamariya.ui.content.scenes3d
import io.github.qamariya.ui.content.digits
import io.github.qamariya.ui.content.num
import io.github.qamariya.ui.quiz.AnswerArea
import io.github.qamariya.ui.quiz.Feedback
import io.github.qamariya.ui.quiz.QuestionHeader
import io.github.qamariya.ui.scene.viewables
import io.github.qamariya.ui.theme.Frieze
import io.github.qamariya.ui.theme.LocalReading
import io.github.qamariya.ui.theme.Naskh
import io.github.qamariya.ui.theme.Palette
import io.github.qamariya.ui.theme.Q
import io.github.qamariya.ui.theme.QIcons
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import kotlin.random.Random

private sealed interface Item {
    data class UnitIntro(val unit: BookUnit) : Item
    data object Header : Item
    data class Page(val page: Int) : Item
    data class B(val block: Block, val index: Int) : Item
    data object End : Item
}

@Composable
fun LessonScreen(nav: NavHostController, route: LessonRoute) {
    WithBook(route.bookId, onBack = { nav.back() }) { lb ->
        val lesson = lb.book.lesson(route.lessonId)
        if (lesson == null) MessageState("الدرس غير موجود", "ربما تغيّر الكتاب بعد تحديثه.") else LessonContent(nav, lb, lesson, route.block)
    }
}

@Composable
private fun LessonContent(nav: NavHostController, lb: LoadedBook, lesson: Lesson, startBlock: Int) {
    val c = LocalContainer.current
    val book = lb.book
    val unit = book.unit(lesson.unitId)
    val accent = unit?.color?.toColor() ?: MaterialTheme.colorScheme.primary
    val scope = rememberCoroutineScope()
    val hasOriginal = book.original != null
    val viewables = remember(lesson) { lesson.viewables() }

    val items = remember(lesson) {
        buildList {
            if (unit != null && unit.lessons.firstOrNull()?.id == lesson.id && (unit.intro != null || unit.objectives.isNotEmpty() || unit.image != null)) add(Item.UnitIntro(unit))
            add(Item.Header)
            var lastPage: Int? = null
            lesson.blocks.forEachIndexed { i, b ->
                val p = b.meta.page
                if (hasOriginal && p != null && p != lastPage) { add(Item.Page(p)); lastPage = p }
                add(Item.B(b, i))
            }
            add(Item.End)
        }
    }
    val startIndex = remember(items, startBlock) { if (startBlock < 0) 0 else items.indexOfFirst { it is Item.B && it.index >= startBlock }.let { i -> if (i > 0 && items[i - 1] is Item.Page) i - 1 else i.coerceAtLeast(0) } }
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = startIndex)

    LaunchedEffect(lesson.id) { c.books.setLastLesson(book.id, lesson.id) }
    // Reading progress: how far down the lesson the student has scrolled; reaching the end completes it.
    LaunchedEffect(lesson.id) {
        snapshotFlow {
            val info = listState.layoutInfo
            val last = info.visibleItemsInfo.lastOrNull()?.index ?: 0
            if (info.totalItemsCount == 0) 0f else (last + 1f) / info.totalItemsCount
        }.distinctUntilChanged().collect { f ->
            c.progress.update(book.id, lesson.id, if (f >= 0.999f) 1f else f * 0.95f, completed = f >= 0.999f)
        }
    }
    val currentPage by remember(items) {
        derivedStateOf {
            val first = listState.firstVisibleItemIndex
            (first downTo 0).firstNotNullOfOrNull { i -> (items.getOrNull(i) as? Item.B)?.block?.meta?.page ?: (items.getOrNull(i) as? Item.Page)?.page }
                ?: lesson.pages?.first
        }
    }
    val progress by remember { derivedStateOf { val info = listState.layoutInfo; val last = info.visibleItemsInfo.lastOrNull()?.index ?: 0; if (info.totalItemsCount == 0) 0f else (last + 1f) / info.totalItemsCount } }
    var textDialog by remember { mutableStateOf(false) }

    val actions = BlockActions(
        lb,
        openImage = { path, caption -> nav.navigate(ImageRoute(book.id, path, caption)) },
        openScene = { b -> val i = viewables.indexOf(b); if (i >= 0) nav.navigate(SceneRoute(book.id, lesson.id, i)) },
        openPage = { p -> nav.navigate(PagesRoute(book.id, p)) },
        check = { cb -> CheckBlock(lb, cb) },
    )

    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        QTopBar(lesson.title, subtitle = unit?.let { u -> if (u.isMatter) u.title else "${unitLabel(u)} · ${u.title}" }, onBack = { nav.back() }) {
            IconButton({ textDialog = true }) { Icon(QIcons.TextSize, "حجم الخط") }
            if (hasOriginal) IconButton({ nav.navigate(PagesRoute(book.id, currentPage ?: -1)) }) { Icon(QIcons.Pages, "الصفحة في الكتاب الأصلي") }
        }
        LinearProgressIndicator(progress = { progress }, Modifier.fillMaxWidth().height(3.dp), color = accent, trackColor = Color.Transparent, drawStopIndicator = {})
        LazyColumn(Modifier.fillMaxSize(), state = listState, contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 8.dp, bottom = 40.dp)) {
            itemsIndexed(items, key = { i, it -> when (it) { is Item.B -> "b${it.index}"; is Item.Page -> "p$i"; else -> it.toString().take(20) + i } }) { _, it ->
                when (it) {
                    is Item.UnitIntro -> UnitIntro(lb, it.unit, accent)
                    Item.Header -> LessonHeader(lb, lesson, accent,
                        openPage = { p -> nav.navigate(PagesRoute(book.id, p)) },
                        openScene = if (viewables.isEmpty()) null else ({ nav.navigate(SceneRoute(book.id, lesson.id, 0)) }),
                        openQuiz = if (book.lessonQuestions(lesson.id).isEmpty()) null else ({
                            nav.navigate(QuizRoute(book.id, "اختبار: ${lesson.title}", lessons = lesson.id, count = minOf(10, book.lessonQuestions(lesson.id).size), seed = System.currentTimeMillis()))
                        }))
                    is Item.Page -> PageMarker("صفحة ${digits(lb.pages.label(it.page).ifEmpty { it.page.toString() })} في الكتاب الأصلي") { nav.navigate(PagesRoute(book.id, it.page)) }
                    is Item.B -> BlockView(it.block, actions, Modifier.padding(vertical = 8.dp))
                    Item.End -> EndCard(nav, lb, lesson, accent)
                }
            }
        }
    }
    if (textDialog) TextSettingsDialog { textDialog = false }
}

@Composable
private fun UnitIntro(lb: LoadedBook, u: BookUnit, accent: Color) {
    Column(Modifier.padding(bottom = 12.dp)) {
        Box(Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp)).background(accent)) {
            Column(Modifier.padding(18.dp)) {
                Text(unitLabel(u), style = MaterialTheme.typography.labelLarge, color = Color.White.copy(alpha = 0.85f))
                Text(u.title, style = MaterialTheme.typography.headlineMedium, color = Color.White)
                u.titleEn?.let { Text(it, style = MaterialTheme.typography.labelMedium, color = Color.White.copy(alpha = 0.7f)) }
                lb.file(u.image)?.let { f ->
                    Spacer(Modifier.height(12.dp))
                    Box(Modifier.clip(RoundedCornerShape(14.dp))) { PackageImage(f, null, Modifier.fillMaxWidth()) }
                }
            }
        }
        u.intro?.let { Spacer(Modifier.height(12.dp)); RichText(it, style = LocalReading.current.body) }
        if (u.objectives.isNotEmpty()) {
            Spacer(Modifier.height(12.dp))
            QCard(Modifier.fillMaxWidth(), color = accent.copy(alpha = 0.07f), border = Color.Transparent) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(QIcons.Target, null, Modifier.size(18.dp), tint = accent)
                    Spacer(Modifier.width(6.dp))
                    Text("أهداف الوحدة", style = MaterialTheme.typography.titleSmall, color = accent)
                }
                Text("يُتوقّع منك بعد دراسة هذه الوحدة أن:", style = MaterialTheme.typography.bodySmall, color = Q.colors.muted, modifier = Modifier.padding(vertical = 4.dp))
                u.objectives.forEachIndexed { i, o ->
                    Row(Modifier.padding(vertical = 3.dp)) {
                        Text("${num(i + 1)}.", style = LocalReading.current.body.copy(fontWeight = FontWeight.Bold), color = accent, modifier = Modifier.width(26.dp))
                        RichText(o, style = LocalReading.current.body, modifier = Modifier.weight(1f))
                    }
                }
            }
        }
        Frieze(Modifier.padding(top = 18.dp, start = 30.dp, end = 30.dp), height = 7.dp)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LessonHeader(lb: LoadedBook, l: Lesson, accent: Color, openPage: (Int) -> Unit, openScene: (() -> Unit)?, openQuiz: (() -> Unit)?) {
    Column(Modifier.padding(top = 8.dp, bottom = 8.dp)) {
        if (l.kind != "lesson") Text(when (l.kind) { "review" -> "مراجعة"; "reading" -> "قراءة إثرائية"; "lab" -> "نشاط عملي"; else -> "" }, style = MaterialTheme.typography.labelLarge, color = accent)
        Text(l.title, style = MaterialTheme.typography.headlineMedium)
        l.titleEn?.let { Text(it, style = MaterialTheme.typography.labelMedium, color = Q.colors.muted) }
        Spacer(Modifier.height(10.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            l.pages?.let { r ->
                Surface(onClick = { openPage(r.first) }, shape = RoundedCornerShape(50), color = Q.colors.saffronSoft) {
                    Row(Modifier.padding(horizontal = 12.dp, vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(QIcons.Pages, null, Modifier.size(15.dp), tint = Q.colors.saffron)
                        Spacer(Modifier.width(5.dp))
                        Text("في الكتاب: ص ${pageRange(lb, r)}", style = MaterialTheme.typography.labelMedium, color = Q.colors.saffron)
                    }
                }
            }
            if (l.scenes.isNotEmpty()) Tag(scenes3d(l.scenes.size), Q.colors.teal, icon = QIcons.Cube, onClick = openScene)
            lb.book.lessonQuestions(l.id).size.takeIf { it > 0 }?.let { qn -> Tag(count(qn, Ar.QUESTION), icon = QIcons.Quiz, onClick = openQuiz) }
        }
        l.summary?.let { Spacer(Modifier.height(10.dp)); RichText(it, style = LocalReading.current.body, color = Q.colors.muted) }
        if (l.objectives.isNotEmpty()) {
            Spacer(Modifier.height(10.dp))
            QCard(Modifier.fillMaxWidth(), color = accent.copy(alpha = 0.07f), border = Color.Transparent, padding = PaddingValues(14.dp)) {
                Text("أهداف الدرس", style = MaterialTheme.typography.titleSmall, color = accent)
                l.objectives.forEach { RichText("• $it", style = LocalReading.current.body, modifier = Modifier.padding(top = 3.dp)) }
            }
        }
        if (l.keyTerms.isNotEmpty()) {
            Spacer(Modifier.height(10.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                l.keyTerms.forEach { Tag(it, MaterialTheme.colorScheme.onSurfaceVariant, MaterialTheme.colorScheme.surfaceVariant) }
            }
        }
        Frieze(Modifier.padding(top = 14.dp), height = 6.dp)
    }
}

@Composable
private fun EndCard(nav: NavHostController, lb: LoadedBook, l: Lesson, accent: Color) {
    val book = lb.book
    val next = book.nextLesson(l.id)
    val prev = book.previousLesson(l.id)
    Column(Modifier.padding(top = 20.dp)) {
        QCard(Modifier.fillMaxWidth(), color = accent.copy(alpha = 0.08f), border = Color.Transparent) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(34.dp).background(accent, RoundedCornerShape(10.dp)), contentAlignment = Alignment.Center) { Icon(QIcons.Check, null, tint = Color.White) }
                Spacer(Modifier.width(10.dp))
                Column {
                    Text("أنهيت قراءة الدرس", style = MaterialTheme.typography.titleMedium)
                    Text("حُفظ تقدّمك تلقائياً.", style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
                }
            }
            val qn = book.lessonQuestions(l.id).size
            if (qn > 0) {
                Spacer(Modifier.height(12.dp))
                PrimaryButton("اختبر فهمك (${count(minOf(10, qn), Ar.QUESTION)})", {
                    nav.navigate(QuizRoute(book.id, "اختبار: ${l.title}", lessons = l.id, count = minOf(10, qn), seed = System.currentTimeMillis()))
                }, Modifier.fillMaxWidth(), icon = QIcons.Quiz, color = accent)
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            if (prev != null) SoftButton("السابق", { nav.navigate(LessonRoute(book.id, prev.id)) { popUpTo<LessonRoute> { inclusive = true } } }, Modifier.weight(1f), icon = QIcons.Back)
            if (next != null) PrimaryButton("الدرس التالي", { nav.navigate(LessonRoute(book.id, next.id)) { popUpTo<LessonRoute> { inclusive = true } } }, Modifier.weight(1.6f), icon = QIcons.Forward)
        }
        next?.let {
            Text(it.title, style = MaterialTheme.typography.bodySmall, color = Q.colors.muted, modifier = Modifier.fillMaxWidth().padding(top = 6.dp), textAlign = androidx.compose.ui.text.style.TextAlign.End)
        }
        Spacer(Modifier.navigationBarsPadding())
    }
}

/** A "check your understanding" question embedded in the lesson. */
@Composable
private fun CheckBlock(lb: LoadedBook, b: Block.Check) {
    val q = b.question ?: b.questionId?.let { lb.book.question(it) } ?: return
    val item = remember(q.id) { QuizBuilder.prepare(q, Random(q.id.hashCode())) }
    var response by remember(q.id) { mutableStateOf<Response?>(null) }
    var revealed by rememberSaveable(q.id) { mutableStateOf(false) }
    QCard(Modifier.fillMaxWidth(), color = MaterialTheme.colorScheme.surfaceContainerLowest) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(QIcons.Target, null, Modifier.size(18.dp), tint = Q.colors.saffron)
            Spacer(Modifier.width(6.dp))
            Text("تحقّق من فهمك", style = MaterialTheme.typography.titleSmall, color = Q.colors.saffron)
        }
        Spacer(Modifier.height(8.dp))
        QuestionHeader(q, lb)
        Spacer(Modifier.height(12.dp))
        AnswerArea(item, response, { if (!revealed) response = it }, revealed)
        Spacer(Modifier.height(12.dp))
        if (!revealed) {
            PrimaryButton("تحقّق", { revealed = true }, Modifier.fillMaxWidth(), enabled = response != null)
        } else {
            Feedback(q, Grader.grade(q, response), null)
            TextButton({ revealed = false; response = null }) { Text("أعد المحاولة") }
        }
    }
}

@Composable
private fun TextSettingsDialog(onDismiss: () -> Unit) {
    val c = LocalContainer.current
    val scope = rememberCoroutineScope()
    val s by c.settings.settings.collectAsStateWithLifecycle(initialValue = Settings())
    AlertDialog(
        onDismissRequest = onDismiss, shape = RoundedCornerShape(24.dp),
        title = { Text("القراءة", style = MaterialTheme.typography.titleLarge) },
        text = {
            Column {
                Text("حجم الخط", style = MaterialTheme.typography.labelLarge)
                Slider(s.textScale, { v -> scope.launch { c.settings.update { it.copy(textScale = v) } } }, valueRange = 0.85f..1.5f, steps = 12)
                Text("نص تجريبي بالحجم المختار: القوة تساوي الكتلة × التسارع.", style = LocalReading.current.body)
                Spacer(Modifier.height(12.dp))
                Text("خط القراءة", style = MaterialTheme.typography.labelLarge)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
                    for (f in ReadingFont.entries) {
                        val sel = s.readingFont == f
                        Surface(
                            onClick = { scope.launch { c.settings.update { it.copy(readingFont = f) } } }, shape = RoundedCornerShape(12.dp),
                            color = if (sel) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = if (sel) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        ) {
                            Text(if (f == ReadingFont.NASKH) "نسخ" else "حديث", style = MaterialTheme.typography.titleMedium.copy(fontFamily = if (f == ReadingFont.NASKH) Naskh else io.github.qamariya.ui.theme.Plex),
                                modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp))
                        }
                    }
                }
            }
        },
        confirmButton = { TextButton(onDismiss) { Text("تم") } },
    )
}

