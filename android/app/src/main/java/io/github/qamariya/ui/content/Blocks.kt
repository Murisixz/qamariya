// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.content

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.qamariya.data.LoadedBook
import io.github.qamariya.format.Block
import io.github.qamariya.ui.common.Tag
import io.github.qamariya.ui.theme.Frieze
import io.github.qamariya.ui.theme.LocalReading
import io.github.qamariya.ui.theme.Palette
import io.github.qamariya.ui.theme.Q
import io.github.qamariya.ui.theme.QIcons

/** What a block renderer may ask the screen to do. */
class BlockActions(
    val lb: LoadedBook,
    val openImage: (path: String, caption: String?) -> Unit,
    val openScene: (Block) -> Unit,
    val openPage: (Int) -> Unit,
    val check: @Composable (Block.Check) -> Unit,
)

@Composable
fun BlockView(b: Block, a: BlockActions, modifier: Modifier = Modifier) {
    Column(modifier) {
        if (b.meta.added && b !is Block.Scene3D && b !is Block.Model3D && b !is Block.Divider) AddedMark()
        when (b) {
            is Block.Heading -> HeadingView(b)
            is Block.Paragraph -> RichText(b.text, style = LocalReading.current.body, modifier = Modifier.fillMaxWidth())
            is Block.ListBlock -> ListView(b)
            is Block.Image -> ImageView(b, a)
            is Block.Gallery -> GalleryView(b, a)
            is Block.Equation -> EquationView(b)
            is Block.Callout -> CalloutView(b, a)
            is Block.Definition -> DefinitionView(b)
            is Block.Example -> ExampleView(b, a)
            is Block.Activity -> ActivityView(b)
            is Block.Table -> TableView(b)
            is Block.Scene3D -> SceneCard(b.title ?: "مشهد تفاعلي ثلاثي الأبعاد", b.caption, a.lb.file(b.poster), b.meta.added) { a.openScene(b) }
            is Block.Model3D -> SceneCard(b.title ?: "مجسّم ثلاثي الأبعاد", b.caption, null, b.meta.added) { a.openScene(b) }
            is Block.Check -> a.check(b)
            is Block.Divider -> Frieze(Modifier.padding(vertical = 8.dp, horizontal = 40.dp), height = 6.dp)
            is Block.Unknown -> b.meta.fallback?.let { RichText(it, style = LocalReading.current.body) }
                ?: Text("(محتوى من نوع «${b.type}» يحتاج إصداراً أحدث من التطبيق)", style = MaterialTheme.typography.bodySmall, color = Q.colors.muted)
        }
    }
}

@Composable
private fun AddedMark() {
    Row(Modifier.padding(bottom = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(QIcons.Sparkle, null, Modifier.size(12.dp), tint = Q.colors.teal)
        Spacer(Modifier.width(4.dp))
        Text("إضافة توضيحية ليست من الكتاب", style = MaterialTheme.typography.labelSmall, color = Q.colors.teal)
    }
}

@Composable
private fun HeadingView(b: Block.Heading) {
    val r = LocalReading.current.scale
    when (b.level) {
        1 -> Column(Modifier.padding(top = 10.dp)) {
            RichText(b.text, style = MaterialTheme.typography.headlineSmall.copy(fontSize = (22 * r).sp, lineHeight = (34 * r).sp), color = MaterialTheme.colorScheme.primary)
            Box(Modifier.padding(top = 6.dp).size(width = 48.dp, height = 3.dp).background(Palette.Saffron, RoundedCornerShape(2.dp)))
        }
        2 -> Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(9.dp).background(Palette.Saffron, RoundedCornerShape(2.dp)))
            Spacer(Modifier.width(10.dp))
            RichText(b.text, style = MaterialTheme.typography.titleLarge.copy(fontSize = (19 * r).sp, lineHeight = (30 * r).sp))
        }
        else -> RichText(b.text, style = MaterialTheme.typography.titleMedium.copy(fontSize = (17 * r).sp, lineHeight = (27 * r).sp, fontWeight = FontWeight.Bold), modifier = Modifier.padding(top = 4.dp))
    }
}

private val ABJAD = listOf("أ", "ب", "جـ", "د", "هـ", "و", "ز", "ح", "ط", "ي", "ك", "ل", "م", "ن", "س", "ع", "ف", "ص", "ق", "ر", "ش", "ت", "ث", "خ", "ذ", "ض", "ظ", "غ")

@Composable
private fun ListView(b: Block.ListBlock) {
    val body = LocalReading.current.body
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        b.items.forEachIndexed { i, item ->
            Row {
                val marker = when (b.style) { "number" -> "${num(i + 1)}."; "abjad" -> "${ABJAD.getOrElse(i) { "${i + 1}" }})"; else -> null }
                Box(Modifier.widthIn(min = 26.dp).padding(top = 2.dp), contentAlignment = Alignment.TopStart) {
                    if (marker != null) Text(marker, style = body.copy(fontWeight = FontWeight.Bold), color = MaterialTheme.colorScheme.primary)
                    else Box(Modifier.padding(top = (body.lineHeight.value * 0.42f).dp).size(7.dp).background(Palette.Saffron, RoundedCornerShape(2.dp)))
                }
                RichText(item, style = body, modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun ImageView(b: Block.Image, a: BlockActions) {
    val f = a.lb.file(b.src)
    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            onClick = { a.openImage(b.src, b.caption) }, shape = RoundedCornerShape(14.dp),
            color = Color.White, modifier = Modifier.fillMaxWidth(b.width.coerceIn(0.3f, 1f)).border(1.dp, Q.colors.cardBorder, RoundedCornerShape(14.dp)),
        ) {
            PackageImage(f, b.alt ?: b.caption, Modifier.fillMaxWidth().padding(6.dp))
        }
        b.caption?.let { RichText(it, style = MaterialTheme.typography.bodySmall, color = Q.colors.muted, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 6.dp, start = 12.dp, end = 12.dp)) }
        b.credit?.let { Text(it, style = MaterialTheme.typography.labelSmall, color = Q.colors.muted) }
    }
}

@Composable
private fun GalleryView(b: Block.Gallery, a: BlockActions) {
    Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        b.images.forEach { img -> Box(Modifier.width(240.dp)) { ImageView(img, a) } }
    }
}

@Composable
private fun EquationView(b: Block.Equation) {
    val scale = LocalReading.current.scale
    Row(
        Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceContainer, RoundedCornerShape(14.dp))
            .border(1.dp, Q.colors.cardBorder, RoundedCornerShape(14.dp)).padding(horizontal = 12.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.weight(1f).horizontalScroll(rememberScrollState()), contentAlignment = Alignment.Center) {
            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                MathFormula(b.tex, fontSize = (19 * scale).sp, dir = b.dir)
            }
        }
        b.label?.let { label ->
            Spacer(Modifier.width(8.dp))
            Text(label, style = MaterialTheme.typography.labelLarge, color = Q.colors.muted)
        }
    }
    b.caption?.let { RichText(it, style = MaterialTheme.typography.bodySmall, color = Q.colors.muted, modifier = Modifier.padding(top = 4.dp, start = 8.dp)) }
}

private data class CalloutStyle(val label: String, val icon: ImageVector, val color: @Composable () -> Color)

private val CALLOUTS = mapOf(
    "note" to CalloutStyle("ملاحظة", QIcons.Info) { MaterialTheme.colorScheme.primary },
    "tip" to CalloutStyle("فائدة", QIcons.Hint) { Q.colors.success },
    "important" to CalloutStyle("مهم", QIcons.Flag) { Q.colors.danger },
    "warning" to CalloutStyle("تنبيه", QIcons.Flag) { Q.colors.danger },
    "definition" to CalloutStyle("تعريف", QIcons.Glossary) { Q.colors.teal },
    "law" to CalloutStyle("قانون", QIcons.Target) { Q.colors.saffron },
    "fact" to CalloutStyle("حقيقة علمية", QIcons.Sparkle) { Q.colors.teal },
    "think" to CalloutStyle("فكّر", QIcons.Hint) { MaterialTheme.colorScheme.primary },
    "history" to CalloutStyle("من التاريخ", QIcons.History) { Palette.Brick },
    "remember" to CalloutStyle("تذكّر", QIcons.Retry) { Q.colors.success },
    "summary" to CalloutStyle("خلاصة", QIcons.Layers) { Q.colors.saffron },
)

@Composable
private fun CalloutView(b: Block.Callout, a: BlockActions) {
    val st = CALLOUTS[b.variant] ?: CALLOUTS.getValue("note")
    val color = st.color()
    Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min).clip(RoundedCornerShape(14.dp)).background(color.copy(alpha = 0.08f))) {
        Box(Modifier.width(4.dp).fillMaxHeight().background(color))
        Column(Modifier.weight(1f).padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(st.icon, null, Modifier.size(18.dp), tint = color)
                Spacer(Modifier.width(6.dp))
                Text(b.title ?: st.label, style = MaterialTheme.typography.titleSmall, color = color)
            }
            b.text?.let { RichText(it, style = LocalReading.current.body, modifier = Modifier.padding(top = 6.dp)) }
            b.blocks.forEach { BlockView(it, a, Modifier.padding(top = 10.dp)) }
        }
    }
}

@Composable
private fun DefinitionView(b: Block.Definition) {
    val teal = Q.colors.teal
    Column(Modifier.fillMaxWidth().background(Q.colors.tealSoft, RoundedCornerShape(14.dp)).padding(14.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            RichText(b.term, style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = teal)
            b.termEn?.let { Spacer(Modifier.width(8.dp)); Text(it, style = MaterialTheme.typography.labelMedium, color = teal.copy(alpha = 0.8f)) }
        }
        RichText(b.text, style = LocalReading.current.body, modifier = Modifier.padding(top = 4.dp))
    }
}

@Composable
private fun ExampleView(b: Block.Example, a: BlockActions) {
    var open by rememberSaveable(b.meta.id ?: b.problem.take(40)) { mutableStateOf(false) }
    val accent = MaterialTheme.colorScheme.primary
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).border(1.5.dp, accent.copy(alpha = 0.35f), RoundedCornerShape(16.dp))) {
        Row(Modifier.fillMaxWidth().background(accent.copy(alpha = 0.08f)).padding(horizontal = 14.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(QIcons.Pen, null, Modifier.size(18.dp), tint = accent)
            Spacer(Modifier.width(8.dp))
            Text(b.title ?: "مثال", style = MaterialTheme.typography.titleSmall, color = accent)
        }
        Column(Modifier.padding(14.dp)) {
            RichText(b.problem, style = LocalReading.current.body)
            if (b.given.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                Text("المعطيات", style = MaterialTheme.typography.labelLarge, color = Q.colors.muted)
                b.given.forEach { RichText("• $it", style = LocalReading.current.body) }
            }
            if (b.solution.isNotEmpty() || b.answer != null) {
                Spacer(Modifier.height(10.dp))
                Surface(onClick = { open = !open }, shape = RoundedCornerShape(12.dp), color = if (open) Color.Transparent else accent.copy(alpha = 0.10f)) {
                    Row(Modifier.padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(if (open) QIcons.ChevronUp else QIcons.Eye, null, Modifier.size(18.dp), tint = accent)
                        Spacer(Modifier.width(6.dp))
                        Text(if (open) "إخفاء الحل" else "حاول أولاً، ثم اعرض الحل", style = MaterialTheme.typography.labelLarge, color = accent)
                    }
                }
                AnimatedVisibility(open) {
                    Column(Modifier.padding(top = 8.dp)) {
                        Text("الحل", style = MaterialTheme.typography.labelLarge, color = Q.colors.muted)
                        b.solution.forEach { BlockView(it, a, Modifier.padding(top = 8.dp)) }
                        b.answer?.let { answer ->
                            Spacer(Modifier.height(10.dp))
                            Row(Modifier.fillMaxWidth().background(Q.colors.successSoft, RoundedCornerShape(12.dp)).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(QIcons.Check, null, Modifier.size(18.dp), tint = Q.colors.success)
                                Spacer(Modifier.width(8.dp))
                                RichText(answer, style = LocalReading.current.body.copy(fontWeight = FontWeight.Bold))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ActivityView(b: Block.Activity) {
    val c = Q.colors.success
    var showResult by rememberSaveable(b.meta.id ?: b.title ?: "act") { mutableStateOf(false) }
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(Q.colors.successSoft.copy(alpha = 0.6f)).padding(14.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(QIcons.Flask, null, Modifier.size(20.dp), tint = c)
            Spacer(Modifier.width(8.dp))
            Text(b.title ?: "نشاط", style = MaterialTheme.typography.titleSmall, color = c)
        }
        val body = LocalReading.current.body
        b.goal?.let { Spacer(Modifier.height(6.dp)); Text("الهدف", style = MaterialTheme.typography.labelLarge, color = Q.colors.muted); RichText(it, style = body) }
        if (b.materials.isNotEmpty()) {
            Spacer(Modifier.height(6.dp)); Text("الأدوات", style = MaterialTheme.typography.labelLarge, color = Q.colors.muted)
            RichText(b.materials.joinToString("، "), style = body)
        }
        if (b.steps.isNotEmpty()) {
            Spacer(Modifier.height(6.dp)); Text("الخطوات", style = MaterialTheme.typography.labelLarge, color = Q.colors.muted)
            b.steps.forEachIndexed { i, s ->
                Row(Modifier.padding(vertical = 3.dp)) {
                    Box(Modifier.padding(top = 3.dp).size(22.dp).background(c, CircleShape), contentAlignment = Alignment.Center) {
                        Text(num(i + 1), style = MaterialTheme.typography.labelSmall, color = Color.White)
                    }
                    Spacer(Modifier.width(8.dp))
                    RichText(s, style = body, modifier = Modifier.weight(1f))
                }
            }
        }
        if (b.observation != null || b.conclusion != null) {
            Spacer(Modifier.height(8.dp))
            Text(if (showResult) "إخفاء الملاحظة والاستنتاج" else "اعرض الملاحظة والاستنتاج", style = MaterialTheme.typography.labelLarge, color = c,
                modifier = Modifier.clip(RoundedCornerShape(8.dp)).clickable { showResult = !showResult }.padding(vertical = 6.dp))
            AnimatedVisibility(showResult) {
                Column {
                    b.observation?.let { Text("الملاحظة", style = MaterialTheme.typography.labelLarge, color = Q.colors.muted); RichText(it, style = body) }
                    b.conclusion?.let { Spacer(Modifier.height(4.dp)); Text("الاستنتاج", style = MaterialTheme.typography.labelLarge, color = Q.colors.muted); RichText(it, style = body) }
                }
            }
        }
    }
}

@Composable
private fun TableView(b: Block.Table) {
    val border = Q.colors.cardBorder
    val headBg = MaterialTheme.colorScheme.primary.copy(alpha = 0.10f)
    val stripe = MaterialTheme.colorScheme.surfaceContainer
    val cols = maxOf(b.header.size, b.rows.maxOfOrNull { it.size } ?: 0)
    if (cols == 0) return
    val headRows = if (b.header.isNotEmpty()) 1 else 0
    val all = if (headRows == 1) listOf(b.header) + b.rows else b.rows
    val headStyle = MaterialTheme.typography.labelLarge
    val bodyStyle = MaterialTheme.typography.bodyMedium
    Column {
        BoxWithConstraints(Modifier.fillMaxWidth()) {
            val available = constraints.maxWidth
            Box(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())) {
                // One shared width per column and one height per row, so the grid lines up
                // however long each cell's text is. Narrow tables stretch to the reading width;
                // wide ones keep their natural widths and scroll sideways.
                Layout(
                    content = {
                        all.forEachIndexed { r, row ->
                            val bg = when {
                                r < headRows -> headBg
                                (r - headRows) % 2 == 1 -> stripe
                                else -> Color.Transparent
                            }
                            for (i in 0 until cols) {
                                Box(
                                    Modifier.background(bg).border(0.5.dp, border).padding(horizontal = 10.dp, vertical = 8.dp),
                                    contentAlignment = Alignment.CenterStart,
                                ) {
                                    RichText(row.getOrElse(i) { "" }, style = if (r < headRows) headStyle else bodyStyle)
                                }
                            }
                        }
                    },
                    modifier = Modifier.clip(RoundedCornerShape(12.dp)).border(1.dp, border, RoundedCornerShape(12.dp)),
                ) { cells, _ ->
                    val minW = 72.dp.roundToPx()
                    val maxW = 240.dp.roundToPx()
                    val rowsN = all.size
                    val widths = IntArray(cols) { c ->
                        (0 until rowsN).maxOf { r -> cells[r * cols + c].maxIntrinsicWidth(Constraints.Infinity) }.coerceIn(minW, maxW)
                    }
                    val total = widths.sum()
                    if (available in (total + 1) until Constraints.Infinity) {
                        val extra = available - total
                        for (c in 0 until cols) widths[c] += extra / cols + if (c < extra % cols) 1 else 0
                    }
                    val heights = IntArray(rowsN) { r ->
                        (0 until cols).maxOf { c -> cells[r * cols + c].minIntrinsicHeight(widths[c]) }
                    }
                    val placeables = cells.mapIndexed { k, m -> m.measure(Constraints.fixed(widths[k % cols], heights[k / cols])) }
                    layout(widths.sum(), heights.sum()) {
                        var y = 0
                        for (r in 0 until rowsN) {
                            var x = 0
                            for (c in 0 until cols) {
                                placeables[r * cols + c].placeRelative(x, y)
                                x += widths[c]
                            }
                            y += heights[r]
                        }
                    }
                }
            }
        }
        b.caption?.let { RichText(it, style = MaterialTheme.typography.bodySmall, color = Q.colors.muted, modifier = Modifier.padding(top = 6.dp)) }
    }
}

/** A tappable poster that opens an interactive 3D scene. */
@Composable
fun SceneCard(title: String, caption: String?, poster: java.io.File?, added: Boolean, onOpen: () -> Unit) {
    val night = Color(0xFF0E1626)
    Surface(onClick = onOpen, shape = RoundedCornerShape(18.dp), color = night, modifier = Modifier.fillMaxWidth()) {
        Column {
            Box(Modifier.fillMaxWidth().aspectRatio(16f / 9f)) {
                if (poster != null) PackageImage(poster, null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop, fallbackRatio = 16f / 9f)
                else Box(Modifier.fillMaxSize().background(Brush.radialGradient(listOf(Color(0xFF1E3260), night))), contentAlignment = Alignment.Center) {
                    Icon(QIcons.Cube, null, Modifier.size(64.dp), tint = Palette.Turquoise.copy(alpha = 0.5f))
                }
                Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color.Transparent, night.copy(alpha = 0.85f)), startY = 120f)))
                Row(Modifier.align(Alignment.TopStart).padding(10.dp)) {
                    Tag("ثلاثي الأبعاد", Color.White, Color.Black.copy(alpha = 0.35f), QIcons.Cube)
                }
                Box(Modifier.align(Alignment.Center).size(60.dp).background(Palette.Saffron, CircleShape), contentAlignment = Alignment.Center) {
                    Icon(QIcons.Play, "افتح المشهد", Modifier.size(30.dp), tint = Color(0xFF2A1A00))
                }
            }
            Column(Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) {
                RichText(title, style = MaterialTheme.typography.titleMedium, color = Palette.Gypsum)
                if (caption != null) RichText(caption, style = MaterialTheme.typography.bodySmall, color = Palette.Gypsum.copy(alpha = 0.75f), modifier = Modifier.padding(top = 2.dp))
                if (added) Text("مشهد توضيحي أُعدّ لهذا التطبيق، ليس من الكتاب", style = MaterialTheme.typography.labelSmall, color = Palette.Turquoise, modifier = Modifier.padding(top = 4.dp))
            }
        }
    }
}

@Composable
fun PageMarker(label: String, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.weight(1f).height(1.dp).background(Q.colors.cardBorder))
        Surface(onClick = onClick, shape = RoundedCornerShape(50), color = MaterialTheme.colorScheme.surfaceContainer, modifier = Modifier.padding(horizontal = 8.dp).heightIn(min = 32.dp)) {
            Row(Modifier.padding(horizontal = 12.dp, vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(QIcons.Pages, null, Modifier.size(15.dp), tint = Q.colors.saffron)
                Spacer(Modifier.width(6.dp))
                Text(label, style = MaterialTheme.typography.labelMedium, color = Q.colors.muted)
            }
        }
        Box(Modifier.weight(1f).height(1.dp).background(Q.colors.cardBorder))
    }
}
