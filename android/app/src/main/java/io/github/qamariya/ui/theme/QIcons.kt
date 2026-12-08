// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp

/** Qamariya's own line icons (24-unit grid, 1.8 stroke, round joins). */
object QIcons {
    private fun icon(name: String, strokes: List<String>, fills: List<String> = emptyList(), width: Float = 1.8f): ImageVector =
        ImageVector.Builder(name, 24.dp, 24.dp, 24f, 24f).apply {
            strokes.forEach {
                addPath(addPathNodes(it), fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = width,
                    strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round)
            }
            fills.forEach { addPath(addPathNodes(it), fill = SolidColor(Color.Black)) }
        }.build()

    /** Points right: "back" in a right-to-left interface. */
    val Back = icon("back", listOf("M5 12h13", "M12 6l6 6-6 6"))
    val Forward = icon("forward", listOf("M19 12H6", "M12 6l-6 6 6 6"))
    val Add = icon("add", listOf("M12 5v14", "M5 12h14"))
    val Close = icon("close", listOf("M6.5 6.5l11 11", "M17.5 6.5l-11 11"))
    val Check = icon("check", listOf("M5 12.5l4.5 4.5L19 7.5"), width = 2.2f)
    val ChevronDown = icon("chevronDown", listOf("M6 9.5l6 6 6-6"))
    val ChevronUp = icon("chevronUp", listOf("M6 14.5l6-6 6 6"))
    val ChevronStart = icon("chevronStart", listOf("M9 6l6 6-6 6"))
    val ChevronEnd = icon("chevronEnd", listOf("M15 6l-6 6 6 6"))
    val Book = icon("book", listOf("M5 4.5h10.5a3 3 0 0 1 3 3V20H7.5A2.5 2.5 0 0 1 5 17.5z", "M5 17.5A2.5 2.5 0 0 1 7.5 15h11", "M9 8.5h6"))
    val Pages = icon("pages", listOf("M3 5.5c3-1 6-1 9 1v13c-3-2-6-2-9-1z", "M21 5.5c-3-1-6-1-9 1v13c3-2 6-2 9-1z"))
    val Quiz = icon("quiz", listOf("M7 4.5H6A1.5 1.5 0 0 0 4.5 6v13.5A1.5 1.5 0 0 0 6 21h12a1.5 1.5 0 0 0 1.5-1.5V6A1.5 1.5 0 0 0 18 4.5h-1", "M9 3h6v3H9z", "M8.5 13l2.5 2.5 4.5-5"))
    val Cube = icon("cube", listOf("M12 3l8 4.5v9L12 21l-8-4.5v-9z", "M4 7.5l8 4.5 8-4.5", "M12 12v9"))
    val Play = icon("play", emptyList(), listOf("M8 5.5v13l10.5-6.5z"))
    val Settings = icon("settings", listOf("M4 7h9", "M18 7h2", "M4 17h2", "M11 17h9", "M13.5 7a2.25 2.25 0 1 0 4.5 0a2.25 2.25 0 1 0-4.5 0", "M6 17a2.25 2.25 0 1 0 4.5 0a2.25 2.25 0 1 0-4.5 0"))
    val Info = icon("info", listOf("M12 21a9 9 0 1 0 0-18a9 9 0 1 0 0 18z", "M12 11v5.5"), listOf("M10.9 7.8a1.1 1.1 0 1 0 2.2 0a1.1 1.1 0 1 0-2.2 0z"))
    val History = icon("history", listOf("M4.5 12a7.5 7.5 0 1 0 2.2-5.3", "M4 4.5V8h3.5", "M12 8v4.5l3 2"))
    val Trash = icon("trash", listOf("M5 7h14", "M10 7V4.5h4V7", "M7 7l1 13h8l1-13", "M10.5 11v5.5", "M13.5 11v5.5"))
    val Search = icon("search", listOf("M10.5 17.5a7 7 0 1 0 0-14a7 7 0 1 0 0 14z", "M15.5 15.5L20 20"))
    val Hint = icon("hint", listOf("M9 18h6", "M10 21h4", "M12 3a6 6 0 0 0-3.5 10.9c.6.5 1 1.2 1 2.1h5c0-.9.4-1.6 1-2.1A6 6 0 0 0 12 3z"))
    val TextSize = icon("textSize", listOf("M3.5 18l4.5-12h1l4.5 12", "M5.5 14h6", "M14.5 18l3-8 3 8", "M15.5 15.5h4"))
    val Grid = icon("grid", listOf("M4 4h7v7H4z", "M13 4h7v7h-7z", "M4 13h7v7H4z", "M13 13h7v7h-7z"))
    val ArrowUp = icon("arrowUp", listOf("M12 19V5", "M6 11l6-6 6 6"))
    val ArrowDown = icon("arrowDown", listOf("M12 5v14", "M6 13l6 6 6-6"))
    val Glossary = icon("glossary", listOf("M4 6h8", "M4 12h8", "M4 18h5", "M15 10.5l2.5-6 2.5 6", "M15.8 8.7h3.4", "M15 13.5h5l-5 6h5"))
    val Sparkle = icon("sparkle", listOf("M12 3l1.8 5.2L19 10l-5.2 1.8L12 17l-1.8-5.2L5 10l5.2-1.8z"))
    val Flask = icon("flask", listOf("M9.5 3h5", "M10 3v6l-5 9.5A1.7 1.7 0 0 0 6.5 21h11a1.7 1.7 0 0 0 1.5-2.5L14 9V3", "M7.5 15h9"))
    val Pen = icon("pen", listOf("M4 20l4-1 11-11-3-3L5 16z", "M14 6l3 3"))
    val Retry = icon("retry", listOf("M19.5 12a7.5 7.5 0 1 1-2.2-5.3", "M20 4.5V8h-3.5"))
    val Timer = icon("timer", listOf("M12 21a8 8 0 1 0 0-16a8 8 0 1 0 0 16z", "M12 9v4.5", "M9.5 2.5h5"))
    val Import = icon("import", listOf("M12 4v11", "M7.5 10.5L12 15l4.5-4.5", "M4.5 15.5V19h15v-3.5"))
    val Eye = icon("eye", listOf("M2.5 12s3.5-6.5 9.5-6.5S21.5 12 21.5 12 18 18.5 12 18.5 2.5 12 2.5 12z", "M12 14.8a2.8 2.8 0 1 0 0-5.6a2.8 2.8 0 1 0 0 5.6z"))
    val Flag = icon("flag", listOf("M5 21V4", "M5 4h11l-2 4 2 4H5"))
    val More = icon("more", emptyList(), listOf("M10.4 5a1.6 1.6 0 1 0 3.2 0a1.6 1.6 0 1 0-3.2 0z", "M10.4 12a1.6 1.6 0 1 0 3.2 0a1.6 1.6 0 1 0-3.2 0z", "M10.4 19a1.6 1.6 0 1 0 3.2 0a1.6 1.6 0 1 0-3.2 0z"))
    val Target = icon("target", listOf("M12 21a9 9 0 1 0 0-18a9 9 0 1 0 0 18z", "M12 16.5a4.5 4.5 0 1 0 0-9a4.5 4.5 0 1 0 0 9z"), listOf("M10.6 12a1.4 1.4 0 1 0 2.8 0a1.4 1.4 0 1 0-2.8 0z"))
    val Shield = icon("shield", listOf("M12 3l7.5 3v5.5c0 4.5-3.2 8-7.5 9.5-4.3-1.5-7.5-5-7.5-9.5V6z", "M8.8 12l2.2 2.2 4.2-4.4"))
    val Gift = icon("gift", listOf("M4.5 11h15v9h-15z", "M3.5 7.5h17V11h-17z", "M12 7.5V20", "M12 7.5C10.5 4.5 7 4 7 6.2 7 7.5 9.5 7.5 12 7.5z", "M12 7.5c1.5-3 5-3.5 5-1.3 0 1.3-2.5 1.3-5 1.3z"))
    /** A plain camera, not a brand mark. */
    val Camera = icon("camera", listOf("M7 3.5h10a3.5 3.5 0 0 1 3.5 3.5v10a3.5 3.5 0 0 1-3.5 3.5H7A3.5 3.5 0 0 1 3.5 17V7A3.5 3.5 0 0 1 7 3.5z", "M12 15.8a3.8 3.8 0 1 0 0-7.6a3.8 3.8 0 1 0 0 7.6z"), listOf("M16.3 7.4a1.1 1.1 0 1 0 2.2 0a1.1 1.1 0 1 0-2.2 0z"))
    val External = icon("external", listOf("M14 4h6v6", "M20 4l-9 9", "M18 14v5a1 1 0 0 1-1 1H5a1 1 0 0 1-1-1V7a1 1 0 0 1 1-1h5"))
    val Layers = icon("layers", listOf("M12 4l8.5 4.5L12 13 3.5 8.5z", "M3.5 12.5L12 17l8.5-4.5", "M3.5 16.5L12 21l8.5-4.5"))
}
