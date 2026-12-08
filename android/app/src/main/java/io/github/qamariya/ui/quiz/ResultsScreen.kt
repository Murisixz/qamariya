// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.quiz

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import io.github.qamariya.data.LoadedBook
import io.github.qamariya.data.db.AnswerEntity
import io.github.qamariya.data.db.AttemptEntity
import io.github.qamariya.format.Grader
import io.github.qamariya.format.QuizItem
import io.github.qamariya.ui.BookRoute
import io.github.qamariya.ui.LessonRoute
import io.github.qamariya.ui.LocalContainer
import io.github.qamariya.ui.QuizRoute
import io.github.qamariya.ui.QuizSetupRoute
import io.github.qamariya.ui.ResultsRoute
import io.github.qamariya.ui.back
import io.github.qamariya.ui.book.formatDate
import io.github.qamariya.ui.book.percent
import io.github.qamariya.ui.common.LoadingState
import io.github.qamariya.ui.common.MessageState
import io.github.qamariya.ui.common.PrimaryButton
import io.github.qamariya.ui.common.QCard
import io.github.qamariya.ui.common.QTopBar
import io.github.qamariya.ui.common.SectionHeader
import io.github.qamariya.ui.common.SoftButton
import io.github.qamariya.ui.common.WithBook
import io.github.qamariya.ui.common.toColor
import io.github.qamariya.ui.content.Ar
import io.github.qamariya.ui.content.BlockActions
import io.github.qamariya.ui.content.count
import io.github.qamariya.ui.content.num
import io.github.qamariya.ui.theme.GlassProgress
import io.github.qamariya.ui.theme.Q
import io.github.qamariya.ui.theme.QIcons
import io.github.qamariya.ui.theme.ScoreFan

private class AttemptData(val attempt: AttemptEntity, val answers: List<AnswerEntity>, val items: List<QuizItem>)

@Composable
fun ResultsScreen(nav: NavHostController, route: ResultsRoute) {
    val c = LocalContainer.current
    val data by produceState<Result<Pair<AttemptEntity, List<AnswerEntity>>>?>(null, route.attemptId) {
        value = runCatching { (c.quiz.attempt(route.attemptId) ?: error("not found")) to c.quiz.answers(route.attemptId) }
    }
    val d = data
    when {
        d == null -> Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) { LoadingState() }
        d.isFailure -> Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) { MessageState("النتيجة غير موجودة", "ربما حُذف الكتاب أو سجله.") }
        else -> {
            val (a, answers) = d.getOrThrow()
            WithBook(a.bookId, onBack = { nav.back() }) { lb ->
                val items = remember(a.id) { QuizCodec.decodeItems(lb.book, a.itemsJson) }
                Results(nav, lb, AttemptData(a, answers, items), route.fresh)
            }
        }
    }
}

@Composable
private fun Results(nav: NavHostController, lb: LoadedBook, d: AttemptData, fresh: Boolean) {
    val a = d.attempt
    val book = lb.book
    val pct = (a.score * 100).toInt()
    val anim = remember { Animatable(if (fresh) 0f else a.score.toFloat()) }
    LaunchedEffect(a.id) { if (fresh) anim.animateTo(a.score.toFloat(), tween(1100)) }
    val byId = d.answers.associateBy { it.position }
    val wrong = d.items.indices.filter { byId[it]?.correct != true }.map { d.items[it].question.id }
    val unanswered = d.answers.count { !it.answered } + (d.items.size - d.answers.size).coerceAtLeast(0)
    val (title, line) = when {
        pct >= 90 -> "ممتاز!" to "أداء رائع، أنت متمكّن من هذا الجزء."
        pct >= 75 -> "أحسنت" to "مستوى جيد جداً. راجع الأسئلة القليلة التي أخطأت فيها."
        pct >= 50 -> "جيد، وتستطيع أفضل" to "راجع الدروس المرتبطة بالأخطاء ثم أعد المحاولة."
        else -> "بداية تحتاج إلى مراجعة" to "لا بأس، اقرأ شرح الأسئلة وعد إلى الدروس ثم جرّب مرة أخرى."
    }
    var filter by rememberSaveable { mutableStateOf(0) }

    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        QTopBar("النتيجة", subtitle = a.title, onBack = { nav.back() })
        LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp)) {
            item {
                QCard(Modifier.fillMaxWidth(), color = Q.colors.hero, border = Color.Transparent) {
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.BottomCenter) {
                        ScoreFan(anim.value, Modifier.fillMaxWidth(0.8f).aspectRatio(2f))
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(percent((anim.value * 100).toInt()), style = MaterialTheme.typography.displayMedium.copy(fontSize = 40.sp), color = Q.colors.onHero)
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(title, style = MaterialTheme.typography.headlineSmall, color = Q.colors.onHero, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                    Text(line, style = MaterialTheme.typography.bodyMedium, color = Q.colors.onHero.copy(alpha = 0.8f), textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth())
                    Spacer(Modifier.height(14.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        Stat(num(a.correct), "صحيحة", Q.colors.success)
                        Stat(num(a.total - a.correct - unanswered), "خاطئة", Q.colors.danger)
                        Stat(num(unanswered), "دون إجابة", Q.colors.onHero.copy(alpha = 0.7f))
                    }
                    if (a.selfTotal > 0) Text(selfGradedLine(a.selfTotal), style = MaterialTheme.typography.labelSmall, color = Q.colors.onHero.copy(alpha = 0.7f),
                        textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(top = 8.dp))
                    Text(formatDate(a.finishedAt), style = MaterialTheme.typography.labelSmall, color = Q.colors.onHero.copy(alpha = 0.6f), textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(top = 4.dp))
                }
            }
            item {
                Row(Modifier.fillMaxWidth().padding(vertical = 12.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (wrong.isNotEmpty()) PrimaryButton("أعد الأخطاء (${num(wrong.size)})", {
                        nav.navigate(QuizRoute(book.id, "إعادة الأخطاء: ${a.title}", questionIds = wrong.joinToString(","), count = wrong.size, practice = true, seed = System.currentTimeMillis()))
                    }, Modifier.weight(1f), icon = QIcons.Retry)
                    SoftButton("اختبار جديد", { nav.navigate(QuizSetupRoute(book.id)) }, Modifier.weight(1f), icon = QIcons.Quiz)
                }
            }
            // per-unit mastery
            val groups = d.items.indices.groupBy { d.items[it].question.unitId ?: "" }
            if (groups.size > 1 || groups.keys.firstOrNull()?.isNotEmpty() == true) {
                item { SectionHeader("حسب الوحدة") }
                groups.forEach { (unitId, idxs) ->
                    item {
                        val u = book.unit(unitId)
                        val ok = idxs.count { byId[it]?.correct == true }
                        val color = u?.color?.toColor() ?: MaterialTheme.colorScheme.primary
                        Column(Modifier.padding(vertical = 6.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(u?.title ?: "عام", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                                Text("${num(ok)} / ${num(idxs.size)}", style = MaterialTheme.typography.labelLarge, color = color)
                            }
                            Spacer(Modifier.height(4.dp))
                            GlassProgress(ok.toFloat() / idxs.size, color = color, segments = 10, height = 6.dp)
                        }
                    }
                }
            }
            item {
                SectionHeader("مراجعة الإجابات", Modifier.padding(top = 12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(bottom = 6.dp)) {
                    listOf("الكل", "الخاطئة فقط").forEachIndexed { k, l ->
                        Surface(onClick = { filter = k }, shape = RoundedCornerShape(50),
                            color = if (filter == k) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                            contentColor = if (filter == k) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant) {
                            Text(l, style = MaterialTheme.typography.labelLarge, modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp))
                        }
                    }
                }
            }
            itemsIndexed(d.items, key = { i, it -> "$i-${it.question.id}" }) { i, item ->
                val ans = byId[i]
                if (filter == 1 && ans?.correct == true) return@itemsIndexed
                ReviewCard(nav, lb, i, item, ans)
            }
            item {
                TextButton({ nav.navigate(BookRoute(book.id, tab = 1)) { popUpTo<BookRoute> { inclusive = true } } }, Modifier.fillMaxWidth().navigationBarsPadding()) {
                    Text("سجل محاولاتي في هذا الكتاب")
                }
            }
        }
    }
}

@Composable
private fun Stat(value: String, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.headlineSmall, color = color, fontWeight = FontWeight.Bold)
        Text(label, style = MaterialTheme.typography.labelMedium, color = Q.colors.onHero.copy(alpha = 0.75f))
    }
}

@Composable
private fun ReviewCard(nav: NavHostController, lb: LoadedBook, i: Int, item: QuizItem, ans: AnswerEntity?) {
    val q = item.question
    val response = QuizCodec.decode(ans?.responseJson)
    val g = Grader.grade(q, response)
    val color = when { ans?.answered != true -> Q.colors.muted; g.correct -> Q.colors.success; else -> Q.colors.danger }
    var open by rememberSaveable(i) { mutableStateOf(ans?.correct != true) }
    QCard(Modifier.fillMaxWidth().padding(vertical = 6.dp), onClick = { open = !open }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(28.dp).background(color, CircleShape), contentAlignment = Alignment.Center) {
                if (ans?.answered != true) Text("–", color = Color.White)
                else Icon(if (g.correct) QIcons.Check else QIcons.Close, null, Modifier.size(16.dp), tint = Color.White)
            }
            Spacer(Modifier.width(10.dp))
            Text("السؤال ${num(i + 1)}" + if (ans?.answered != true) " · لم تُجب" else "", style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
            Icon(if (open) QIcons.ChevronUp else QIcons.ChevronDown, null, tint = Q.colors.muted)
        }
        if (open) {
            Spacer(Modifier.height(10.dp))
            QuestionHeader(q, lb)
            Spacer(Modifier.height(12.dp))
            AnswerArea(item, response, {}, revealed = true)
            Spacer(Modifier.height(10.dp))
            Feedback(q, g, BlockActions(lb, { _, _ -> }, {}, {}, {}))
            q.lessonId?.let { lid ->
                TextButton({ nav.navigate(LessonRoute(lb.book.id, lid)) }) {
                    Icon(QIcons.Book, null, Modifier.size(18.dp)); Spacer(Modifier.width(6.dp))
                    Text("راجع الدرس: " + (lb.book.lesson(lid)?.title ?: ""), maxLines = 1)
                }
            }
        }
    }
}

/** "N of them were open questions you graded yourself", with Arabic number agreement. */
@Composable
private fun selfGradedLine(n: Int): String {
    val r = n % 100
    return when {
        n == 1 -> "منها سؤال مقالي قيّمته بنفسك."
        n == 2 -> "منها سؤالان مقاليان قيّمتهما بنفسك."
        r in 3..10 -> "منها ${num(n)} أسئلة مقالية قيّمتها بنفسك."
        else -> "منها ${num(n)} سؤالاً مقالياً قيّمتها بنفسك."
    }
}
