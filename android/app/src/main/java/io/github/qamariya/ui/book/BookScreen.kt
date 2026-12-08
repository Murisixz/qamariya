// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.book

import io.github.qamariya.ui.common.StatusBarIcons
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import io.github.qamariya.data.LoadedBook
import io.github.qamariya.data.db.AttemptEntity
import io.github.qamariya.data.db.BookEntity
import io.github.qamariya.data.db.LessonProgressEntity
import io.github.qamariya.format.BookUnit
import io.github.qamariya.format.Lesson
import io.github.qamariya.format.RichText
import io.github.qamariya.ui.BookRoute
import io.github.qamariya.ui.GlossaryRoute
import io.github.qamariya.ui.LessonRoute
import io.github.qamariya.ui.LibraryRoute
import io.github.qamariya.ui.LocalContainer
import io.github.qamariya.ui.PagesRoute
import io.github.qamariya.ui.QuizRoute
import io.github.qamariya.ui.QuizSetupRoute
import io.github.qamariya.ui.ResultsRoute
import io.github.qamariya.ui.back
import io.github.qamariya.ui.common.ConfirmDialog
import io.github.qamariya.ui.common.IconDisc
import io.github.qamariya.ui.common.PrimaryButton
import io.github.qamariya.ui.common.QCard
import io.github.qamariya.ui.common.SectionHeader
import io.github.qamariya.ui.common.SoftButton
import io.github.qamariya.ui.common.Tag
import io.github.qamariya.ui.common.WithBook
import io.github.qamariya.ui.common.toColor
import io.github.qamariya.ui.content.Ar
import io.github.qamariya.ui.content.PackageImage
import io.github.qamariya.ui.content.RichText
import io.github.qamariya.ui.content.count
import io.github.qamariya.ui.content.countOf
import io.github.qamariya.ui.content.scenes3d
import io.github.qamariya.ui.content.digits
import io.github.qamariya.ui.content.num
import io.github.qamariya.ui.theme.ArchShape
import io.github.qamariya.ui.theme.Frieze
import io.github.qamariya.ui.theme.GlassProgress
import io.github.qamariya.ui.theme.Palette
import io.github.qamariya.ui.theme.Q
import io.github.qamariya.ui.theme.QIcons
import io.github.qamariya.ui.theme.QamariyaWindow
import io.github.qamariya.ui.theme.drawLattice
import kotlinx.coroutines.launch
import java.text.DateFormat
import java.util.Date
import java.util.Locale

@Composable
fun BookScreen(nav: NavHostController, route: BookRoute) {
    WithBook(route.bookId, onBack = { nav.back() }) { lb -> BookContent(nav, lb, route.tab) }
}

@Composable
private fun BookContent(nav: NavHostController, lb: LoadedBook, initialTab: Int) {
    val c = LocalContainer.current
    val book = lb.book
    val entity by c.books.observe(book.id).collectAsStateWithLifecycle(initialValue = null)
    val progress by c.progress.observe(book.id).collectAsStateWithLifecycle(initialValue = emptyMap())
    val attempts by c.quiz.attempts(book.id).collectAsStateWithLifecycle(initialValue = emptyList())
    val latest by c.quiz.latestResults(book.id).collectAsStateWithLifecycle(initialValue = emptyList())
    var tab by rememberSaveable { mutableStateOf(initialTab) }
    val accent = book.accentColor?.toColor() ?: MaterialTheme.colorScheme.primary
    val expanded = remember { mutableStateOf(setOf<String>()) }

    Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 48.dp)) {
            item { Header(nav, lb, entity, progress, accent) }
            item { Tabs(tab) { tab = it } }
            when (tab) {
                0 -> contentTab(nav, lb, progress, expanded)
                1 -> quizTab(nav, lb, attempts, latest.filter { !it.correct }.map { it.questionId })
                else -> aboutTab(nav, lb, entity)
            }
        }
        // keeps scrolled content from running under the status bar icons
        Box(Modifier.fillMaxWidth().windowInsetsTopHeight(WindowInsets.statusBars).background(Q.colors.hero))
    }
}

@Composable
private fun Header(nav: NavHostController, lb: LoadedBook, entity: BookEntity?, progress: Map<String, LessonProgressEntity>, accent: Color) {
    val book = lb.book
    val onHero = Q.colors.onHero
    val done = progress.values.count { it.completed }
    val total = book.lessons.size
    Box(Modifier.fillMaxWidth().background(Q.colors.hero)) {
        Canvas(Modifier.matchParentSize()) { drawLattice(Color.White.copy(alpha = 0.045f), 44.dp.toPx()) }
StatusBarIcons(dark = false)
        Column(Modifier.statusBarsPadding()) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                IconButton({ if (!nav.popBackStack()) nav.navigate(LibraryRoute) }) { Icon(QIcons.Back, "رجوع", tint = onHero) }
                Spacer(Modifier.weight(1f))
                if (book.glossary.isNotEmpty()) IconButton({ nav.navigate(GlossaryRoute(book.id)) }) { Icon(QIcons.Glossary, "المصطلحات", tint = onHero) }
            }
            Row(Modifier.padding(start = 20.dp, end = 20.dp, bottom = 20.dp), verticalAlignment = Alignment.Bottom) {
                Box(Modifier.size(width = 96.dp, height = 132.dp).clip(ArchShape(8.dp)).background(accent).padding(4.dp)) {
                    Box(Modifier.fillMaxSize().clip(ArchShape(6.dp)).background(Q.colors.heroDeep)) {
                        val cover = lb.file(book.cover)
                        if (cover != null) PackageImage(cover, null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop, fallbackRatio = 0.72f)
                        else QamariyaWindow(Modifier.fillMaxSize().padding(14.dp), frame = Palette.Gypsum)
                    }
                }
                Spacer(Modifier.width(16.dp))
                Column(Modifier.weight(1f)) {
                    book.grade?.name?.let { Text(it, style = MaterialTheme.typography.labelMedium, color = Palette.Saffron) }
                    Text(book.title, style = MaterialTheme.typography.headlineSmall, color = onHero, maxLines = 3, overflow = TextOverflow.Ellipsis)
                    book.subtitle?.let { Text(it, style = MaterialTheme.typography.bodySmall, color = onHero.copy(alpha = 0.75f), maxLines = 2) }
                    Spacer(Modifier.height(10.dp))
                    GlassProgress(if (total > 0) done.toFloat() / total else 0f, color = Palette.Saffron, segments = 10, height = 5.dp)
                    Spacer(Modifier.height(4.dp))
                    Text("أنجزت ${num(done)} من ${countOf(total, Ar.LESSON)}", style = MaterialTheme.typography.labelSmall, color = onHero.copy(alpha = 0.75f))
                }
            }
            // quick actions
            Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp).padding(bottom = 18.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                val lastLesson = entity?.lastLessonId?.let { book.lesson(it) } ?: book.lessons.firstOrNull()
                HeroAction(QIcons.Book, if (entity?.lastLessonId != null) "تابع الدراسة" else "ابدأ الدراسة", Modifier.weight(1f), primary = true) {
                    lastLesson?.let { nav.navigate(LessonRoute(book.id, it.id)) }
                }
                if (book.original != null) HeroAction(QIcons.Pages, "الكتاب الأصلي", Modifier.weight(1f)) {
                    nav.navigate(PagesRoute(book.id, entity?.lastPage ?: -1))
                }
                HeroAction(QIcons.Quiz, "اختبر نفسك", Modifier.weight(1f)) { nav.navigate(QuizSetupRoute(book.id)) }
            }
            Frieze(Modifier.padding(horizontal = 20.dp).padding(bottom = 10.dp), color = Palette.Saffron.copy(alpha = 0.3f), height = 6.dp)
        }
    }
}

@Composable
private fun HeroAction(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, modifier: Modifier, primary: Boolean = false, onClick: () -> Unit) {
    Surface(
        onClick = onClick, modifier = modifier, shape = RoundedCornerShape(16.dp),
        color = if (primary) Palette.Saffron else Color.White.copy(alpha = 0.10f),
        contentColor = if (primary) Color(0xFF2A1A00) else Q.colors.onHero,
    ) {
        Column(Modifier.padding(vertical = 12.dp, horizontal = 6.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icon, null, Modifier.size(22.dp))
            Spacer(Modifier.height(4.dp))
            Text(label, style = MaterialTheme.typography.labelMedium, maxLines = 1)
        }
    }
}

@Composable
private fun Tabs(selected: Int, onSelect: (Int) -> Unit) {
    val labels = listOf("المحتوى", "الاختبارات", "حول الكتاب")
    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp).background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(16.dp)).padding(4.dp)) {
        labels.forEachIndexed { i, l ->
            val sel = i == selected
            Box(
                Modifier.weight(1f).clip(RoundedCornerShape(12.dp))
                    .background(if (sel) MaterialTheme.colorScheme.surfaceContainerLowest else Color.Transparent)
                    .clickable { onSelect(i) }.padding(vertical = 10.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(l, style = MaterialTheme.typography.labelLarge, color = if (sel) MaterialTheme.colorScheme.primary else Q.colors.muted)
            }
        }
    }
}

// ------------------------------------------------------------------ contents

private fun LazyListScope.contentTab(
    nav: NavHostController, lb: LoadedBook, progress: Map<String, LessonProgressEntity>, expanded: androidx.compose.runtime.MutableState<Set<String>>,
) {
    val book = lb.book
    items(book.units, key = { it.id }) { u ->
        val open = u.id in expanded.value || book.units.size == 1
        UnitCard(lb, u, progress, open, onToggle = { expanded.value = if (u.id in expanded.value) expanded.value - u.id else expanded.value + u.id }, nav = nav)
    }
    if (book.glossary.isNotEmpty()) item {
        QCard(Modifier.padding(horizontal = 16.dp, vertical = 6.dp).fillMaxWidth(), onClick = { nav.navigate(GlossaryRoute(book.id)) }) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconDisc(QIcons.Glossary, Q.colors.teal)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("المصطلحات العلمية", style = MaterialTheme.typography.titleMedium)
                    Text(count(book.glossary.size, Ar.TERM) + " بالعربية والإنجليزية", style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
                }
                Icon(QIcons.ChevronEnd, null, tint = Q.colors.muted)
            }
        }
    }
    item { Box(Modifier.padding(horizontal = 16.dp, vertical = 6.dp)) { BookSourceCard(book.source) } }
}

/** «مصدر الكتاب» at the end of every book. Nothing is guessed: a missing part reads «المصدر غير معروف». */
@Composable
fun BookSourceCard(src: io.github.qamariya.format.BookSource?, modifier: Modifier = Modifier) {
    val unknown = "المصدر غير معروف"
    QCard(modifier.fillMaxWidth(), color = MaterialTheme.colorScheme.surfaceContainer, border = Q.colors.cardBorder) {
        Text("مصدر الكتاب: ${src?.name?.takeIf { it.isNotBlank() } ?: unknown}", style = MaterialTheme.typography.titleSmall)
        src?.evidence?.let { Text(it, style = MaterialTheme.typography.bodySmall, color = Q.colors.muted, modifier = Modifier.padding(top = 2.dp)) }
        Spacer(Modifier.height(8.dp))
        val pdf = src?.pdf?.takeIf { it.isNotBlank() }
        Text("مصدر ملف PDF الأصلي: ${if (pdf != null) "\u2068$pdf\u2069" else unknown}", style = MaterialTheme.typography.titleSmall)
        src?.pdfUrl?.takeIf { it != pdf }?.let { Text("\u2066$it\u2069", style = MaterialTheme.typography.bodySmall, color = Q.colors.muted, modifier = Modifier.padding(top = 2.dp)) }
        src?.pdfEvidence?.let { Text(it, style = MaterialTheme.typography.bodySmall, color = Q.colors.muted, modifier = Modifier.padding(top = 2.dp)) }
    }
}

@Composable
private fun UnitCard(lb: LoadedBook, u: BookUnit, progress: Map<String, LessonProgressEntity>, open: Boolean, onToggle: () -> Unit, nav: NavHostController) {
    val color = u.color?.toColor() ?: MaterialTheme.colorScheme.primary
    val done = u.lessons.count { progress[it.id]?.completed == true }
    val frac = if (u.lessons.isEmpty()) 0f else u.lessons.sumOf { (progress[it.id]?.progress ?: 0f).toDouble() }.toFloat() / u.lessons.size
    QCard(Modifier.padding(horizontal = 16.dp, vertical = 6.dp).fillMaxWidth(), padding = PaddingValues(0.dp)) {
        Row(Modifier.fillMaxWidth().clickable(onClick = onToggle).padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            UnitBadge(u.number, color, frac)
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(unitLabel(u), style = MaterialTheme.typography.labelMedium, color = color)
                Text(u.title, style = MaterialTheme.typography.titleMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
                Text(
                    count(u.lessons.count { it.kind != "review" }, Ar.LESSON) + (if (u.questionCount > 0) " · ${count(u.questionCount, Ar.QUESTION)}" else "") + if (done > 0) " · أنجزت ${num(done)}" else "",
                    style = MaterialTheme.typography.bodySmall, color = Q.colors.muted,
                )
            }
            Icon(if (open) QIcons.ChevronUp else QIcons.ChevronDown, null, tint = Q.colors.muted)
        }
        AnimatedVisibility(open) {
            Column {
                HorizontalDivider(color = Q.colors.cardBorder)
                if (u.objectives.isNotEmpty() || u.intro != null) {
                    Row(Modifier.fillMaxWidth().clickable { nav.navigate(LessonRoute(lb.book.id, u.lessons.firstOrNull()?.id ?: return@clickable)) }.padding(horizontal = 16.dp, vertical = 10.dp)) {
                        Text("مقدمة الوحدة وأهدافها", style = MaterialTheme.typography.labelMedium, color = Q.colors.muted, modifier = Modifier.weight(1f))
                        u.pages?.let { Text("ص ${pageRange(lb, it)}", style = MaterialTheme.typography.labelMedium, color = Q.colors.muted) }
                    }
                }
                u.lessons.forEachIndexed { i, l ->
                    LessonRow(lb, l, i, progress[l.id], color) { nav.navigate(LessonRoute(lb.book.id, l.id)) }
                }
                Row(Modifier.fillMaxWidth().padding(12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SoftButton("اختبار في الوحدة", { nav.navigate(QuizSetupRoute(lb.book.id, units = u.id)) }, Modifier.weight(1f), icon = QIcons.Quiz)
                    u.pages?.let { r -> SoftButton("صفحاتها في الكتاب", { nav.navigate(PagesRoute(lb.book.id, r.first)) }, Modifier.weight(1f), icon = QIcons.Pages) }
                }
            }
        }
    }
}

@Composable
private fun UnitBadge(number: Int?, color: Color, progress: Float) {
    Box(Modifier.size(52.dp), contentAlignment = Alignment.Center) {
        val track = Q.colors.cardBorder
        Canvas(Modifier.fillMaxSize()) {
            val sw = 4.dp.toPx()
            drawArc(track, 0f, 360f, false, style = Stroke(sw), topLeft = androidx.compose.ui.geometry.Offset(sw / 2, sw / 2), size = androidx.compose.ui.geometry.Size(size.width - sw, size.height - sw))
            if (progress > 0f) drawArc(color, -90f, -360f * progress.coerceIn(0f, 1f), false, style = Stroke(sw, cap = StrokeCap.Round), topLeft = androidx.compose.ui.geometry.Offset(sw / 2, sw / 2), size = androidx.compose.ui.geometry.Size(size.width - sw, size.height - sw))
        }
        Box(Modifier.size(38.dp).background(color, CircleShape), contentAlignment = Alignment.Center) {
            Text(number?.let { num(it) } ?: "•", style = MaterialTheme.typography.titleLarge, color = Color.White)
        }
    }
}

@Composable
private fun LessonRow(lb: LoadedBook, l: Lesson, index: Int, p: LessonProgressEntity?, color: Color, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(horizontal = 16.dp, vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(28.dp), contentAlignment = Alignment.Center) {
            when {
                p?.completed == true -> Box(Modifier.size(26.dp).background(color, CircleShape), contentAlignment = Alignment.Center) { Icon(QIcons.Check, "مكتمل", Modifier.size(16.dp), tint = Color.White) }
                (p?.progress ?: 0f) > 0f -> Canvas(Modifier.size(26.dp)) {
                    drawCircle(color.copy(alpha = 0.18f))
                    drawArc(color, -90f, -360f * p!!.progress, true)
                }
                else -> Box(Modifier.size(26.dp).background(color.copy(alpha = 0.12f), CircleShape), contentAlignment = Alignment.Center) {
                    Text(if (l.kind == "review") "✦" else num(index + 1), style = MaterialTheme.typography.labelMedium, color = color)
                }
            }
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(l.title, style = MaterialTheme.typography.bodyLarge, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                l.pages?.let { Text("ص ${pageRange(lb, it)}", style = MaterialTheme.typography.labelSmall, color = Q.colors.muted) }
                if (l.scenes.isNotEmpty()) Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(QIcons.Cube, null, Modifier.size(13.dp), tint = Q.colors.teal)
                    Spacer(Modifier.width(3.dp))
                    Text(count(l.scenes.size, Ar.SCENE), style = MaterialTheme.typography.labelSmall, color = Q.colors.teal)
                }
                val qn = lb.book.lessonQuestions(l.id).size
                if (qn > 0) Text(count(qn, Ar.QUESTION), style = MaterialTheme.typography.labelSmall, color = Q.colors.muted)
            }
        }
    }
}

/** Printed page labels for a range of original page indexes. */
@Composable
fun pageRange(lb: LoadedBook, r: IntRange): String {
    val a = lb.pages.label(r.first).ifEmpty { r.first.toString() }
    val b = lb.pages.label(r.last).ifEmpty { r.last.toString() }
    return digits(if (a == b) a else "$a–$b")
}

fun unitOrdinal(n: Int): String = listOf("", "الأولى", "الثانية", "الثالثة", "الرابعة", "الخامسة", "السادسة", "السابعة", "الثامنة", "التاسعة", "العاشرة",
    "الحادية عشرة", "الثانية عشرة", "الثالثة عشرة", "الرابعة عشرة", "الخامسة عشرة", "السادسة عشرة", "السابعة عشرة",
    "الثامنة عشرة", "التاسعة عشرة", "العشرون").getOrElse(n) { n.toString() }

// ------------------------------------------------------------------ quizzes

private fun LazyListScope.quizTab(nav: NavHostController, lb: LoadedBook, attempts: List<AttemptEntity>, wrongIds: List<String>) {
    val book = lb.book
    item {
        QCard(Modifier.padding(horizontal = 16.dp, vertical = 6.dp).fillMaxWidth(), color = MaterialTheme.colorScheme.surfaceContainerLowest) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconDisc(QIcons.Target, MaterialTheme.colorScheme.primary, 48.dp)
                Spacer(Modifier.width(14.dp))
                Column(Modifier.weight(1f)) {
                    Text("اختبار على مقاسك", style = MaterialTheme.typography.titleMedium)
                    Text("اختر الكتاب كله أو وحدات أو دروساً بعينها، وعدد الأسئلة وأنواعها.", style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
                }
            }
            Spacer(Modifier.height(12.dp))
            PrimaryButton("إنشاء اختبار", { nav.navigate(QuizSetupRoute(book.id)) }, Modifier.fillMaxWidth(), icon = QIcons.Quiz)
        }
    }
    if (wrongIds.isNotEmpty()) item {
        QCard(Modifier.padding(horizontal = 16.dp, vertical = 6.dp).fillMaxWidth(), color = Q.colors.dangerSoft, border = Color.Transparent,
            onClick = {
                nav.navigate(QuizRoute(book.id, "مراجعة أخطائي", questionIds = wrongIds.joinToString(","), count = wrongIds.size, seed = System.currentTimeMillis()))
            }) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconDisc(QIcons.Retry, Q.colors.danger)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text("راجع أخطاءك", style = MaterialTheme.typography.titleMedium)
                    Text("${if (wrongIds.size == 1) "سؤال واحد" else count(wrongIds.size, Ar.QUESTION)} أخطأت ${when (wrongIds.size) { 1 -> "فيه"; 2 -> "فيهما"; else -> "فيها" }} آخر مرة", style = MaterialTheme.typography.bodySmall)
                }
                Icon(QIcons.ChevronEnd, null)
            }
        }
    }
    if (book.tests.isNotEmpty()) {
        item { Box(Modifier.padding(horizontal = 16.dp)) { SectionHeader("اختبارات جاهزة") } }
        items(book.tests, key = { "t-" + it.id }) { t ->
            QCard(Modifier.padding(horizontal = 16.dp, vertical = 5.dp).fillMaxWidth(), onClick = {
                nav.navigate(QuizRoute(book.id, t.title, testId = t.id, practice = false, timed = t.timeLimitMinutes != null, seed = System.currentTimeMillis()))
            }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconDisc(QIcons.Flag, Q.colors.saffron)
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(t.title, style = MaterialTheme.typography.titleSmall)
                        val n = if (t.questionIds.isNotEmpty()) t.questionIds.size else t.pick?.count
                        val bits = listOfNotNull(n?.let { count(it, Ar.QUESTION) }, t.timeLimitMinutes?.let { count(it, Ar.MINUTE) }, t.description)
                        Text(bits.joinToString(" · "), style = MaterialTheme.typography.bodySmall, color = Q.colors.muted, maxLines = 2)
                    }
                    Icon(QIcons.ChevronEnd, null, tint = Q.colors.muted)
                }
            }
        }
    }
    item { Box(Modifier.padding(horizontal = 16.dp).padding(top = 8.dp)) { SectionHeader("سجل المحاولات") } }
    if (attempts.isEmpty()) item {
        Text("لم تُجرِ أي اختبار بعد. نتائجك ستُحفظ هنا لتتابع تقدّمك.", style = MaterialTheme.typography.bodyMedium, color = Q.colors.muted, modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp))
    }
    items(attempts, key = { "a-" + it.id }) { a -> AttemptRow(a) { nav.navigate(ResultsRoute(a.id)) } }
}

@Composable
private fun AttemptRow(a: AttemptEntity, onClick: () -> Unit) {
    val pct = (a.score * 100).toInt()
    val col = when { pct >= 85 -> Q.colors.success; pct >= 60 -> Q.colors.saffron; else -> Q.colors.danger }
    Row(Modifier.fillMaxWidth().clickable(onClick = onClick).padding(horizontal = 20.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(48.dp).background(col.copy(alpha = 0.14f), RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) {
            Text(percent(pct), style = MaterialTheme.typography.titleSmall, color = col, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(a.title, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text("${num(a.correct)} من ${num(a.total)} · ${formatDate(a.finishedAt)}", style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
        }
        Icon(QIcons.ChevronEnd, null, tint = Q.colors.muted)
    }
}

@Composable
fun percent(p: Int): String = if (io.github.qamariya.ui.theme.LocalDigits.current.eastern) "${num(p)}٪" else "$p%"

@Composable
fun formatDate(t: Long): String = digits(DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT, Locale("ar")).format(Date(t)).let { io.github.qamariya.format.ArabicText.westernDigits(it) })

// ------------------------------------------------------------------ about

@OptIn(ExperimentalLayoutApi::class)
private fun LazyListScope.aboutTab(nav: NavHostController, lb: LoadedBook, entity: BookEntity?) {
    val book = lb.book
    item {
        Column(Modifier.padding(horizontal = 16.dp)) {
            if (book.description != null) {
                QCard(Modifier.fillMaxWidth().padding(vertical = 6.dp)) { RichText(book.description!!, style = MaterialTheme.typography.bodyLarge) }
            }
            QCard(Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                Text("محتويات الحزمة", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(10.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Tag(count(book.units.size, Ar.UNIT))
                    Tag(count(book.lessons.size, Ar.LESSON))
                    Tag(count(book.allQuestions.size, Ar.QUESTION))
                    Tag(scenes3d(book.lessons.sumOf { it.scenes.size }), Q.colors.teal)
                    if (book.original != null) Tag("الكتاب الأصلي: " + count(lb.pages.pageCount, Ar.PAGE), Q.colors.saffron)
                    if (book.glossary.isNotEmpty()) Tag(count(book.glossary.size, Ar.TERM))
                }
            }
            val pi = book.packageInfo
            val status = pi?.completenessStatus
            if (status != null || pi?.completenessNotes?.isNotEmpty() == true) {
                val complete = status == "complete"
                QCard(Modifier.fillMaxWidth().padding(vertical = 6.dp), color = if (complete) Q.colors.successSoft else Q.colors.saffronSoft, border = Color.Transparent) {
                    Text(
                        when (status) { "complete" -> "الحزمة مكتملة"; "partial" -> "الحزمة مكتملة جزئياً"; "draft" -> "مسودة"; else -> "حالة الاكتمال" },
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Text("ملاحظات صانع الحزمة حول ما نُقل وما لم يُنقل:", style = MaterialTheme.typography.bodySmall)
                    Spacer(Modifier.height(6.dp))
                    pi?.completenessNotes?.forEach { RichText("• $it", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(vertical = 2.dp)) }
                }
            }
            QCard(Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                InfoRow("الإصدار", digits(book.version))
                book.edition?.let { InfoRow("الطبعة", it) }
                book.publisher?.let { InfoRow("الناشر", it) }
                if (book.authors.isNotEmpty()) InfoRow("المؤلفون", book.authors.joinToString("، "))
                pi?.createdBy?.let { InfoRow("أعدّ الحزمة", it) }
                pi?.license?.let { InfoRow("الترخيص", it) }
                pi?.rights?.let { InfoRow("الحقوق", it) }
                pi?.sourceUrl?.let { InfoRow("المصدر", it) }
                entity?.let { InfoRow("الحجم", digits("%.1f".format(Locale.ROOT, it.sizeBytes / 1048576.0)) + " م.ب") }
                if (lb.warnings.isNotEmpty()) InfoRow("ملاحظات التحقق", count(lb.warnings.size, Ar.NOTE))
            }
            BookSourceCard(book.source, Modifier.padding(vertical = 6.dp))
            if (lb.warnings.isNotEmpty()) {
                var show by remember { mutableStateOf(false) }
                SoftButton(if (show) "إخفاء ملاحظات التحقق" else "عرض ملاحظات التحقق", { show = !show }, Modifier.fillMaxWidth().padding(vertical = 4.dp))
                if (show) lb.warnings.take(60).forEach { Text("• ${it.where}: ${it.message}", style = MaterialTheme.typography.bodySmall, color = Q.colors.muted, modifier = Modifier.padding(vertical = 2.dp)) }
            }
            Spacer(Modifier.height(16.dp))
            DeleteBook(nav, book.id, book.title)
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = Q.colors.muted, modifier = Modifier.width(110.dp))
        Text(value, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun DeleteBook(nav: NavHostController, id: String, title: String) {
    val c = LocalContainer.current
    val scope = rememberCoroutineScope()
    var ask by remember { mutableStateOf(false) }
    SoftButton("حذف الكتاب من الجهاز", { ask = true }, Modifier.fillMaxWidth(), icon = QIcons.Trash)
    if (ask) ConfirmDialog(
        "حذف «$title»؟", "سيُحذف الكتاب وتقدّمك ونتائج اختباراتك فيه من هذا الجهاز. يمكنك استيراده من جديد لاحقاً.", "حذف",
        onConfirm = { ask = false; scope.launch { c.books.delete(id); nav.navigate(LibraryRoute) { popUpTo(LibraryRoute) { inclusive = true } } } },
        onDismiss = { ask = false }, danger = true,
    )
}

@Suppress("unused")
private fun plain(s: String) = RichText.plain(s)

/** "الوحدة الأولى", or «تمهيد» / «ملحق» for unnumbered front and back matter. */
@Composable
fun unitLabel(u: io.github.qamariya.format.BookUnit): String {
    val n = u.number
    return when {
        u.kind == "front" -> "تمهيد"
        u.kind == "back" -> "ملحق"
        n != null -> "الوحدة ${unitOrdinal(n)}"
        else -> "الوحدة"
    }
}
