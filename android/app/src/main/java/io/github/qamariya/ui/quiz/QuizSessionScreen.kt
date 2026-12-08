// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.quiz

import androidx.compose.ui.graphics.luminance
import io.github.qamariya.ui.common.StatusBarIcons
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import io.github.qamariya.AppContainer
import io.github.qamariya.data.LoadedBook
import io.github.qamariya.data.db.AnswerEntity
import io.github.qamariya.data.db.AttemptEntity
import io.github.qamariya.format.ArabicText
import io.github.qamariya.format.Grader
import io.github.qamariya.ui.content.Ar
import io.github.qamariya.format.QuestionType
import io.github.qamariya.format.QuizBuilder
import io.github.qamariya.format.QuizItem
import io.github.qamariya.format.QuizOptions
import io.github.qamariya.format.Response
import io.github.qamariya.format.Selection
import io.github.qamariya.format.SourceKind
import io.github.qamariya.ui.LessonRoute
import io.github.qamariya.ui.LocalContainer
import io.github.qamariya.ui.QuizRoute
import io.github.qamariya.ui.ResultsRoute
import io.github.qamariya.ui.back
import io.github.qamariya.ui.common.ConfirmDialog
import io.github.qamariya.ui.common.MessageState
import io.github.qamariya.ui.common.PrimaryButton
import io.github.qamariya.ui.common.SoftButton
import io.github.qamariya.ui.common.WithBook
import io.github.qamariya.ui.content.BlockActions
import io.github.qamariya.ui.content.digits
import io.github.qamariya.ui.content.num
import io.github.qamariya.ui.ids
import io.github.qamariya.ui.theme.Palette
import io.github.qamariya.ui.theme.Q
import io.github.qamariya.ui.theme.QIcons
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

class QuizSessionModel(private val c: AppContainer, val route: QuizRoute, lb: LoadedBook) : ViewModel() {
    val book = lb.book
    val items: List<QuizItem>
    val timeLimitSec: Int?
    val responses = mutableStateMapOf<Int, Response>()
    val checked = mutableStateMapOf<Int, Boolean>()
    var index by mutableIntStateOf(0)
    var hintShown by mutableStateOf(setOf<Int>())
    val startedAt = System.currentTimeMillis()
    var elapsed by mutableLongStateOf(0L)
    var saving by mutableStateOf(false)

    init {
        val test = route.testId.takeIf { it.isNotEmpty() }?.let { id -> book.tests.firstOrNull { it.id == id } }
        val ids = route.questionIds.ids()
        items = when {
            test != null -> QuizBuilder.buildTest(book, test, route.seed)
            ids.isNotEmpty() -> {
                val rnd = Random(route.seed)
                ids.mapNotNull { book.question(it) }.shuffled(rnd).take(route.count.coerceAtLeast(1)).map { QuizBuilder.prepare(it, rnd) }
            }
            else -> {
                val types = route.types.ids().mapNotNull { QuestionType.of(it) }.toSet().ifEmpty { QuestionType.entries.toSet() }
                val src = route.sources.ids().toSet()
                val sources = buildSet {
                    if (src.isEmpty() || "book" in src) add(SourceKind.BOOK)
                    if (src.isEmpty() || "extra" in src) { add(SourceKind.AUTHOR); add(SourceKind.GENERATED) }
                }
                QuizBuilder.build(book, Selection(route.whole, route.units.ids().toSet(), route.lessons.ids().toSet()),
                    QuizOptions(count = route.count.takeIf { it > 0 }, types = types, sources = sources, seed = route.seed))
            }
        }
        timeLimitSec = test?.timeLimitMinutes?.let { it * 60 }
    }

    val practice get() = route.practice
    val current get() = items.getOrNull(index)
    fun answered(i: Int) = responses[i] != null

    fun setResponse(r: Response?) { if (checked[index] == true) return; if (r == null) responses.remove(index) else responses[index] = r }

    fun check() { checked[index] = true }

    /** Grades everything, stores the attempt and returns its id. */
    fun finish(onSaved: (Long) -> Unit) {
        if (saving) return
        saving = true
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            val grades = items.mapIndexed { i, it -> Grader.grade(it.question, responses[i]) }
            val total = items.size
            val correct = grades.count { it.correct }
            val score = if (total == 0) 0.0 else grades.sumOf { it.score } / total
            val attempt = AttemptEntity(
                bookId = book.id, title = route.title, scopeLabel = scopeLabel(), mode = if (practice) "practice" else "exam",
                startedAt = startedAt, finishedAt = now, total = total, correct = correct,
                autoTotal = items.count { it.question.type.autoGraded },
                selfTotal = items.indices.count { !items[it].question.type.autoGraded && responses[it] != null },
                score = score, itemsJson = QuizCodec.encodeItems(items),
            )
            val answers = items.mapIndexed { i, it ->
                AnswerEntity(0, book.id, it.question.id, i, grades[i].correct, grades[i].autoGraded, responses[i] != null, QuizCodec.encode(responses[i]), now)
            }
            onSaved(c.quiz.save(attempt, answers))
        }
    }

    private fun scopeLabel(): String = when {
        route.testId.isNotEmpty() -> "اختبار جاهز"
        route.questionIds.isNotEmpty() -> "أسئلة مختارة"
        route.whole -> "الكتاب كاملاً"
        else -> listOfNotNull(
            route.units.ids().takeIf { it.isNotEmpty() }?.let { countLabel(it.size, Ar.UNIT) },
            route.lessons.ids().takeIf { it.isNotEmpty() }?.let { countLabel(it.size, Ar.LESSON) },
        ).joinToString(" و")
    }

    /** Stored label text (not composed), so it always uses Eastern digits. */
    private fun countLabel(n: Int, w: Ar): String = when {
        n == 1 -> "${w.one} ${if (w.feminine) "واحدة" else "واحد"}"
        n == 2 -> w.two
        n % 100 in 3..10 -> "${ArabicText.easternDigits(n.toString())} ${w.few}"
        else -> "${ArabicText.easternDigits(n.toString())} ${w.many}"
    }
}

@Composable
fun QuizSessionScreen(nav: NavHostController, route: QuizRoute) {
    WithBook(route.bookId, onBack = { nav.back() }) { lb ->
        val c = LocalContainer.current
        val vm = viewModel(key = "quiz-${route.seed}-${route.bookId}") { QuizSessionModel(c, route, lb) }
        if (vm.items.isEmpty()) {
            Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                MessageState("لا توجد أسئلة", "لم نجد أسئلة تطابق هذا الاختيار.") { SoftButton("رجوع", { nav.back() }) }
            }
        } else Session(nav, lb, vm)
    }
}

@Composable
private fun Session(nav: NavHostController, lb: LoadedBook, vm: QuizSessionModel) {
    var confirmExit by remember { mutableStateOf(false) }
    var confirmFinish by remember { mutableStateOf(false) }
    val item = vm.current ?: return
    val i = vm.index
    val isChecked = vm.checked[i] == true
    val last = i == vm.items.lastIndex
    val finish = { vm.finish { id -> nav.navigate(ResultsRoute(id, fresh = true)) { popUpTo<QuizRoute> { inclusive = true } } } }

    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            vm.elapsed = (System.currentTimeMillis() - vm.startedAt) / 1000
            if (vm.timeLimitSec != null && vm.elapsed >= vm.timeLimitSec) { finish(); break }
        }
    }
    BackHandler { confirmExit = true }

    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        // header
        Surface(color = MaterialTheme.colorScheme.background) {
            StatusBarIcons(dark = MaterialTheme.colorScheme.background.luminance() > 0.5f)
            Column(Modifier.fillMaxWidth().statusBarsPadding()) {
                Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp).padding(top = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    IconButton({ confirmExit = true }) { Icon(QIcons.Close, "إنهاء") }
                    Column(Modifier.weight(1f)) {
                        Text(vm.route.title, style = MaterialTheme.typography.labelMedium, color = Q.colors.muted, maxLines = 1)
                        Text("السؤال ${num(i + 1)} من ${num(vm.items.size)}", style = MaterialTheme.typography.titleMedium)
                    }
                    val shown = vm.timeLimitSec?.let { (it - vm.elapsed).coerceAtLeast(0) } ?: vm.elapsed
                    Row(Modifier.padding(end = 12.dp).background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(50)).padding(horizontal = 10.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(QIcons.Timer, null, Modifier.size(15.dp), tint = if (vm.timeLimitSec != null && shown < 60) Q.colors.danger else Q.colors.muted)
                        Spacer(Modifier.width(4.dp))
                        Text(digits("%d:%02d".format(shown / 60, shown % 60)), style = MaterialTheme.typography.labelMedium)
                    }
                }
                SegmentStrip(vm)
            }
        }
        // question
        AnimatedContent(i, transitionSpec = { fadeIn() togetherWith fadeOut() }, modifier = Modifier.weight(1f), label = "q") { qi ->
            val it2 = vm.items[qi]
            val checkedHere = vm.checked[qi] == true
            Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp, vertical = 12.dp)) {
                QuestionHeader(it2.question, lb)
                Spacer(Modifier.height(16.dp))
                AnswerArea(it2, vm.responses[qi], vm::setResponse, revealed = checkedHere)
                val hint = it2.question.hint
                if (hint != null && !checkedHere) {
                    Spacer(Modifier.height(10.dp))
                    if (qi in vm.hintShown) HintBox(hint)
                    else TextButton({ vm.hintShown = vm.hintShown + qi }) { Icon(QIcons.Hint, null, Modifier.size(18.dp)); Spacer(Modifier.width(6.dp)); Text("تلميح") }
                }
                AnimatedVisibility(checkedHere) {
                    Column(Modifier.padding(top = 14.dp)) {
                        Feedback(it2.question, Grader.grade(it2.question, vm.responses[qi]), BlockActions(lb, { _, _ -> }, {}, {}, {}))
                        val lessonId = it2.question.lessonId
                        if (lessonId != null) TextButton({ nav.navigate(LessonRoute(lb.book.id, lessonId)) }) {
                            Icon(QIcons.Book, null, Modifier.size(18.dp)); Spacer(Modifier.width(6.dp))
                            Text("راجع الدرس: " + (lb.book.lesson(lessonId)?.title ?: ""), maxLines = 1)
                        }
                    }
                }
                Spacer(Modifier.height(24.dp))
            }
        }
        // actions
        Surface(color = MaterialTheme.colorScheme.surfaceContainerLowest, shadowElevation = 8.dp) {
            Row(Modifier.fillMaxWidth().navigationBarsPadding().imePadding().padding(12.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                if (vm.practice) {
                    when {
                        !isChecked && item.question.type == QuestionType.OPEN -> {
                            PrimaryButton(if (vm.answered(i)) "التالي" else "تخطَّ", {
                                if (vm.answered(i)) vm.check()
                                if (last) finish() else vm.index++
                            }, Modifier.weight(1f), icon = QIcons.Forward)
                        }
                        !isChecked -> {
                            SoftButton("تخطَّ", { if (last) confirmFinish = true else vm.index++ }, Modifier.weight(0.6f))
                            PrimaryButton("تحقّق", { vm.check() }, Modifier.weight(1f), enabled = vm.answered(i), icon = QIcons.Check)
                        }
                        else -> PrimaryButton(if (last) "عرض النتيجة" else "السؤال التالي", { if (last) finish() else vm.index++ }, Modifier.weight(1f),
                            icon = if (last) QIcons.Flag else QIcons.Forward, enabled = !vm.saving)
                    }
                } else {
                    SoftButton("السابق", { vm.index-- }, Modifier.weight(0.7f), enabled = i > 0, icon = QIcons.Back)
                    if (last) PrimaryButton("إنهاء الاختبار", { confirmFinish = true }, Modifier.weight(1f), icon = QIcons.Flag, color = Palette.Saffron, onColor = Color(0xFF2A1A00))
                    else PrimaryButton("التالي", { vm.index++ }, Modifier.weight(1f), icon = QIcons.Forward)
                }
            }
        }
    }

    if (confirmExit) ConfirmDialog("الخروج من الاختبار؟", "لن تُحفظ إجاباتك في هذا الاختبار إن خرجت الآن.", "خروج",
        onConfirm = { confirmExit = false; nav.back() }, onDismiss = { confirmExit = false }, danger = true)
    if (confirmFinish) {
        val missing = vm.items.indices.count { !vm.answered(it) }
        ConfirmDialog("إنهاء الاختبار؟", if (missing > 0) "لم تُجب عن ${num(missing)} من الأسئلة. ستُحسب غير صحيحة." else "أجبت عن جميع الأسئلة.", "عرض النتيجة",
            onConfirm = { confirmFinish = false; finish() }, onDismiss = { confirmFinish = false })
    }
}

/** One segment per question: answered, correct or wrong (practice) — tap to jump in exam mode. */
@Composable
private fun SegmentStrip(vm: QuizSessionModel) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(3.dp)) {
        vm.items.forEachIndexed { k, it ->
            val color = when {
                vm.checked[k] == true -> if (Grader.grade(it.question, vm.responses[k]).correct) Q.colors.success else Q.colors.danger
                vm.answered(k) -> MaterialTheme.colorScheme.primary
                else -> Q.colors.cardBorder
            }
            Box(
                Modifier.weight(1f).height(if (k == vm.index) 8.dp else 6.dp).clip(RoundedCornerShape(3.dp)).background(color)
                    .then(if (!vm.practice) Modifier.clickable { vm.index = k } else Modifier),
            )
        }
    }
}
