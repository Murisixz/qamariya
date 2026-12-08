// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.format

/** A piece of rich text (SPEC §6.1). */
sealed interface Span {
    data class Text(val text: String, val bold: Boolean, val highlight: Boolean) : Span
    data class Math(val tex: String) : Span
    data object Break : Span
}

object RichText {
    /** Parses `**bold**`, `==highlight==`, `$math$` and line breaks. Never throws. */
    fun parse(input: String): List<Span> {
        val out = ArrayList<Span>()
        val sb = StringBuilder()
        var bold = false
        var hl = false
        fun flush() { if (sb.isNotEmpty()) { out += Span.Text(sb.toString(), bold, hl); sb.clear() } }
        var i = 0
        val s = input.replace("\r\n", "\n")
        while (i < s.length) {
            val c = s[i]
            when {
                c == '\\' && i + 1 < s.length && s[i + 1] == '$' -> { sb.append('$'); i += 2 }
                c == '\\' && i + 1 < s.length && s[i + 1] == 'n' && (i + 2 >= s.length || !s[i + 2].isLetter()) -> { flush(); out += Span.Break; i += 2 }
                c == '$' -> {
                    val end = findClosingDollar(s, i + 1)
                    if (end < 0) { sb.append(c); i++ } else {
                        flush(); out += Span.Math(s.substring(i + 1, end).trim()); i = end + 1
                    }
                }
                c == '*' && s.startsWith("**", i) -> { flush(); bold = !bold; i += 2 }
                c == '=' && s.startsWith("==", i) && !isMathyEquals(s, i) -> { flush(); hl = !hl; i += 2 }
                c == '\n' -> { flush(); out += Span.Break; i++ }
                else -> { sb.append(c); i++ }
            }
        }
        flush()
        return out
    }

    /** Plain text with markup removed (for search, accessibility and previews). */
    fun plain(input: String): String = parse(input).joinToString("") {
        when (it) { is Span.Text -> it.text; is Span.Math -> QMath.toPlain(it.tex); Span.Break -> " " }
    }

    private fun findClosingDollar(s: String, from: Int): Int {
        var j = from
        while (j < s.length) {
            if (s[j] == '\\' && j + 1 < s.length) { j += 2; continue }
            if (s[j] == '$') return j
            j++
        }
        return -1
    }

    // "a == b" written in prose with spaces around is not highlight markup only if unbalanced; keep simple:
    private fun isMathyEquals(s: String, i: Int): Boolean = s.startsWith("===", i)
}
