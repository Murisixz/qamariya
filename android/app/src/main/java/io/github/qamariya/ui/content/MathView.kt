// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.content

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import io.github.qamariya.format.AccentKind
import io.github.qamariya.format.ArabicText
import io.github.qamariya.format.AtomKind
import io.github.qamariya.format.MAccent
import io.github.qamariya.format.MAtom
import io.github.qamariya.format.MFrac
import io.github.qamariya.format.MNode
import io.github.qamariya.format.MRow
import io.github.qamariya.format.MScripts
import io.github.qamariya.format.MSpace
import io.github.qamariya.format.MSqrt
import io.github.qamariya.format.MTable
import io.github.qamariya.format.MUnderOver
import io.github.qamariya.format.QMath
import io.github.qamariya.ui.theme.DigitsPref
import io.github.qamariya.ui.theme.LocalDigits
import io.github.qamariya.ui.theme.Naskh
import kotlin.math.max

/** A laid-out piece of math. Coordinates are pixels; `asc`/`desc` are measured from the baseline. */
abstract class MBox {
    var w = 0f
    var asc = 0f
    var desc = 0f
    val h get() = asc + desc
    /** True when the box is taller than a line of text (fractions, roots). Text boxes report the
     *  font's full line metrics, which are generous for Arabic, so scripts and brackets key off this
     *  flag rather than raw ascent/descent. */
    open val tall: Boolean get() = false
    abstract fun draw(ds: DrawScope, x: Float, y: Float)
}

private class TextBox(val layout: TextLayoutResult, val fence: Boolean) : MBox() {
    var stretch = 1f
    private val asc0 = layout.firstBaseline
    private val desc0 = layout.size.height - layout.firstBaseline
    init { w = layout.size.width.toFloat(); asc = asc0; desc = desc0 }
    override fun draw(ds: DrawScope, x: Float, y: Float) {
        if (stretch > 1.01f) {
            // A stretched fence: keep the glyph's own baseline and scale it about its centre, which is moved to the
            // centre of the content it encloses (asc/desc were widened to that content's extent).
            val glyphCentre = y - (asc0 - desc0) / 2f
            val target = y - (asc - desc) / 2f
            ds.withTransform({
                translate(0f, target - glyphCentre)
                scale(1f, stretch, Offset(x + w / 2, glyphCentre))
            }) { drawText(layout, topLeft = Offset(x, y - asc0)) }
        } else ds.drawText(layout, topLeft = Offset(x, y - asc))
    }
}

private class SpaceBox(width: Float) : MBox() {
    init { w = width }
    override fun draw(ds: DrawScope, x: Float, y: Float) = Unit
}

private class RowBox(val kids: List<MBox>, val gaps: List<Float>, val rtl: Boolean) : MBox() {
    override val tall get() = kids.any { it.tall }
    init {
        w = kids.sumOf { it.w.toDouble() }.toFloat() + gaps.sum()
        asc = kids.maxOfOrNull { it.asc } ?: 0f
        desc = kids.maxOfOrNull { it.desc } ?: 0f
    }
    override fun draw(ds: DrawScope, x: Float, y: Float) {
        var c = if (rtl) x + w else x
        kids.forEachIndexed { i, k ->
            if (rtl) { c -= gaps[i] + k.w; k.draw(ds, c, y) } else { c += gaps[i]; k.draw(ds, c, y); c += k.w }
        }
    }
}

private class FracBox(val num: MBox, val den: MBox, val em: Float, val t: Float, val color: Color, val bar: Boolean = true) : MBox() {
    override val tall get() = true
    private val pad = em * 0.14f
    private val axis = em * 0.30f
    private val gap = em * 0.14f
    init {
        w = max(num.w, den.w) + 2 * pad
        asc = axis + t / 2 + gap + num.desc + num.asc
        desc = max(0f, den.asc + den.desc + gap + t / 2 - axis)
    }
    override fun draw(ds: DrawScope, x: Float, y: Float) {
        val ry = y - axis
        if (bar) ds.drawLine(color, Offset(x + pad * 0.4f, ry), Offset(x + w - pad * 0.4f, ry), t)
        num.draw(ds, x + (w - num.w) / 2, ry - t / 2 - gap - num.desc)
        den.draw(ds, x + (w - den.w) / 2, ry + t / 2 + gap + den.asc)
    }
}

private class SqrtBox(val body: MBox, val index: MBox?, val em: Float, val t: Float, val color: Color) : MBox() {
    override val tall get() = body.tall
    private val radW = em * 0.62f + (index?.let { max(0f, it.w - em * 0.3f) } ?: 0f)
    private val gap = em * 0.12f
    init { w = radW + body.w + em * 0.1f; asc = body.asc + gap + t; desc = body.desc + em * 0.06f }
    override fun draw(ds: DrawScope, x: Float, y: Float) {
        val top = y - asc + t / 2
        val bottom = y + desc
        val r0 = x + radW - em * 0.62f
        val p = Path().apply {
            moveTo(r0, y - em * 0.28f)
            lineTo(r0 + em * 0.14f, y - em * 0.36f)
            lineTo(r0 + em * 0.32f, bottom)
            lineTo(r0 + em * 0.62f, top)
            lineTo(x + w, top)
        }
        ds.drawPath(p, color, style = Stroke(t, cap = StrokeCap.Round))
        index?.draw(ds, x, y - em * 0.42f)
        body.draw(ds, x + radW, y)
    }
}

private class ScriptBox(val base: MBox, val sup: MBox?, val sub: MBox?, val rtl: Boolean, em: Float) : MBox() {
    private val gap = em * 0.04f
    override val tall get() = base.tall
    // Plain bases get fixed, typographic shifts; only tall bases push scripts out further.
    private val supShift = if (sup == null) 0f else if (base.tall) max(em * 0.40f, base.asc - sup.asc * 0.55f) else em * 0.42f
    private val subShift = if (sub == null) 0f else if (base.tall) max(em * 0.24f, base.desc * 0.8f) else em * 0.26f
    private val sw = max(sup?.w ?: 0f, sub?.w ?: 0f)
    init {
        w = base.w + gap + sw
        asc = max(base.asc, if (sup != null) supShift + sup.asc else 0f)
        desc = max(base.desc, if (sub != null) subShift + sub.desc else 0f)
    }
    override fun draw(ds: DrawScope, x: Float, y: Float) {
        if (rtl) {
            base.draw(ds, x + w - base.w, y)
            sup?.draw(ds, x + sw - sup.w, y - supShift)
            sub?.draw(ds, x + sw - sub.w, y + subShift)
        } else {
            base.draw(ds, x, y)
            sup?.draw(ds, x + base.w + gap, y - supShift)
            sub?.draw(ds, x + base.w + gap, y + subShift)
        }
    }
}

/** The factorial angle of Arabic textbooks: the body underlined, with an upright stroke on the start side. */
private class FactBox(val body: MBox, val rtl: Boolean, val em: Float, val t: Float, val color: Color) : MBox() {
    private val pad = em * 0.12f
    private val gap = em * 0.08f
    private val under = if (body.tall) body.desc + gap else em * 0.2f
    init { w = body.w + 2 * pad; asc = body.asc; desc = max(body.desc, under + t) }
    override fun draw(ds: DrawScope, x: Float, y: Float) {
        body.draw(ds, x + pad, y)
        val ly = y + under
        ds.drawLine(color, Offset(x, ly), Offset(x + w, ly), t, StrokeCap.Round)
        val sx = if (rtl) x + w else x
        ds.drawLine(color, Offset(sx, ly), Offset(sx, ly - em * 0.62f), t, StrokeCap.Round)
    }
}

private class AccentBox(val body: MBox, val kind: AccentKind, val rtl: Boolean, val em: Float, val t: Float, val color: Color) : MBox() {
    private val hh = em * 0.32f
    init { w = max(body.w, em * 0.5f); asc = body.asc + hh; desc = body.desc }
    override fun draw(ds: DrawScope, x: Float, y: Float) {
        body.draw(ds, x + (w - body.w) / 2, y)
        val ay = y - body.asc - hh * 0.35f
        val x0 = x + em * 0.04f
        val x1 = x + w - em * 0.04f
        when (kind) {
            AccentKind.VEC -> {
                ds.drawLine(color, Offset(x0, ay), Offset(x1, ay), t, StrokeCap.Round)
                val tip = if (rtl) x0 else x1
                val dir = if (rtl) 1f else -1f
                ds.drawLine(color, Offset(tip, ay), Offset(tip + dir * em * 0.16f, ay - em * 0.1f), t, StrokeCap.Round)
                ds.drawLine(color, Offset(tip, ay), Offset(tip + dir * em * 0.16f, ay + em * 0.1f), t, StrokeCap.Round)
            }
            AccentKind.BAR -> ds.drawLine(color, Offset(x0, ay), Offset(x1, ay), t)
            AccentKind.LINE -> {
                ds.drawLine(color, Offset(x0, ay), Offset(x1, ay), t, StrokeCap.Round)
                for ((tip, dir) in listOf(x0 to 1f, x1 to -1f)) {
                    ds.drawLine(color, Offset(tip, ay), Offset(tip + dir * em * 0.14f, ay - em * 0.09f), t, StrokeCap.Round)
                    ds.drawLine(color, Offset(tip, ay), Offset(tip + dir * em * 0.14f, ay + em * 0.09f), t, StrokeCap.Round)
                }
            }
            AccentKind.HAT -> {
                val m = (x0 + x1) / 2
                ds.drawLine(color, Offset(m - em * 0.18f, ay + em * 0.06f), Offset(m, ay - em * 0.08f), t, StrokeCap.Round)
                ds.drawLine(color, Offset(m, ay - em * 0.08f), Offset(m + em * 0.18f, ay + em * 0.06f), t, StrokeCap.Round)
            }
            AccentKind.DOT -> ds.drawCircle(color, t * 1.3f, Offset((x0 + x1) / 2, ay))
            AccentKind.ARC -> {
                // a circular arc over the letters, as printed for arcs of a circle (⌒أب)
                val path = androidx.compose.ui.graphics.Path().apply {
                    moveTo(x0, ay + em * 0.08f)
                    quadraticTo((x0 + x1) / 2, ay - em * 0.17f, x1, ay + em * 0.08f)
                }
                ds.drawPath(path, color, style = androidx.compose.ui.graphics.drawscope.Stroke(width = t, cap = StrokeCap.Round))
            }
            AccentKind.FACT -> Unit // drawn by FactBox
        }
    }
}

/** A horizontal arrow drawn as lines, so it can stretch under and over reaction conditions. */
private class ArrowBox(val glyph: String, width: Float, val em: Float, val t: Float, val color: Color) : MBox() {
    private val axis = em * 0.30f
    init { w = width; asc = axis + em * 0.22f; desc = 0f }
    override fun draw(ds: DrawScope, x: Float, y: Float) {
        val ay = y - axis
        val x0 = x + em * 0.06f
        val x1 = x + w - em * 0.06f
        val hl = em * 0.2f
        val hh = em * 0.12f
        fun head(tip: Float, dir: Float, yy: Float, upper: Boolean = true, lower: Boolean = true) {
            if (upper) ds.drawLine(color, Offset(tip, yy), Offset(tip - dir * hl, yy - hh), t, StrokeCap.Round)
            if (lower) ds.drawLine(color, Offset(tip, yy), Offset(tip - dir * hl, yy + hh), t, StrokeCap.Round)
        }
        when (glyph) {
            "⇌", "⇋" -> {
                val g = em * 0.09f
                val topRight = glyph == "⇌"
                ds.drawLine(color, Offset(x0, ay - g), Offset(x1, ay - g), t, StrokeCap.Round)
                ds.drawLine(color, Offset(x0, ay + g), Offset(x1, ay + g), t, StrokeCap.Round)
                if (topRight) { head(x1, 1f, ay - g, lower = false); head(x0, -1f, ay + g, upper = false) }
                else { head(x0, -1f, ay - g, lower = false); head(x1, 1f, ay + g, upper = false) }
            }
            "⇒", "⇐", "⟹", "⟸" -> {
                val g = em * 0.07f
                val right = glyph == "⇒" || glyph == "⟹"
                val tip = if (right) x1 else x0
                val dir = if (right) 1f else -1f
                ds.drawLine(color, Offset(x0, ay - g), Offset(x1, ay - g), t, StrokeCap.Round)
                ds.drawLine(color, Offset(x0, ay + g), Offset(x1, ay + g), t, StrokeCap.Round)
                head(tip + dir * em * 0.04f, dir, ay)
            }
            else -> {
                val right = glyph != "←" && glyph != "⟵"
                ds.drawLine(color, Offset(x0, ay), Offset(x1, ay), t, StrokeCap.Round)
                head(if (right) x1 else x0, if (right) 1f else -1f, ay)
            }
        }
    }
}

/** A base with material stacked over and/or under it (limits under «نها», conditions over arrows). */
private class UnderOverBox(val base: MBox, val over: MBox?, val under: MBox?, val em: Float) : MBox() {
    override val tall get() = true
    private val gap = em * 0.1f
    init {
        w = maxOf(base.w, over?.w ?: 0f, under?.w ?: 0f)
        asc = base.asc + (over?.let { gap + it.h } ?: 0f)
        desc = base.desc + (under?.let { gap + it.h } ?: 0f)
    }
    override fun draw(ds: DrawScope, x: Float, y: Float) {
        base.draw(ds, x + (w - base.w) / 2, y)
        over?.draw(ds, x + (w - over.w) / 2, y - base.asc - gap - over.desc)
        under?.draw(ds, x + (w - under.w) / 2, y + base.desc + gap + under.asc)
    }
}

/** Rows and columns: piecewise functions (`cases`), matrices and aligned steps. Centred on the math axis. */
private class TableBox(val cells: List<List<MBox>>, val startAligned: Boolean, val rtl: Boolean, val em: Float) : MBox() {
    override val tall get() = cells.size > 1 || cells.any { r -> r.any { it.tall } }
    private val cols = cells.maxOf { it.size }
    private val colW = FloatArray(cols) { c -> cells.maxOf { r -> r.getOrNull(c)?.w ?: 0f } }
    private val rowAsc = cells.map { r -> r.maxOfOrNull { it.asc } ?: em * 0.7f }
    private val rowDesc = cells.map { r -> r.maxOfOrNull { it.desc } ?: em * 0.3f }
    private val rowGap = em * 0.22f
    private val colGap = if (startAligned) em * 1.1f else em * 0.8f
    private val pad = em * 0.12f
    init {
        w = colW.sum() + colGap * (cols - 1) + 2 * pad
        val hh = rowAsc.sum() + rowDesc.sum() + rowGap * (cells.size - 1)
        val axis = em * 0.30f
        asc = hh / 2 + axis
        desc = hh / 2 - axis
    }
    override fun draw(ds: DrawScope, x: Float, y: Float) {
        var top = y - asc
        cells.forEachIndexed { r, row ->
            val base = top + rowAsc[r]
            var c0 = pad
            for (c in 0 until cols) {
                val cell = row.getOrNull(c)
                if (cell != null) {
                    val off = if (startAligned) 0f else (colW[c] - cell.w) / 2
                    val cx = if (rtl) x + w - c0 - off - cell.w else x + c0 + off
                    cell.draw(ds, cx, base)
                }
                c0 += colW[c] + colGap
            }
            top = base + rowDesc[r] + rowGap
        }
    }
}

/** Builds boxes from a QMath tree. */
class MathRenderer(
    private val measurer: TextMeasurer,
    private val density: Density,
    private val color: Color,
    private val arabicFamily: FontFamily,
    private val digits: DigitsPref,
) {
    /** Element symbols in chemical formulas are upright; set per layout. */
    private var upright = false

    fun layout(tex: String, basePx: Float, dir: String = "auto"): MBox {
        val rtl = when (dir) { "rtl" -> true; "ltr" -> false; else -> QMath.isRtl(tex) }
        upright = !rtl && QMath.isChemical(tex)
        return row(QMath.parse(tex), basePx, rtl, 0)
    }

    private fun sp(px: Float): TextUnit = with(density) { px.toSp() }

    private fun convert(s: String): String = if (!digits.convertContent) s else if (digits.eastern) ArabicText.easternDigits(s) else ArabicText.westernDigits(s)

    private fun text(s: String, kind: AtomKind, px: Float, rtl: Boolean): TextBox {
        val shown = when {
            rtl && kind == AtomKind.OPEN -> mirror(s)
            rtl && kind == AtomKind.CLOSE -> mirror(s)
            rtl && kind == AtomKind.OPERATOR -> QMath.RTL_MIRROR[s] ?: s
            else -> s
        }
        val arabic = shown.any { QMath.isArabicLetter(it) || QMath.isArabicDigit(it) }
        val family = when {
            arabic || kind == AtomKind.ARABIC || kind == AtomKind.TEXT -> arabicFamily
            else -> FontFamily.Serif
        }
        val italic = !upright && kind == AtomKind.LATIN && shown.length == 1 || (kind == AtomKind.SYMBOL && shown.length == 1 && shown[0] in 'α'..'ω')
        val style = TextStyle(color = color, fontSize = sp(px), fontFamily = family, fontStyle = if (italic) FontStyle.Italic else FontStyle.Normal,
            textDirection = if (arabic) TextDirection.Rtl else TextDirection.Ltr)
        val layout = measurer.measure(AnnotatedString(convert(shown)), style, softWrap = false, maxLines = 1,
            layoutDirection = if (arabic) LayoutDirection.Rtl else LayoutDirection.Ltr)
        return TextBox(layout, kind == AtomKind.OPEN || kind == AtomKind.CLOSE)
    }

    private fun mirror(s: String) = when (s) { "(" -> ")"; ")" -> "("; "[" -> "]"; "]" -> "["; "{" -> "}"; "}" -> "{"; else -> s }

    private fun node(n: MNode, px: Float, rtl: Boolean, depth: Int): MBox = when (n) {
        is MRow -> row(n, px, rtl, depth)
        is MAtom -> text(n.text, n.kind, px, rtl)
        is MSpace -> SpaceBox(n.em * px)
        is MFrac -> {
            val s = if (depth == 0) px * 0.94f else px * 0.82f
            FracBox(row(n.num, s, rtl, depth + 1), row(n.den, s, rtl, depth + 1), px, max(1f, px * 0.055f), color, n.bar)
        }
        is MSqrt -> SqrtBox(row(n.body, px, rtl, depth), n.index?.let { row(it, max(px * 0.55f, 9f), rtl, depth + 1) }, px, max(1f, px * 0.055f), color)
        is MScripts -> {
            val s = max(px * 0.68f, with(density) { 9.sp.toPx() })
            ScriptBox(node(n.base, px, rtl, depth), n.sup?.let { row(it, s, rtl, depth + 1) }, n.sub?.let { row(it, s, rtl, depth + 1) }, rtl, px)
        }
        is MAccent -> if (n.kind == AccentKind.FACT) FactBox(row(n.body, px, rtl, depth), rtl, px, max(1f, px * 0.05f), color)
            else AccentBox(row(n.body, px, rtl, depth), n.kind, rtl, px, max(1f, px * 0.05f), color)
        is MUnderOver -> {
            val s = max(px * 0.68f, with(density) { 9.sp.toPx() })
            val over = n.over?.let { row(it, s, rtl, depth + 1) }
            val under = n.under?.let { row(it, s, rtl, depth + 1) }
            val b = n.base
            val base = if (b is MAtom && b.kind == AtomKind.OPERATOR && b.text in ARROWS) {
                val glyph = if (rtl) QMath.RTL_MIRROR[b.text] ?: b.text else b.text
                ArrowBox(glyph, maxOf(px * 1.3f, (over?.w ?: 0f) + px * 0.5f, (under?.w ?: 0f) + px * 0.5f), px, max(1f, px * 0.05f), color)
            } else node(b, px, rtl, depth)
            UnderOverBox(base, over, under, px)
        }
        is MTable -> TableBox(n.rows.map { r -> r.map { row(it, px, rtl, depth) } }, n.startAligned, rtl, px)
    }

    /** The operator a node acts as for spacing: a bare operator, or an arrow carrying conditions. */
    private fun op(n: MNode?): MAtom? = when {
        n is MAtom && n.kind == AtomKind.OPERATOR -> n
        n is MUnderOver && n.base is MAtom && (n.base as MAtom).kind == AtomKind.OPERATOR -> n.base as MAtom
        else -> null
    }
    private fun opensOperand(n: MNode?) = n == null || op(n) != null || (n is MAtom && (n.kind == AtomKind.OPEN || n.kind == AtomKind.PUNCT))

    private fun row(r: MRow, px: Float, rtl: Boolean, depth: Int): MBox {
        val items = r.items
        val kids = ArrayList<MBox>(items.size)
        val gaps = ArrayList<Float>(items.size)
        val scale = if (depth == 0) 1f else 0.7f
        var prev: MNode? = null
        for ((i, it) in items.withIndex()) {
            val b = node(it, px, rtl, depth)
            var gap = 0f
            val o = op(it)
            val po = op(prev)
            if (o != null) {
                val unary = opensOperand(prev) && o.text !in RELATIONS
                gap = if (unary) 0f else px * (if (o.text in RELATIONS) 0.28f else 0.22f) * scale
            } else if (po != null) {
                val unary = i == 1 || opensOperand(items.getOrNull(i - 2)) && po.text !in RELATIONS
                gap = if (unary && po.text !in RELATIONS) px * 0.04f else px * (if (po.text in RELATIONS) 0.28f else 0.22f) * scale
            } else if (prev is MAtom && prev.kind == AtomKind.PUNCT) gap = px * 0.2f
            else if (prev != null && it is MAtom && it.kind == AtomKind.FUNCTION) gap = px * 0.12f
            else if (prev is MAtom && prev.kind == AtomKind.FUNCTION) gap = px * 0.12f
            if (kids.isEmpty()) gap = 0f
            kids += b; gaps += gap; prev = it
        }
        // Stretch a bracket only around the genuinely tall content it encloses (fractions, roots, tables): pair each
        // opening bracket with its closing one; an unmatched one (the brace of a piecewise function) spans to the row's end.
        fun stretch(fence: Int, from: Int, until: Int) {
            val k = kids[fence] as? TextBox ?: return
            val inner = (from until until).map { kids[it] }.filter { it !== k }
            if (inner.none { it.tall }) return
            val ia = inner.maxOf { it.asc }
            val id = inner.maxOf { it.desc }
            if (ia + id > k.h * 1.15f) {
                k.stretch = (ia + id) / k.h * 1.05f
                k.asc = max(k.asc, ia); k.desc = max(k.desc, id)
            }
        }
        val open = ArrayDeque<Int>()
        for ((i, it) in items.withIndex()) {
            if (it !is MAtom) continue
            if (it.kind == AtomKind.OPEN) open.addLast(i)
            else if (it.kind == AtomKind.CLOSE) {
                val a = open.removeLastOrNull()
                if (a != null) { stretch(a, a + 1, i); stretch(i, a + 1, i) } else stretch(i, 0, i)
            }
        }
        for (a in open) stretch(a, a + 1, items.size)
        return RowBox(kids, gaps, rtl)
    }

    companion object {
        val ARROWS = setOf("→", "←", "⇒", "⇐", "⟶", "⟵", "⟹", "⟸", "⇌", "⇋", "↔", "⇔", "↦")
        val RELATIONS = ARROWS + setOf("=", "≈", "≠", "<", ">", "≤", "≥", "∝", "≡", "≅", "≃", "∼", "≪", "≫", "≮", "≯",
            "∈", "∉", "∋", "⊂", "⊃", "⊆", "⊇", "⊄", "⊈", "∥", "⊥", "∣", "∤", "≐", "≍")
    }
}

@Composable
fun rememberMathRenderer(color: Color): MathRenderer {
    val measurer = rememberTextMeasurer(cacheSize = 64)
    val density = LocalDensity.current
    val digits = LocalDigits.current
    return remember(measurer, density, color, digits) { MathRenderer(measurer, density, color, Naskh, digits) }
}

/** A display formula, drawn natively. */
@Composable
fun MathFormula(tex: String, modifier: Modifier = Modifier, fontSize: TextUnit = 19.sp, color: Color = LocalContentColor.current, dir: String = "auto") {
    val r = rememberMathRenderer(color)
    val density = LocalDensity.current
    val box = remember(tex, fontSize, r, dir) { r.layout(tex, with(density) { fontSize.toPx() }, dir) }
    with(density) {
        val spoken = remember(tex) { io.github.qamariya.format.MathSpeech.spoken(tex) }
        Canvas(modifier.size((box.w + 2f).toDp(), (box.h + 2f).toDp()).semantics { contentDescription = spoken }) { box.draw(this, 1f, box.asc + 1f) }
    }
}
