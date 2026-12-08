// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.format

import kotlin.math.abs
import kotlin.math.max

/** A student's response to one question. */
sealed interface Response {
    data class Choice(val index: Int) : Response
    data class Choices(val indexes: Set<Int>) : Response
    data class Bool(val value: Boolean) : Response
    data class Texts(val values: List<String>) : Response
    data class Number(val text: String) : Response
    /** Order question: the item indexes (into Question.items) in the order the student arranged them. */
    data class Order(val order: List<Int>) : Response
    /** Match question: left index → right index (indexes into Question.pairs). */
    data class Match(val map: Map<Int, Int>) : Response
    /** Open question: the student's own text and their self-assessment. */
    data class SelfAssessed(val text: String, val correct: Boolean) : Response
}

data class GradeResult(val correct: Boolean, val score: Double, val autoGraded: Boolean, val feedback: String? = null)

object ArabicText {
    private val DIACRITICS = Regex("[ً-ٰٟۖ-ۭـ]")
    // Punctuation and decorative symbols are ignored; mathematical symbols (= < > ∪ ∩ ∈ ⊂ − × ÷ √ …),
    // the prime (ن′, the complement of ن), %, ° and / are kept, so «س ∪ ص» ≠ «س ∩ ص» and «−١/٦» ≠ «١/٦».
    private val PUNCT = Regex("[\\p{P}\\p{Sk}\\p{So}\\p{Sc}&&[^%°/'\\-]]")
    private val KEPT = Regex("[\\p{Sm}%°/'\\-]")

    /** Normalisation used to compare short written answers (SPEC §7.3). */
    fun normalize(s: String): String {
        var t = s.lowercase()
        t = DIACRITICS.replace(t, "")
        t = t.replace('أ', 'ا').replace('إ', 'ا').replace('آ', 'ا').replace('ٱ', 'ا')
            .replace('ى', 'ي').replace('ة', 'ه').replace('ؤ', 'و').replace('ئ', 'ي')
        t = westernDigits(t)
        // one spelling for the minus sign, the prime and the percent sign
        t = t.replace('−', '-').replace('–', '-').replace('‐', '-').replace('‑', '-')
            .replace('′', '\'').replace('’', '\'').replace('‘', '\'').replace('ʹ', '\'').replace('٪', '%')
        t = PUNCT.replace(t, " ")
        // spacing around kept symbols does not matter: «س=٣» = «س = ٣»
        t = KEPT.replace(t) { " ${it.value} " }
        // ignore the definite article on every word: «طاقة حركية» = «الطاقة الحركية»
        return t.split(Regex("\\s+")).filter { it.isNotEmpty() }
            .joinToString(" ") { w -> if (w.length > 3 && w.startsWith("ال")) w.substring(2) else w }
    }

    fun westernDigits(s: String): String = buildString(s.length) {
        for (c in s) append(
            when (c) {
                in '٠'..'٩' -> '0' + (c - '٠')
                in '۰'..'۹' -> '0' + (c - '۰')
                else -> c
            },
        )
    }

    fun easternDigits(s: String): String = buildString(s.length) {
        for ((i, c) in s.withIndex()) append(
            when {
                c in '0'..'9' -> '٠' + (c - '0')
                // a decimal point between two digits becomes the Arabic decimal separator
                c == '.' && i > 0 && i < s.length - 1 && s[i - 1].isDigit() && s[i + 1].isDigit() -> '٫'
                else -> c
            }
        )
    }

    /** Parses numbers written as 12.5, ١٢٫٥, 1,5 (decimal comma), 3×10^8, ٣ × ١٠^٨, 1.6e-19, −4. */
    fun parseNumber(input: String): Double? {
        var s = westernDigits(input.trim())
        s = s.replace('٫', '.').replace('−', '-').replace('–', '-').replace("‏", "").replace("‎", "")
        s = s.replace(" ", "").replace(" ", "")
        s = s.replace(Regex("[×xX*·]10\\^?\\(?([+-]?\\d+)\\)?"), "e$1")
        s = s.replace(Regex("^10\\^\\(?([+-]?\\d+)\\)?$"), "1e$1")
        if (Regex("^-?\\d+,\\d+$").matches(s)) s = s.replace(',', '.')
        s = s.replace("٬", "").replace(",", "")
        return s.toDoubleOrNull()
    }
}

object Grader {
    fun grade(q: Question, r: Response?): GradeResult {
        if (r == null) return GradeResult(false, 0.0, q.type.autoGraded)
        return when (q.type) {
            QuestionType.MCQ -> ok((r as? Response.Choice)?.index == q.answerIndex)
            QuestionType.MULTI -> ok((r as? Response.Choices)?.indexes == q.answerIndexes)
            QuestionType.TRUE_FALSE -> ok((r as? Response.Bool)?.value == q.answerBool)
            QuestionType.FILL -> {
                val vals = (r as? Response.Texts)?.values.orEmpty()
                val n = q.blankCount
                val good = (0 until n).count { k -> blankCorrect(q, k, vals.getOrNull(k).orEmpty()) }
                GradeResult(good == n, if (n == 0) 0.0 else good.toDouble() / n, true)
            }
            QuestionType.NUMERIC -> {
                val x = (r as? Response.Number)?.let { ArabicText.parseNumber(it.text) }
                val v = q.value ?: return GradeResult(false, 0.0, true)
                if (x == null) return GradeResult(false, 0.0, true, "invalid")
                val tol = max(abs(v) * q.tolerance, q.absTolerance ?: if (v == 0.0) 1e-9 else 0.0)
                ok(abs(x - v) <= tol + 1e-12)
            }
            QuestionType.ORDER -> ok((r as? Response.Order)?.order == q.items.indices.toList())
            QuestionType.MATCH -> {
                val m = (r as? Response.Match)?.map.orEmpty()
                val good = q.pairs.indices.count { m[it] == it }
                GradeResult(good == q.pairs.size, good.toDouble() / q.pairs.size, true)
            }
            QuestionType.OPEN -> {
                val sa = r as? Response.SelfAssessed
                GradeResult(sa?.correct == true, if (sa?.correct == true) 1.0 else 0.0, false)
            }
        }
    }

    /** Whether [raw] is an accepted answer for blank [k] of a `fill` question: a normalised text match, or,
     *  when both are plain numbers, the same value (0.2 = 0.20 = ٠٫٢). */
    fun blankCorrect(q: Question, k: Int, raw: String): Boolean {
        val given = ArabicText.normalize(raw)
        if (given.isEmpty()) return false
        val number = ArabicText.parseNumber(raw)
        return q.accept.getOrNull(k).orEmpty().any { alt ->
            ArabicText.normalize(alt) == given ||
                (number != null && ArabicText.parseNumber(alt)?.let { a -> abs(a - number) <= 1e-9 * max(1.0, abs(a)) } == true)
        }
    }

    private fun ok(b: Boolean) = GradeResult(b, if (b) 1.0 else 0.0, true)
}
