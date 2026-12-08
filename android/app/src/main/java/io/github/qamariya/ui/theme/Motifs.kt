// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.theme

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/** A Sana'a arch: straight sides topped by a semicircle. Used for covers, headers and frames. */
class ArchShape(private val bottomRadius: Dp = 0.dp) : Shape {
    override fun createOutline(size: Size, layoutDirection: LayoutDirection, density: Density): Outline {
        val w = size.width
        val r = w / 2f
        val top = min(r, size.height)
        val br = with(density) { bottomRadius.toPx() }
        val p = Path().apply {
            moveTo(0f, size.height - br)
            lineTo(0f, top)
            arcTo(Rect(0f, 0f, w, 2 * top), 180f, 180f, false)
            lineTo(w, size.height - br)
            if (br > 0) arcTo(Rect(w - 2 * br, size.height - 2 * br, w, size.height), 0f, 90f, false) else lineTo(w, size.height)
            lineTo(br, size.height)
            if (br > 0) arcTo(Rect(0f, size.height - 2 * br, 2 * br, size.height), 90f, 90f, false)
            close()
        }
        return Outline.Generic(p)
    }
}

/** Draws a qamariya window: an arch frame with a fan of coloured glass and lower panes. */
fun DrawScope.drawQamariya(
    frame: Color,
    glass: List<Color> = Palette.Glass,
    panes: Color = Color.White.copy(alpha = 0.10f),
    strokeScale: Float = 1f,
    fill: Float = 1f,
) {
    val w = size.width
    val r = w / 2f
    val cx = w / 2f
    val cy = r
    val sw = w * 0.035f * strokeScale
    val inner = r - sw * 1.6f
    // lower panes
    drawRect(panes, Offset(sw / 2, cy), Size(w - sw, size.height - cy - sw / 2))
    // glass fan in the upper semicircle
    val n = 5
    val lit = (n * fill).toInt().coerceIn(0, n)
    for (k in 0 until n) {
        val start = 180f + 180f / n * k
        val col = if (k < lit || fill >= 1f) glass[k % glass.size] else glass[k % glass.size].copy(alpha = 0.18f)
        drawArc(col, start, 180f / n, useCenter = true, topLeft = Offset(cx - inner, cy - inner), size = Size(inner * 2, inner * 2))
    }
    // tracery spokes
    for (k in 0..n) {
        val a = Math.toRadians((180.0 + 180.0 / n * k))
        drawLine(frame, Offset(cx, cy), Offset(cx + (r - sw / 2) * cos(a).toFloat(), cy + (r - sw / 2) * sin(a).toFloat()), sw * 0.6f)
    }
    // hub
    drawArc(frame, 180f, 180f, true, Offset(cx - r * 0.24f, cy - r * 0.24f), Size(r * 0.48f, r * 0.48f))
    // frame: arch outline and pane mullions
    val path = Path().apply {
        moveTo(sw / 2, size.height - sw / 2); lineTo(sw / 2, cy)
        arcTo(Rect(sw / 2, sw / 2, w - sw / 2, 2 * r - sw / 2), 180f, 180f, false)
        lineTo(w - sw / 2, size.height - sw / 2); close()
    }
    drawPath(path, frame, style = Stroke(sw))
    drawLine(frame, Offset(sw / 2, cy), Offset(w - sw / 2, cy), sw * 0.6f)
    val third = (w - sw) / 3f
    drawLine(frame, Offset(sw / 2 + third, cy), Offset(sw / 2 + third, size.height - sw / 2), sw * 0.6f)
    drawLine(frame, Offset(sw / 2 + 2 * third, cy), Offset(sw / 2 + 2 * third, size.height - sw / 2), sw * 0.6f)
}

@Composable
fun QamariyaWindow(modifier: Modifier = Modifier, frame: Color = Palette.Gypsum, fill: Float = 1f, panes: Color = Color.White.copy(alpha = 0.10f)) {
    Canvas(modifier) { drawQamariya(frame, panes = panes, fill = fill) }
}

/** A gypsum frieze: the zig-zag band that runs along Sana'ani tower houses. */
@Composable
fun Frieze(modifier: Modifier = Modifier, color: Color = Q.colors.frieze, height: Dp = 8.dp) {
    Canvas(modifier.fillMaxWidth().height(height)) {
        val h = size.height
        val step = h * 1.6f
        var x = 0f
        val p = Path()
        p.moveTo(0f, h)
        while (x < size.width) {
            p.lineTo(x + step / 2, 0f); p.lineTo(x + step, h); x += step
        }
        drawPath(p, color, style = Stroke(h * 0.16f))
        var d = step / 2
        while (d < size.width) { drawCircle(color, h * 0.12f, Offset(d, h * 0.72f)); d += step }
    }
}

/** Progress drawn as a row of glass panes that light up. */
@Composable
fun GlassProgress(progress: Float, modifier: Modifier = Modifier, color: Color = Palette.Saffron, segments: Int = 12, height: Dp = 6.dp) {
    val track = Q.colors.cardBorder
    Canvas(modifier.fillMaxWidth().height(height)) {
        val gap = size.height * 0.6f
        val segW = (size.width - gap * (segments - 1)) / segments
        val filled = progress.coerceIn(0f, 1f) * segments
        for (i in 0 until segments) {
            // segments fill from the right (start) in a right-to-left interface
            val x = size.width - (i + 1) * segW - i * gap
            drawRoundRect(track, Offset(x, 0f), Size(segW, size.height), androidx.compose.ui.geometry.CornerRadius(size.height / 2))
            val f = (filled - i).coerceIn(0f, 1f)
            if (f > 0f) drawRoundRect(color, Offset(x + segW * (1 - f), 0f), Size(segW * f, size.height), androidx.compose.ui.geometry.CornerRadius(size.height / 2))
        }
    }
}

/** A semicircular score gauge made of glass wedges (results screen). */
@Composable
fun ScoreFan(score: Float, modifier: Modifier = Modifier, wedges: Int = 10) {
    val frame = if (Q.colors.isDark) Color(0xFF2A3346) else Palette.Gypsum
    val off = Q.colors.cardBorder
    Canvas(modifier) {
        val w = size.width
        val r = w / 2f
        val sw = w * 0.02f
        val lit = (score.coerceIn(0f, 1f) * wedges)
        for (k in 0 until wedges) {
            val col = Palette.Glass[k % Palette.Glass.size]
            // light up from the right side (reading direction)
            val idx = wedges - 1 - k
            val a = when { idx < lit.toInt() -> 1f; idx < lit -> 0.55f; else -> 0f }
            val start = 180f + 180f / wedges * k
            drawArc(if (a > 0) col.copy(alpha = a) else off, start, 180f / wedges, true, Offset(sw, sw), Size(w - 2 * sw, w - 2 * sw))
        }
        for (k in 0..wedges) {
            val ang = Math.toRadians(180.0 + 180.0 / wedges * k)
            drawLine(frame, Offset(r, r), Offset(r + r * cos(ang).toFloat(), r + r * sin(ang).toFloat()), sw * 1.4f, StrokeCap.Round)
        }
        drawArc(frame, 180f, 180f, false, Offset(sw, sw), Size(w - 2 * sw, w - 2 * sw), style = Stroke(sw * 2))
        // the hub is a half disc so nothing spills below the fan's baseline
        drawArc(frame, 180f, 180f, true, Offset(r - r * 0.52f, r - r * 0.52f), Size(r * 1.04f, r * 1.04f))
    }
}

/** Subtle lattice used behind hero headers. */
fun DrawScope.drawLattice(color: Color, cell: Float) {
    var y = 0f
    var row = 0
    while (y < size.height + cell) {
        var x = if (row % 2 == 0) 0f else cell / 2
        while (x < size.width + cell) {
            val p = Path().apply { moveTo(x, y - cell * 0.32f); lineTo(x + cell * 0.32f, y); lineTo(x, y + cell * 0.32f); lineTo(x - cell * 0.32f, y); close() }
            drawPath(p, color, style = Stroke(1.2f))
            x += cell
        }
        y += cell / 2; row++
    }
}

@Composable
fun GlassDot(color: Color, modifier: Modifier = Modifier.size(10.dp)) {
    Box(modifier) { Canvas(Modifier.size(10.dp)) { drawCircle(color) } }
}
