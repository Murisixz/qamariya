// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.quiz

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TriStateCheckbox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import io.github.qamariya.data.LoadedBook
import io.github.qamariya.data.Settings
import io.github.qamariya.format.BookUnit
import io.github.qamariya.format.QuestionType
import io.github.qamariya.format.QuizBuilder
import io.github.qamariya.format.Selection
import io.github.qamariya.format.SourceKind
import io.github.qamariya.ui.LocalContainer
import io.github.qamariya.ui.QuizRoute
import io.github.qamariya.ui.QuizSetupRoute
import io.github.qamariya.ui.back
import io.github.qamariya.ui.book.unitLabel
import io.github.qamariya.ui.common.PrimaryButton
import io.github.qamariya.ui.common.QCard
import io.github.qamariya.ui.common.QTopBar
import io.github.qamariya.ui.common.SectionHeader
import io.github.qamariya.ui.common.WithBook
import io.github.qamariya.ui.common.toColor
import io.github.qamariya.ui.content.Ar
import io.github.qamariya.ui.content.count
import io.github.qamariya.ui.content.num
import io.github.qamariya.ui.ids
import io.github.qamariya.ui.theme.Q
import io.github.qamariya.ui.theme.QIcons
import kotlinx.coroutines.launch

@Composable
fun QuizSetupScreen(nav: NavHostController, route: QuizSetupRoute) {
    WithBook(route.bookId, onBack = { nav.back() }) { lb -> SetupContent(nav, lb, route) }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SetupContent(nav: NavHostController, lb: LoadedBook, route: QuizSetupRoute) {
    val c = LocalContainer.current
    val book = lb.book
    val scope = rememberCoroutineScope()
    val settings by c.settings.settings.collectAsStateWithLifecycle(initialValue = null)
    val preset = route.units.isNotEmpty() || route.lessons.isNotEmpty()
    var whole by rememberSaveable { mutableStateOf(!preset) }
    var units by rememberSaveable { mutableStateOf(route.units.ids().toSet()) }
    var lessons by rememberSaveable { mutableStateOf(route.lessons.ids().toSet()) }
    var expanded by remember { mutableStateOf(units + book.units.filter { u -> u.lessons.any { it.id in lessons } }.map { it.id }) }
    var countSel by rememberSaveable { mutableStateOf(-1) }
    var practice by rememberSaveable { mutableStateOf<Boolean?>(null) }
    var types by rememberSaveable { mutableStateOf(QuestionType.entries.map { it.key }.toSet()) }
    var sources by rememberSaveable { mutableStateOf(setOf("book", "extra")) }
    val s = settings ?: Settings()
    val qCount = if (countSel == -1) s.quizCount else countSel
    val isPractice = practice ?: s.practiceMode

    val selection = Selection(whole, units, lessons)
    val scoped = remember(whole, units, lessons) { QuizBuilder.questionsFor(book, selection) }
    val pool = scoped.filter { it.type.key in types && ((it.source == SourceKind.BOOK && "book" in sources) || (it.source != SourceKind.BOOK && "extra" in sources)) }

    fun toggleUnit(u: BookUnit) {
        val ids = u.lessons.map { it.id }.toSet()
        if (u.id in units) { units = units - u.id; lessons = lessons - ids }
        else { units = units + u.id; lessons = lessons - ids; whole = false }
    }
    fun toggleLesson(u: BookUnit, id: String) {
        val all = u.lessons.map { it.id }.toSet()
        if (u.id in units) { units = units - u.id; lessons = lessons + (all - id) }
        else if (id in lessons) lessons = lessons - id
        else {
            lessons = lessons + id
            if (all.all { it in lessons }) { units = units + u.id; lessons = lessons - all }
        }
        whole = false
    }

    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        QTopBar("اختبار جديد", subtitle = book.title, onBack = { nav.back() })
        LazyColumn(Modifier.weight(1f), contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)) {
            item { SectionHeader("ماذا تريد أن تراجع؟") }
            item {
                QCard(Modifier.fillMaxWidth().padding(vertical = 4.dp), onClick = { whole = !whole; if (whole) { units = emptySet(); lessons = emptySet() } },
                    color = if (whole) MaterialTheme.colorScheme.primary.copy(alpha = 0.08f) else MaterialTheme.colorScheme.surfaceContainerLow,
                    border = if (whole) MaterialTheme.colorScheme.primary else Q.colors.cardBorder) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(whole, { whole = it; if (it) { units = emptySet(); lessons = emptySet() } })
                        Column(Modifier.weight(1f)) {
                            Text("الكتاب كاملاً", style = MaterialTheme.typography.titleMedium)
                            Text(count(book.allQuestions.size, Ar.QUESTION) + " من كل الوحدات", style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
                        }
                    }
                }
            }
            item { Text("أو اختر وحدات ودروساً بعينها:", style = MaterialTheme.typography.labelLarge, color = Q.colors.muted, modifier = Modifier.padding(top = 10.dp, bottom = 4.dp)) }
            // Units without questions (e.g. a preface) have nothing to quiz on.
            items(book.units.filter { it.questionCount > 0 }, key = { it.id }) { u ->
                val color = u.color?.toColor() ?: MaterialTheme.colorScheme.primary
                val selLessons = u.lessons.count { it.id in lessons }
                val st = when {
                    whole || u.id in units -> ToggleableState.On
                    selLessons > 0 -> ToggleableState.Indeterminate
                    else -> ToggleableState.Off
                }
                val open = u.id in expanded
                Surface(Modifier.fillMaxWidth().padding(vertical = 4.dp), shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surfaceContainerLow, border = BorderStroke(1.dp, Q.colors.cardBorder)) {
                    Column {
                        Row(Modifier.fillMaxWidth().padding(end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                            TriStateCheckbox(st, { if (whole) { whole = false; units = book.units.map { it.id }.toSet() - u.id } else toggleUnit(u) },
                                colors = CheckboxDefaults.colors(checkedColor = color))
                            Column(Modifier.weight(1f).clickable { expanded = if (open) expanded - u.id else expanded + u.id }.padding(vertical = 10.dp)) {
                                Text(unitLabel(u), style = MaterialTheme.typography.labelSmall, color = color)
                                Text(u.title, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                Text(count(u.questionCount, Ar.QUESTION), style = MaterialTheme.typography.labelSmall, color = Q.colors.muted)
                            }
                            IconButton({ expanded = if (open) expanded - u.id else expanded + u.id }) { Icon(if (open) QIcons.ChevronUp else QIcons.ChevronDown, "الدروس", tint = Q.colors.muted) }
                        }
                        AnimatedVisibility(open) {
                            Column {
                                HorizontalDivider(color = Q.colors.cardBorder)
                                u.lessons.filter { book.lessonQuestions(it.id).isNotEmpty() }.forEach { l ->
                                    val on = whole || u.id in units || l.id in lessons
                                    Row(Modifier.fillMaxWidth().clickable {
                                        if (whole) { whole = false; units = book.units.map { it.id }.toSet() }
                                        toggleLesson(u, l.id)
                                    }.padding(start = 24.dp, end = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Checkbox(on, null, colors = CheckboxDefaults.colors(checkedColor = color))
                                        Spacer(Modifier.width(6.dp))
                                        Text(l.title, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f).padding(vertical = 10.dp), maxLines = 2, overflow = TextOverflow.Ellipsis)
                                        Text(num(book.lessonQuestions(l.id).size), style = MaterialTheme.typography.labelSmall, color = Q.colors.muted)
                                    }
                                }
                            }
                        }
                    }
                }
            }
            item { SectionHeader("عدد الأسئلة", Modifier.padding(top = 12.dp)) }
            item {
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (n in listOf(5, 10, 20, 30, 0)) {
                        val sel = qCount == n
                        val enabled = n == 0 || n <= pool.size || (sel)
                        Choice(if (n == 0) "الكل (${num(pool.size)})" else num(n), sel, enabled) { countSel = n; scope.launch { c.settings.update { it.copy(quizCount = n) } } }
                    }
                }
            }
            item { SectionHeader("مصدر الأسئلة", Modifier.padding(top = 12.dp)) }
            item {
                val nBook = scoped.count { it.source == SourceKind.BOOK }
                val nExtra = scoped.size - nBook
                Column {
                    ToggleRow("أسئلة الكتاب", "أسئلة التقويم والأنشطة كما وردت في الكتاب (${num(nBook)})", "book" in sources) { sources = if (it) sources + "book" else sources - "book" }
                    ToggleRow("أسئلة تدريبية إضافية", "أُعدّت لهذا التطبيق لتغطية كل درس (${num(nExtra)})", "extra" in sources) { sources = if (it) sources + "extra" else sources - "extra" }
                }
            }
            item { SectionHeader("أنواع الأسئلة", Modifier.padding(top = 12.dp)) }
            item {
                val present = scoped.groupingBy { it.type }.eachCount()
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    QuestionType.entries.filter { (present[it] ?: 0) > 0 }.forEach { t ->
                        val sel = t.key in types
                        Choice("${typeLabel(t)} (${num(present[t] ?: 0)})", sel, true) { types = if (sel) types - t.key else types + t.key }
                    }
                }
            }
            item { SectionHeader("طريقة الاختبار", Modifier.padding(top = 12.dp)) }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ModeCard("تدريب", "ترى الإجابة الصحيحة وشرحها بعد كل سؤال", isPractice, Modifier.weight(1f)) { practice = true; scope.launch { c.settings.update { it.copy(practiceMode = true) } } }
                    ModeCard("اختبار", "تجيب عن كل الأسئلة ثم ترى نتيجتك", !isPractice, Modifier.weight(1f)) { practice = false; scope.launch { c.settings.update { it.copy(practiceMode = false) } } }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
        Surface(color = MaterialTheme.colorScheme.surfaceContainerLowest, shadowElevation = 8.dp) {
            Column(Modifier.navigationBarsPadding().padding(16.dp)) {
                val n = if (qCount == 0) pool.size else minOf(qCount, pool.size)
                if (pool.isEmpty()) Text(if (selection.isEmpty) "اختر الكتاب كاملاً أو وحدة أو درساً على الأقل." else "لا توجد أسئلة تطابق اختيارك.", style = MaterialTheme.typography.bodySmall, color = Q.colors.danger, modifier = Modifier.padding(bottom = 8.dp))
                PrimaryButton(if (pool.isEmpty()) "ابدأ" else "ابدأ · ${count(n, Ar.QUESTION)}", {
                    val title = when {
                        whole -> "اختبار في الكتاب كاملاً"
                        units.size == 1 && lessons.isEmpty() -> "اختبار: " + (book.unit(units.first())?.title ?: "")
                        units.isEmpty() && lessons.size == 1 -> "اختبار: " + (book.lesson(lessons.first())?.title ?: "")
                        else -> "اختبار مخصص"
                    }
                    nav.navigate(QuizRoute(
                        book.id, title, whole = whole, units = units.joinToString(","), lessons = lessons.joinToString(","),
                        count = n, types = types.joinToString(","), sources = sources.joinToString(","), practice = isPractice, seed = System.currentTimeMillis(),
                    )) { popUpTo<QuizSetupRoute> { inclusive = true } }
                }, Modifier.fillMaxWidth(), enabled = pool.isNotEmpty(), icon = QIcons.Play)
            }
        }
    }
}

@Composable
private fun Choice(text: String, selected: Boolean, enabled: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick, enabled = enabled, shape = RoundedCornerShape(12.dp),
        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLow,
        contentColor = if (selected) MaterialTheme.colorScheme.onPrimary else if (enabled) MaterialTheme.colorScheme.onSurface else Q.colors.muted.copy(alpha = 0.5f),
        border = BorderStroke(1.dp, if (selected) Color.Transparent else Q.colors.cardBorder),
    ) {
        Row(Modifier.padding(horizontal = 14.dp, vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
            if (selected) { Icon(QIcons.Check, null, Modifier.size(16.dp)); Spacer(Modifier.width(6.dp)) }
            Text(text, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
private fun ToggleRow(title: String, sub: String, on: Boolean, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth().clickable { onChange(!on) }.padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(sub, style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
        }
        Switch(on, onChange)
    }
}

@Composable
private fun ModeCard(title: String, sub: String, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    val p = MaterialTheme.colorScheme.primary
    Surface(onClick = onClick, modifier = modifier, shape = RoundedCornerShape(16.dp),
        color = if (selected) p.copy(alpha = 0.08f) else MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) p else Q.colors.cardBorder)) {
        Column(Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(18.dp).background(if (selected) p else Color.Transparent, RoundedCornerShape(50)).then(if (!selected) Modifier.background(Q.colors.cardBorder, RoundedCornerShape(50)) else Modifier))
                Spacer(Modifier.width(8.dp))
                Text(title, style = MaterialTheme.typography.titleMedium, color = if (selected) p else MaterialTheme.colorScheme.onSurface)
            }
            Spacer(Modifier.height(4.dp))
            Text(sub, style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
        }
    }
}

