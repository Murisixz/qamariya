// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.quiz

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import io.github.qamariya.data.LoadedBook
import io.github.qamariya.format.GradeResult
import io.github.qamariya.format.Question
import io.github.qamariya.format.QuestionType
import io.github.qamariya.format.QuizItem
import io.github.qamariya.format.Response
import io.github.qamariya.format.SourceKind
import io.github.qamariya.ui.common.Tag
import io.github.qamariya.ui.content.BlockActions
import io.github.qamariya.ui.content.BlockView
import io.github.qamariya.ui.content.PackageImage
import io.github.qamariya.ui.content.RichText
import io.github.qamariya.ui.content.digits
import io.github.qamariya.ui.content.num
import io.github.qamariya.ui.theme.LocalReading
import io.github.qamariya.ui.theme.Q
import io.github.qamariya.ui.theme.QIcons

private val LETTERS = listOf("أ", "ب", "ج", "د", "هـ", "و", "ز", "ح")

fun typeLabel(t: QuestionType) = when (t) {
    QuestionType.MCQ -> "اختيار من متعدد"
    QuestionType.MULTI -> "اختر كل الإجابات الصحيحة"
    QuestionType.TRUE_FALSE -> "صواب أم خطأ"
    QuestionType.FILL -> "أكمل الفراغ"
    QuestionType.NUMERIC -> "مسألة حسابية"
    QuestionType.ORDER -> "رتّب"
    QuestionType.MATCH -> "صِل"
    QuestionType.OPEN -> "سؤال مقالي"
}

/** Header tags + stem + image for a question. */
@Composable
fun QuestionHeader(q: Question, lb: LoadedBook, onPage: ((Int) -> Unit)? = null) {
    @OptIn(ExperimentalLayoutApi::class)
    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Tag(typeLabel(q.type))
        when (q.source) {
            SourceKind.BOOK -> Tag(q.page?.let { "من الكتاب · ص ${digits(lb.pages.label(it).ifEmpty { it.toString() })}" } ?: "من الكتاب", Q.colors.saffron,
                modifier = if (q.page != null && onPage != null) Modifier.then(Modifier) else Modifier)
            SourceKind.GENERATED -> Tag("سؤال تدريبي إضافي", Q.colors.teal)
            SourceKind.AUTHOR -> Tag("سؤال إضافي", Q.colors.teal)
        }
        if (q.difficulty >= 3) Tag("متقدّم", Q.colors.danger)
    }
    Spacer(Modifier.height(12.dp))
    val stem = if (q.type == QuestionType.FILL) numberBlanks(q.stem) else q.stem
    RichText(stem, style = LocalReading.current.body.copy(fontWeight = FontWeight.Medium))
    q.image?.let { img ->
        Spacer(Modifier.height(10.dp))
        Surface(shape = RoundedCornerShape(12.dp), color = Color.White) { PackageImage(lb.file(img), null, Modifier.fillMaxWidth().padding(6.dp)) }
    }
}

/** "____" → "(١) ______" so blanks match the numbered answer fields. */
@Composable
private fun numberBlanks(stem: String): String {
    val eastern = io.github.qamariya.ui.theme.LocalDigits.current.eastern
    var k = 0
    return Question.BLANK_REGEX.replace(stem) { k++; "**(${if (eastern) io.github.qamariya.format.ArabicText.easternDigits(k.toString()) else k.toString()})** ______" }
}

/**
 * The answer area for any question type.
 * [revealed]: show correctness and the right answer; inputs become read-only.
 */
@Composable
fun AnswerArea(item: QuizItem, response: Response?, onResponse: (Response?) -> Unit, revealed: Boolean) {
    val q = item.question
    when (q.type) {
        QuestionType.MCQ -> Choices(item, response, onResponse, revealed, multi = false)
        QuestionType.MULTI -> Choices(item, response, onResponse, revealed, multi = true)
        QuestionType.TRUE_FALSE -> TrueFalse(q, response as? Response.Bool, onResponse, revealed)
        QuestionType.FILL -> Fill(q, response as? Response.Texts, onResponse, revealed)
        QuestionType.NUMERIC -> Numeric(q, response as? Response.Number, onResponse, revealed)
        QuestionType.ORDER -> Order(item, response as? Response.Order, onResponse, revealed)
        QuestionType.MATCH -> Match(item, response as? Response.Match, onResponse, revealed)
        QuestionType.OPEN -> Open(q, response as? Response.SelfAssessed, onResponse, revealed)
    }
}

private enum class Mark { NONE, SELECTED, CORRECT, WRONG, MISSED }

@Composable
private fun OptionCard(letter: String?, text: String, mark: Mark, enabled: Boolean, square: Boolean = false, onClick: () -> Unit) {
    val primary = MaterialTheme.colorScheme.primary
    val (bg, border, badge) = when (mark) {
        Mark.NONE -> Triple(MaterialTheme.colorScheme.surfaceContainerLowest, MaterialTheme.colorScheme.outlineVariant, Q.colors.muted)
        Mark.SELECTED -> Triple(primary.copy(alpha = 0.08f), primary, primary)
        Mark.CORRECT -> Triple(Q.colors.successSoft, Q.colors.success, Q.colors.success)
        Mark.WRONG -> Triple(Q.colors.dangerSoft, Q.colors.danger, Q.colors.danger)
        Mark.MISSED -> Triple(Q.colors.successSoft.copy(alpha = 0.5f), Q.colors.success.copy(alpha = 0.6f), Q.colors.success)
    }
    Surface(
        onClick = onClick, enabled = enabled, shape = RoundedCornerShape(14.dp), color = bg,
        border = BorderStroke(if (mark == Mark.NONE) 1.dp else 1.8.dp, border), modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
    ) {
        Row(Modifier.padding(horizontal = 12.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            val shape = if (square) RoundedCornerShape(7.dp) else CircleShape
            Surface(shape = shape, color = if (mark == Mark.NONE) Color.Transparent else badge, border = if (mark == Mark.NONE) BorderStroke(1.5.dp, badge) else null, modifier = Modifier.size(30.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    when (mark) {
                        Mark.CORRECT, Mark.MISSED -> Icon(QIcons.Check, null, Modifier.size(16.dp), tint = Color.White)
                        Mark.WRONG -> Icon(QIcons.Close, null, Modifier.size(16.dp), tint = Color.White)
                        Mark.SELECTED -> if (letter != null) Text(letter, style = MaterialTheme.typography.labelLarge, color = Color.White) else Icon(QIcons.Check, null, Modifier.size(16.dp), tint = Color.White)
                        Mark.NONE -> if (letter != null) Text(letter, style = MaterialTheme.typography.labelLarge, color = badge)
                    }
                }
            }
            Spacer(Modifier.width(12.dp))
            RichText(text, style = LocalReading.current.body, modifier = Modifier.weight(1f))
        }
    }
}

@Composable
private fun Choices(item: QuizItem, response: Response?, onResponse: (Response?) -> Unit, revealed: Boolean, multi: Boolean) {
    val q = item.question
    val chosen: Set<Int> = when (response) { is Response.Choice -> setOf(response.index); is Response.Choices -> response.indexes; else -> emptySet() }
    val correct: Set<Int> = if (multi) q.answerIndexes else setOfNotNull(q.answerIndex)
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (multi) Text("قد تكون أكثر من إجابة صحيحة", style = MaterialTheme.typography.labelMedium, color = Q.colors.muted)
        item.choiceOrder.forEachIndexed { pos, idx ->
            val sel = idx in chosen
            val mark = when {
                !revealed -> if (sel) Mark.SELECTED else Mark.NONE
                idx in correct && sel -> Mark.CORRECT
                idx in correct -> Mark.MISSED
                sel -> Mark.WRONG
                else -> Mark.NONE
            }
            OptionCard(LETTERS.getOrNull(pos), q.choices[idx], mark, enabled = !revealed, square = multi) {
                if (multi) {
                    val next = if (sel) chosen - idx else chosen + idx
                    onResponse(if (next.isEmpty()) null else Response.Choices(next))
                } else onResponse(Response.Choice(idx))
            }
        }
    }
}

@Composable
private fun TrueFalse(q: Question, r: Response.Bool?, onResponse: (Response?) -> Unit, revealed: Boolean) {
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        for (v in listOf(true, false)) {
            val sel = r?.value == v
            val mark = when {
                !revealed -> if (sel) Mark.SELECTED else Mark.NONE
                q.answerBool == v && sel -> Mark.CORRECT
                q.answerBool == v -> Mark.MISSED
                sel -> Mark.WRONG
                else -> Mark.NONE
            }
            Box(Modifier.weight(1f)) { OptionCard(null, if (v) "صواب" else "خطأ", mark, !revealed) { onResponse(Response.Bool(v)) } }
        }
    }
    val correction = q.correction
    if (revealed && q.answerBool == false && correction != null) {
        Spacer(Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth().background(Q.colors.successSoft, RoundedCornerShape(12.dp)).padding(12.dp)) {
            Text("التصويب: ", style = MaterialTheme.typography.labelLarge, color = Q.colors.success)
            RichText(correction, style = LocalReading.current.body, modifier = Modifier.weight(1f))
        }
    }
}

@Composable
private fun fieldColors(ok: Boolean?) = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = when (ok) { true -> Q.colors.success; false -> Q.colors.danger; null -> MaterialTheme.colorScheme.primary },
    unfocusedBorderColor = when (ok) { true -> Q.colors.success; false -> Q.colors.danger; null -> MaterialTheme.colorScheme.outlineVariant },
    disabledBorderColor = when (ok) { true -> Q.colors.success; false -> Q.colors.danger; null -> MaterialTheme.colorScheme.outlineVariant },
    disabledTextColor = MaterialTheme.colorScheme.onSurface,
    focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
    disabledContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
)

@Composable
private fun Fill(q: Question, r: Response.Texts?, onResponse: (Response?) -> Unit, revealed: Boolean) {
    val n = q.blankCount.coerceAtLeast(1)
    val values = r?.values ?: List(n) { "" }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        for (k in 0 until n) {
            val given = values.getOrElse(k) { "" }
            val ok = if (revealed) io.github.qamariya.format.Grader.blankCorrect(q, k, given) else null
            OutlinedTextField(
                value = given,
                onValueChange = { v -> val l = values.toMutableList(); while (l.size < n) l += ""; l[k] = v; onResponse(if (l.all { it.isBlank() }) null else Response.Texts(l)) },
                enabled = !revealed, singleLine = true, shape = RoundedCornerShape(14.dp), colors = fieldColors(ok),
                label = { Text(if (n > 1) "الفراغ (${num(k + 1)})" else "إجابتك") },
                textStyle = LocalReading.current.body.copy(textDirection = answerDirection(given)),
                modifier = Modifier.fillMaxWidth(),
            )
            if (revealed && ok == false) {
                // First-strong isolate: «-2» reads left to right, Arabic words right to left.
                Text("الإجابة: \u2068" + q.accept.getOrNull(k).orEmpty().firstOrNull().orEmpty() + "\u2069", style = MaterialTheme.typography.bodyMedium, color = Q.colors.success, modifier = Modifier.padding(start = 6.dp))
            }
        }
    }
}

@Composable
private fun Numeric(q: Question, r: Response.Number?, onResponse: (Response?) -> Unit, revealed: Boolean) {
    var tf by remember(q.id) { mutableStateOf(TextFieldValue(r?.text.orEmpty())) }
    if (r == null && tf.text.isNotEmpty() && !revealed) tf = TextFieldValue("")
    val ok = if (revealed) io.github.qamariya.format.Grader.grade(q, r).correct else null
    fun set(v: TextFieldValue) { tf = v; onResponse(if (v.text.isBlank()) null else Response.Number(v.text)) }
    Column {
        OutlinedTextField(
            value = tf, onValueChange = ::set, enabled = !revealed, singleLine = true, shape = RoundedCornerShape(14.dp), colors = fieldColors(ok),
            label = { Text("الناتج") },
            suffix = q.unit?.let { u -> { RichText(u, style = MaterialTheme.typography.bodyMedium, color = Q.colors.muted) } },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),
            textStyle = MaterialTheme.typography.titleMedium.copy(textDirection = TextDirection.Ltr),
            modifier = Modifier.fillMaxWidth(),
        )
        if (!revealed) Row(Modifier.padding(top = 6.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            for (ins in listOf("×10^", "−", ".")) {
                Surface(onClick = {
                    val t = tf.text.substring(0, tf.selection.start) + ins + tf.text.substring(tf.selection.end)
                    set(TextFieldValue(t, TextRange(tf.selection.start + ins.length)))
                }, shape = RoundedCornerShape(10.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
                    Text("\u2066$ins\u2069", style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp))
                }
            }
            Spacer(Modifier.weight(1f))
            Text("مثال: \u20662.5\u2069 أو \u20661.6×10^-19\u2069", style = MaterialTheme.typography.labelSmall, color = Q.colors.muted, modifier = Modifier.align(Alignment.CenterVertically))
        }
        if (revealed) {
            Spacer(Modifier.height(8.dp))
            val v = q.value
            if (v != null) Row(Modifier.fillMaxWidth().background(if (ok == true) Q.colors.successSoft else Q.colors.dangerSoft, RoundedCornerShape(12.dp)).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("الناتج الصحيح: ", style = MaterialTheme.typography.labelLarge)
                RichText("$" + io.github.qamariya.ui.content.digits(formatNumber(v)) + "$" + (q.unit?.let { " $it" } ?: ""), style = MaterialTheme.typography.titleMedium)
            }
            if (r != null && io.github.qamariya.format.ArabicText.parseNumber(r.text) == null) Text("لم نفهم الرقم المكتوب. اكتب رقماً مثل \u20662.5\u2069 أو \u20661.6×10^-19\u2069.", style = MaterialTheme.typography.bodySmall, color = Q.colors.danger)
        }
    }
}

/** Displays a number with ×10^n for very large or small magnitudes. */
fun formatNumber(v: Double): String {
    val a = kotlin.math.abs(v)
    if (a != 0.0 && (a >= 1e6 || a < 1e-3)) {
        val e = kotlin.math.floor(kotlin.math.log10(a)).toInt()
        val m = v / Math.pow(10.0, e.toDouble())
        return "${trim(m)} \\times 10^{$e}"
    }
    return trim(v)
}

private fun trim(v: Double): String {
    val s = "%.4f".format(java.util.Locale.ROOT, v).trimEnd('0').trimEnd('.')
    return if (s == "-0") "0" else s
}

@Composable
private fun Order(item: QuizItem, r: Response.Order?, onResponse: (Response?) -> Unit, revealed: Boolean) {
    val q = item.question
    val order = r?.order ?: item.orderStart
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("استخدم الأسهم لترتيب العناصر من الأول إلى الأخير", style = MaterialTheme.typography.labelMedium, color = Q.colors.muted)
        order.forEachIndexed { pos, idx ->
            val mark = if (!revealed) Mark.NONE else if (idx == pos) Mark.CORRECT else Mark.WRONG
            val (bg, border) = when (mark) { Mark.CORRECT -> Q.colors.successSoft to Q.colors.success; Mark.WRONG -> Q.colors.dangerSoft to Q.colors.danger; else -> MaterialTheme.colorScheme.surfaceContainerLowest to MaterialTheme.colorScheme.outlineVariant }
            Surface(shape = RoundedCornerShape(14.dp), color = bg, border = BorderStroke(1.dp, border)) {
                Row(Modifier.fillMaxWidth().padding(start = 12.dp, end = 4.dp, top = 4.dp, bottom = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(num(pos + 1), style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary, modifier = Modifier.width(24.dp))
                    RichText(q.items[idx], style = LocalReading.current.body, modifier = Modifier.weight(1f).padding(vertical = 8.dp))
                    if (!revealed) {
                        IconButton({ if (pos > 0) onResponse(Response.Order(order.toMutableList().also { java.util.Collections.swap(it, pos, pos - 1) })) }, enabled = pos > 0) { Icon(QIcons.ArrowUp, "إلى الأعلى") }
                        IconButton({ if (pos < order.size - 1) onResponse(Response.Order(order.toMutableList().also { java.util.Collections.swap(it, pos, pos + 1) })) }, enabled = pos < order.size - 1) { Icon(QIcons.ArrowDown, "إلى الأسفل") }
                    }
                }
            }
        }
        if (revealed && order != q.items.indices.toList()) {
            Text("الترتيب الصحيح:", style = MaterialTheme.typography.labelLarge, color = Q.colors.success)
            q.items.forEachIndexed { i, s -> RichText("${num(i + 1)}. $s", style = LocalReading.current.body) }
        }
    }
}

@Composable
private fun Match(item: QuizItem, r: Response.Match?, onResponse: (Response?) -> Unit, revealed: Boolean) {
    val q = item.question
    val map = r?.map.orEmpty()
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("اختر لكل عنصر ما يناسبه", style = MaterialTheme.typography.labelMedium, color = Q.colors.muted)
        q.pairs.forEachIndexed { left, pair ->
            val sel = map[left]
            val ok = if (revealed) sel == left else null
            var open by remember { mutableStateOf(false) }
            Column(Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceContainerLowest, RoundedCornerShape(14.dp)).padding(12.dp)) {
                RichText(pair.first, style = LocalReading.current.body.copy(fontWeight = FontWeight.SemiBold))
                Spacer(Modifier.height(6.dp))
                Box {
                    Surface(
                        onClick = { if (!revealed) open = true }, shape = RoundedCornerShape(12.dp),
                        color = when (ok) { true -> Q.colors.successSoft; false -> Q.colors.dangerSoft; null -> MaterialTheme.colorScheme.surfaceVariant },
                        border = BorderStroke(1.dp, when (ok) { true -> Q.colors.success; false -> Q.colors.danger; null -> Color.Transparent }),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(Modifier.padding(horizontal = 12.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                            if (sel != null) RichText(q.pairs[sel].second, style = LocalReading.current.body, modifier = Modifier.weight(1f))
                            else Text("اختر…", style = MaterialTheme.typography.bodyMedium, color = Q.colors.muted, modifier = Modifier.weight(1f))
                            if (!revealed) Icon(QIcons.ChevronDown, null, tint = Q.colors.muted)
                        }
                    }
                    DropdownMenu(open, { open = false }) {
                        item.matchRightOrder.forEach { right ->
                            DropdownMenuItem(text = { RichText(q.pairs[right].second, style = MaterialTheme.typography.bodyMedium) }, onClick = {
                                open = false
                                val m = map.toMutableMap()
                                m.entries.removeAll { it.value == right }
                                m[left] = right
                                onResponse(Response.Match(m))
                            })
                        }
                    }
                }
                if (revealed && ok == false) RichText("الصحيح: " + pair.second, style = MaterialTheme.typography.bodyMedium, color = Q.colors.success, modifier = Modifier.padding(top = 4.dp))
            }
        }
    }
}

@Composable
private fun Open(q: Question, r: Response.SelfAssessed?, onResponse: (Response?) -> Unit, revealed: Boolean) {
    var text by remember(q.id) { mutableStateOf(r?.text.orEmpty()) }
    var shown by remember(q.id) { mutableStateOf(r != null) }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedTextField(
            value = text, onValueChange = { text = it; if (r != null) onResponse(r.copy(text = it)) }, enabled = !revealed,
            minLines = 3, shape = RoundedCornerShape(14.dp), colors = fieldColors(null),
            label = { Text("اكتب إجابتك (اختياري)") }, textStyle = LocalReading.current.body.copy(textDirection = TextDirection.ContentOrRtl),
            modifier = Modifier.fillMaxWidth(),
        )
        if (!shown && !revealed) {
            Surface(onClick = { shown = true }, shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.primary.copy(alpha = 0.10f)) {
                Row(Modifier.padding(horizontal = 14.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(QIcons.Eye, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(8.dp))
                    Text("اعرض الإجابة النموذجية وقيّم نفسك", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                }
            }
        }
        AnimatedVisibility(shown || revealed) {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Column(Modifier.fillMaxWidth().background(Q.colors.successSoft, RoundedCornerShape(14.dp)).padding(14.dp)) {
                    Text("الإجابة النموذجية", style = MaterialTheme.typography.labelLarge, color = Q.colors.success)
                    Spacer(Modifier.height(4.dp))
                    q.modelAnswer?.let { RichText(it, style = LocalReading.current.body) }
                    if (q.keywords.isNotEmpty()) {
                        Spacer(Modifier.height(6.dp))
                        Text("نقاط ينبغي أن تذكرها: " + q.keywords.joinToString("، "), style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
                    }
                }
                if (!revealed) {
                    Text("هل كانت إجابتك صحيحة؟", style = MaterialTheme.typography.labelLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Box(Modifier.weight(1f)) { OptionCard(null, "نعم، أصبت", if (r?.correct == true) Mark.CORRECT else Mark.NONE, true) { onResponse(Response.SelfAssessed(text, true)) } }
                        Box(Modifier.weight(1f)) { OptionCard(null, "لا، لم أُصب", if (r?.correct == false) Mark.WRONG else Mark.NONE, true) { onResponse(Response.SelfAssessed(text, false)) } }
                    }
                }
            }
        }
    }
}

/** Feedback card shown after checking an answer. */
@Composable
fun Feedback(q: Question, g: GradeResult, actions: BlockActions?) {
    val good = g.correct
    val partial = !good && g.score > 0
    val color = if (good) Q.colors.success else if (partial) Q.colors.saffron else Q.colors.danger
    Column(Modifier.fillMaxWidth().background(color.copy(alpha = 0.10f), RoundedCornerShape(16.dp)).padding(14.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(28.dp).background(color, CircleShape), contentAlignment = Alignment.Center) {
                Icon(if (good) QIcons.Check else QIcons.Close, null, Modifier.size(16.dp), tint = Color.White)
            }
            Spacer(Modifier.width(10.dp))
            Text(
                when {
                    !g.autoGraded && good -> "قيّمت إجابتك بأنها صحيحة"
                    !g.autoGraded -> "قيّمت إجابتك بأنها غير صحيحة"
                    good -> "إجابة صحيحة"
                    partial -> "إجابة صحيحة جزئياً"
                    else -> "إجابة غير صحيحة"
                },
                style = MaterialTheme.typography.titleSmall, color = color,
            )
        }
        if (q.explanation != null || q.explanationBlocks.isNotEmpty()) {
            Spacer(Modifier.height(8.dp))
            Text("الشرح", style = MaterialTheme.typography.labelLarge, color = Q.colors.muted)
            q.explanation?.let { RichText(it, style = LocalReading.current.body) }
            if (actions != null) q.explanationBlocks.forEach { BlockView(it, actions, Modifier.padding(top = 6.dp)) }
        }
    }
}

@Composable
fun HintBox(hint: String) {
    Row(Modifier.fillMaxWidth().background(Q.colors.saffronSoft, RoundedCornerShape(14.dp)).padding(12.dp)) {
        Icon(QIcons.Hint, null, Modifier.size(18.dp), tint = Q.colors.saffron)
        Spacer(Modifier.width(8.dp))
        RichText(hint, style = LocalReading.current.body, modifier = Modifier.weight(1f))
    }
}

/**
 * Direction for a short typed answer: right to left while empty or when it contains Arabic letters,
 * otherwise left to right, so «-3.5» or «−٣٫٥» shows its minus sign in front as written.
 */
private fun answerDirection(s: String): TextDirection =
    if (s.isEmpty() || s.any { Character.getDirectionality(it).let { d -> d == Character.DIRECTIONALITY_RIGHT_TO_LEFT || d == Character.DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC } }) TextDirection.Rtl
    else TextDirection.Ltr
