// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.common

import androidx.compose.ui.graphics.luminance
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import io.github.qamariya.data.LoadedBook
import io.github.qamariya.ui.LocalContainer
import io.github.qamariya.ui.theme.Palette
import io.github.qamariya.ui.theme.Q
import io.github.qamariya.ui.theme.QIcons
import io.github.qamariya.ui.theme.QamariyaWindow

/** A quiet top bar that sits on the page colour. */
@Composable
fun QTopBar(
    title: String,
    subtitle: String? = null,
    onBack: (() -> Unit)? = null,
    container: Color = MaterialTheme.colorScheme.background,
    content: Color = MaterialTheme.colorScheme.onBackground,
    actions: @Composable RowScope.() -> Unit = {},
) {
    StatusBarIcons(dark = container.luminance() > 0.5f)
    Surface(color = container, contentColor = content) {
        Row(
            Modifier.fillMaxWidth().statusBarsPadding().heightIn(min = 60.dp).padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (onBack != null) IconButton(onBack) { Icon(QIcons.Back, "رجوع") } else Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f).padding(horizontal = 4.dp)) {
                if (subtitle != null) Text(subtitle, style = MaterialTheme.typography.labelMedium, color = content.copy(alpha = 0.7f), maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            actions()
        }
    }
}

@Composable
fun QCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    color: Color = MaterialTheme.colorScheme.surfaceContainerLow,
    border: Color = Q.colors.cardBorder,
    shape: RoundedCornerShape = RoundedCornerShape(18.dp),
    padding: PaddingValues = PaddingValues(16.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    val m = modifier
    if (onClick != null) {
        Surface(onClick = onClick, modifier = m, shape = shape, color = color, border = BorderStroke(1.dp, border)) { Column(Modifier.padding(padding), content = content) }
    } else {
        Surface(modifier = m, shape = shape, color = color, border = BorderStroke(1.dp, border)) { Column(Modifier.padding(padding), content = content) }
    }
}

/** Small rounded label. */
@Composable
fun Tag(text: String, color: Color = MaterialTheme.colorScheme.primary, soft: Color = color.copy(alpha = 0.12f), icon: ImageVector? = null, modifier: Modifier = Modifier, onClick: (() -> Unit)? = null) {
    Row(
        modifier.clip(RoundedCornerShape(50)).background(soft)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick).padding(horizontal = 12.dp, vertical = 5.dp) else Modifier.padding(horizontal = 10.dp, vertical = 3.dp)),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        if (icon != null) Icon(icon, null, Modifier.size(14.dp), tint = color)
        Text(text, style = MaterialTheme.typography.labelMedium, color = color, maxLines = 1)
    }
}

@Composable
fun SectionHeader(text: String, modifier: Modifier = Modifier, trailing: @Composable (() -> Unit)? = null) {
    Row(modifier.fillMaxWidth().padding(top = 8.dp, bottom = 6.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(width = 4.dp, height = 18.dp).background(Palette.Saffron, RoundedCornerShape(2.dp)))
        Spacer(Modifier.width(8.dp))
        Text(text, style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
        trailing?.invoke()
    }
}

@Composable
fun PrimaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, icon: ImageVector? = null, enabled: Boolean = true, color: Color = MaterialTheme.colorScheme.primary, onColor: Color = MaterialTheme.colorScheme.onPrimary) {
    Button(
        onClick, modifier.heightIn(min = 52.dp), enabled = enabled, shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = color, contentColor = onColor),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
    ) {
        if (icon != null) { Icon(icon, null, Modifier.size(20.dp)); Spacer(Modifier.width(8.dp)) }
        Text(text, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
fun SoftButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, icon: ImageVector? = null, enabled: Boolean = true) {
    OutlinedButton(
        onClick, modifier.heightIn(min = 48.dp), enabled = enabled, shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
    ) {
        if (icon != null) { Icon(icon, null, Modifier.size(18.dp)); Spacer(Modifier.width(6.dp)) }
        Text(text, style = MaterialTheme.typography.labelLarge)
    }
}

/** A round icon in a tinted disc. */
@Composable
fun IconDisc(icon: ImageVector, tint: Color, size: Dp = 40.dp, modifier: Modifier = Modifier) {
    Box(modifier.size(size).background(tint.copy(alpha = 0.14f), CircleShape), contentAlignment = Alignment.Center) {
        Icon(icon, null, Modifier.size(size * 0.5f), tint = tint)
    }
}

@Composable
fun LoadingState(message: String = "جارٍ التحميل…", modifier: Modifier = Modifier.fillMaxSize()) {
    val t = rememberInfiniteTransition(label = "loading")
    val fill by t.animateFloat(0f, 1f, infiniteRepeatable(tween(1400), RepeatMode.Restart), label = "fill")
    Column(modifier, verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        QamariyaWindow(Modifier.size(width = 56.dp, height = 74.dp), frame = MaterialTheme.colorScheme.primary, fill = (fill * 1.2f).coerceAtMost(0.999f),
            panes = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f))
        Spacer(Modifier.height(16.dp))
        Text(message, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun MessageState(title: String, body: String, modifier: Modifier = Modifier.fillMaxSize(), action: (@Composable () -> Unit)? = null) {
    Column(modifier.padding(32.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        QamariyaWindow(Modifier.size(width = 64.dp, height = 84.dp), frame = MaterialTheme.colorScheme.outline, fill = 0.4f, panes = Color.Transparent)
        Spacer(Modifier.height(18.dp))
        Text(title, style = MaterialTheme.typography.titleLarge, textAlign = TextAlign.Center)
        Spacer(Modifier.height(6.dp))
        Text(body, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
        if (action != null) { Spacer(Modifier.height(20.dp)); action() }
    }
}

@Composable
fun ConfirmDialog(title: String, text: String, confirm: String, onConfirm: () -> Unit, onDismiss: () -> Unit, danger: Boolean = false) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title, style = MaterialTheme.typography.titleLarge) },
        text = { Text(text, style = MaterialTheme.typography.bodyMedium) },
        confirmButton = {
            TextButton(onConfirm) { Text(confirm, color = if (danger) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold) }
        },
        dismissButton = { TextButton(onDismiss) { Text("إلغاء") } },
        shape = RoundedCornerShape(24.dp),
    )
}

sealed interface BookLoad {
    data object Loading : BookLoad
    data class Ready(val lb: LoadedBook) : BookLoad
    data class Failed(val message: String) : BookLoad
}

/** Loads (or reuses) a parsed book for a screen. */
@Composable
fun rememberBook(bookId: String): BookLoad {
    val c = LocalContainer.current
    var state by remember(bookId) { mutableStateOf(c.books.cached(bookId)?.let { BookLoad.Ready(it) } ?: BookLoad.Loading) }
    LaunchedEffect(bookId) {
        if (state !is BookLoad.Ready) state = try { BookLoad.Ready(c.books.load(bookId)) } catch (e: Exception) { BookLoad.Failed(e.message ?: "تعذّر فتح الكتاب.") }
    }
    return state
}

/** Standard frame for screens that need a loaded book. */
@Composable
fun WithBook(bookId: String, onBack: () -> Unit, content: @Composable (LoadedBook) -> Unit) {
    when (val s = rememberBook(bookId)) {
        BookLoad.Loading -> Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) { LoadingState() }
        is BookLoad.Failed -> Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column { QTopBar("", onBack = onBack); MessageState("تعذّر فتح الكتاب", s.message) }
        }
        is BookLoad.Ready -> content(s.lb)
    }
}

@Composable
fun Dot(color: Color, size: Dp = 8.dp) = Box(Modifier.size(size).background(color, CircleShape))

@Composable
fun ContentTint(color: Color, content: @Composable () -> Unit) = CompositionLocalProvider(LocalContentColor provides color, content = content)

fun Modifier.clickableIf(enabled: Boolean, onClick: () -> Unit): Modifier = if (enabled) this.clickable(onClick = onClick) else this

fun Long.toColor(): Color = Color(this.toInt() or 0xFF000000.toInt())

/**
 * Sets the status-bar icon colour for the screen that is showing. The app's theme can differ
 * from the system's, and some screens sit under a dark hero, so each screen decides for itself.
 */
@Composable
fun StatusBarIcons(dark: Boolean) {
    val view = androidx.compose.ui.platform.LocalView.current
    if (view.isInEditMode) return
    androidx.compose.runtime.SideEffect {
        val window = (view.context as? android.app.Activity)?.window ?: return@SideEffect
        androidx.core.view.WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = dark
    }
}
