// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.content

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.text.InlineTextContent
import androidx.compose.foundation.text.appendInlineContent
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.text.PlaceholderVerticalAlign
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.isSpecified
import androidx.compose.ui.unit.sp
import io.github.qamariya.format.ArabicText
import io.github.qamariya.format.RichText
import io.github.qamariya.format.Span
import io.github.qamariya.ui.theme.LocalDigits
import io.github.qamariya.ui.theme.Q
import kotlin.math.max

/**
 * Book text with **bold**, ==highlight== and inline $math$ (SPEC §6.1).
 * Inline formulas are drawn by [MathRenderer] and placed in the line as inline content,
 * centred on the math axis so that fractions sit naturally inside Arabic text.
 */
@Composable
fun RichText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = LocalTextStyle.current,
    color: Color = Color.Unspecified,
    textAlign: TextAlign? = null,
    maxLines: Int = Int.MAX_VALUE,
) {
    val c = if (color != Color.Unspecified) color else style.color.takeIf { it != Color.Unspecified } ?: LocalContentColor.current
    val digits = LocalDigits.current
    val highlight = Q.colors.highlight
    val density = LocalDensity.current
    val fontSize: TextUnit = if (style.fontSize.isSpecified) style.fontSize else 16.sp
    val renderer = rememberMathRenderer(c)
    val (annotated, inline, tallest) = remember(text, c, digits, highlight, fontSize, renderer, density) {
        val spans = RichText.parse(text)
        val inline = HashMap<String, InlineTextContent>()
        var tallest = 0f
        val px = with(density) { fontSize.toPx() } * 1.02f
        val s = buildAnnotatedString {
            var k = 0
            for (sp in spans) when (sp) {
                is Span.Text -> {
                    val t = if (!digits.convertContent) sp.text else if (digits.eastern) ArabicText.easternDigits(sp.text) else ArabicText.westernDigits(sp.text)
                    val st = SpanStyle(
                        fontWeight = if (sp.bold) FontWeight.Bold else null,
                        background = if (sp.highlight) highlight else Color.Unspecified,
                    )
                    withStyle(st) { append(t) }
                }
                Span.Break -> append('\n')
                is Span.Math -> {
                    val box = renderer.layout(sp.tex, px)
                    // Centre the placeholder on the math axis (≈ 0.3em above the baseline).
                    val axis = px * 0.30f
                    val half = max(box.asc - axis, box.desc + axis) + 2f
                    val w = box.w + px * 0.18f
                    tallest = max(tallest, 2 * half)
                    val id = "m${k++}"
                    inline[id] = InlineTextContent(
                        Placeholder(with(density) { w.toSp() }, with(density) { (2 * half).toSp() }, PlaceholderVerticalAlign.TextCenter),
                    ) {
                        Canvas(Modifier.fillMaxSize()) { box.draw(this, px * 0.09f, half + axis) }
                    }
                    appendInlineContent(id, io.github.qamariya.format.MathSpeech.spoken(sp.tex))
                }
            }
        }
        Triple(s, inline, tallest)
    }
    // A fixed line height is enforced on every line, so tall inline math (fractions) would spill
    // into neighbouring lines. Give such paragraphs enough room for their tallest formula.
    val lineHeight = with(density) {
        val lh = style.lineHeight
        val current = when {
            lh.isSp -> lh.toPx()
            lh.isEm -> lh.value * fontSize.toPx()
            else -> fontSize.toPx() * 1.4f
        }
        if (tallest > current) (tallest * 1.08f).toSp() else lh
    }
    Text(
        annotated, modifier, color = c, style = style.copy(textDirection = TextDirection.ContentOrRtl, lineHeight = lineHeight),
        textAlign = textAlign, inlineContent = inline, maxLines = maxLines,
    )
}

/** Plain string helper: shows digits as the user prefers (interface text, counts, scores). */
@Composable
fun num(n: Number): String {
    val s = if (n is Double || n is Float) {
        val d = n.toDouble()
        if (d == Math.floor(d)) d.toLong().toString() else "%.1f".format(java.util.Locale.ROOT, d)
    } else n.toString()
    return if (LocalDigits.current.eastern) ArabicText.easternDigits(s).replace('.', '٫') else s
}

@Composable
fun digits(s: String): String = if (LocalDigits.current.eastern) ArabicText.easternDigits(s) else s

/** Arabic noun forms used with numbers. */
enum class Ar(val one: String, val two: String, val few: String, val many: String, val feminine: Boolean = false) {
    LESSON("درس", "درسان", "دروس", "درساً"),
    QUESTION("سؤال", "سؤالان", "أسئلة", "سؤالاً"),
    BOOK("كتاب", "كتابان", "كتب", "كتاباً"),
    UNIT("وحدة", "وحدتان", "وحدات", "وحدة", feminine = true),
    PAGE("صفحة", "صفحتان", "صفحات", "صفحة", feminine = true),
    SCENE("مشهد", "مشهدان", "مشاهد", "مشهداً"),
    TERM("مصطلح", "مصطلحان", "مصطلحات", "مصطلحاً"),
    MINUTE("دقيقة", "دقيقتان", "دقائق", "دقيقة", feminine = true),
    ATTEMPT("محاولة", "محاولتان", "محاولات", "محاولة", feminine = true),
    NOTE("ملاحظة", "ملاحظتان", "ملاحظات", "ملاحظة", feminine = true);

    /** Dual after a preposition (مجرور): درسين، وحدتين. */
    val twoGenitive: String get() = two.removeSuffix("ان") + "ين"
}

/** "٣ دروس", "١٢ درساً", "درسان", "درس واحد" — numbers agree with the noun as in Arabic. */
@Composable
fun count(n: Int, w: Ar): String {
    val r = n % 100
    return when {
        n == 1 -> w.one
        n == 2 -> w.two
        n == 0 -> "${num(0)} ${w.many}"
        r in 3..10 -> "${num(n)} ${w.few}"
        r in 11..99 -> "${num(n)} ${w.many}"
        else -> "${num(n)} ${w.one}"
    }
}

/** A count after a preposition ("من درس واحد", "من درسين", "من ١٢ درساً"). */
@Composable
fun countOf(n: Int, w: Ar): String = when (n) {
    1 -> "${w.one} ${if (w.feminine) "واحدة" else "واحد"}"
    2 -> w.twoGenitive
    else -> count(n, w)
}

@Composable
/** "N 3D scenes" with the adjective agreeing with the counted noun (مشهد ثلاثي / مشهدان ثلاثيان / مشاهد ثلاثية). */
fun scenes3d(n: Int): String {
    val r = n % 100
    val adj = when {
        n == 2 -> "ثلاثيا الأبعاد"
        r in 3..10 -> "ثلاثية الأبعاد"
        else -> "ثلاثي الأبعاد"
    }
    return count(n, Ar.SCENE) + " " + adj
}
