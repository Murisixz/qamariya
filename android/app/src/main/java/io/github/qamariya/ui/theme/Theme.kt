// SPDX-License-Identifier: GPL-3.0-or-later
package io.github.qamariya.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.qamariya.R
import io.github.qamariya.data.ReadingFont
import io.github.qamariya.data.Settings
import io.github.qamariya.data.ThemeMode

// ---------------------------------------------------------------- palette
// Inspired by the qamariya windows of old Sana'a: gypsum-white tracery on brown brick,
// set with coloured glass (saffron, pomegranate, turquoise, lapis, emerald).
object Palette {
    val Paper = Color(0xFFF5EFE3)
    val PaperDeep = Color(0xFFECE2CF)
    val Card = Color(0xFFFFFCF6)
    val Ink = Color(0xFF1B2236)
    val InkSoft = Color(0xFF545E73)
    val Lapis = Color(0xFF23356E)
    val LapisDeep = Color(0xFF17244F)
    val LapisSoft = Color(0xFFDCE3F4)
    val Saffron = Color(0xFFE0A030)
    val SaffronSoft = Color(0xFFF8E7C3)
    val Pomegranate = Color(0xFFB23A3A)
    val PomegranateSoft = Color(0xFFF5DAD6)
    val Turquoise = Color(0xFF1F7A78)
    val TurquoiseSoft = Color(0xFFD3ECEA)
    val Emerald = Color(0xFF2E7D4F)
    val EmeraldSoft = Color(0xFFD9EEDF)
    val Brick = Color(0xFF8C4A2F)
    val Gypsum = Color(0xFFFFF6E6)
    val Night = Color(0xFF0F1420)
    val NightCard = Color(0xFF171E2C)
    val NightRaised = Color(0xFF202939)
    val Glass = listOf(Color(0xFFE0A030), Color(0xFFC0453F), Color(0xFF2FA39A), Color(0xFF4C7BD9), Color(0xFF3E9A5E), Color(0xFF8E5BB5))
}

@Immutable
data class QColors(
    val success: Color, val successSoft: Color,
    val danger: Color, val dangerSoft: Color,
    val saffron: Color, val saffronSoft: Color,
    val teal: Color, val tealSoft: Color,
    val lapisSoft: Color,
    val frieze: Color,
    val cardBorder: Color,
    val highlight: Color,
    val hero: Color, val heroDeep: Color, val onHero: Color,
    val muted: Color,
    val isDark: Boolean,
)

private val LightQ = QColors(
    success = Palette.Emerald, successSoft = Palette.EmeraldSoft, danger = Palette.Pomegranate, dangerSoft = Palette.PomegranateSoft,
    saffron = Color(0xFFB57A12), saffronSoft = Palette.SaffronSoft, teal = Palette.Turquoise, tealSoft = Palette.TurquoiseSoft,
    lapisSoft = Palette.LapisSoft, frieze = Palette.Brick.copy(alpha = 0.55f), cardBorder = Color(0x1F1B2236),
    highlight = Color(0x66E0A030), hero = Palette.Lapis, heroDeep = Palette.LapisDeep, onHero = Palette.Gypsum,
    muted = Palette.InkSoft, isDark = false,
)
private val DarkQ = QColors(
    success = Color(0xFF6BC48F), successSoft = Color(0xFF1C3A2A), danger = Color(0xFFE77B72), dangerSoft = Color(0xFF3F2224),
    saffron = Color(0xFFF0B452), saffronSoft = Color(0xFF3A2E17), teal = Color(0xFF58C2B8), tealSoft = Color(0xFF16332F),
    lapisSoft = Color(0xFF1F2A45), frieze = Color(0x66E0A030), cardBorder = Color(0x26FFFFFF),
    highlight = Color(0x55E0A030), hero = Color(0xFF1A2550), heroDeep = Color(0xFF111934), onHero = Palette.Gypsum,
    muted = Color(0xFF9AA6BA), isDark = true,
)

private val LightScheme = lightColorScheme(
    primary = Palette.Lapis, onPrimary = Palette.Gypsum, primaryContainer = Palette.LapisSoft, onPrimaryContainer = Palette.LapisDeep,
    secondary = Palette.Saffron, onSecondary = Color(0xFF2A1A00), secondaryContainer = Palette.SaffronSoft, onSecondaryContainer = Color(0xFF4A3000),
    tertiary = Palette.Turquoise, onTertiary = Color.White, tertiaryContainer = Palette.TurquoiseSoft, onTertiaryContainer = Color(0xFF0B3B3A),
    error = Palette.Pomegranate, onError = Color.White, errorContainer = Palette.PomegranateSoft, onErrorContainer = Color(0xFF4A1010),
    background = Palette.Paper, onBackground = Palette.Ink, surface = Palette.Paper, onSurface = Palette.Ink,
    surfaceVariant = Palette.PaperDeep, onSurfaceVariant = Palette.InkSoft, outline = Color(0xFF8D8576), outlineVariant = Color(0xFFD8CDB8),
    surfaceContainerLowest = Color.White, surfaceContainerLow = Palette.Card, surfaceContainer = Color(0xFFFBF6EC),
    surfaceContainerHigh = Color(0xFFF2EADB), surfaceContainerHighest = Palette.PaperDeep,
)
private val DarkScheme = darkColorScheme(
    primary = Color(0xFFA9BCF2), onPrimary = Color(0xFF0E1A3F), primaryContainer = Color(0xFF263769), onPrimaryContainer = Color(0xFFDCE3F4),
    secondary = Color(0xFFF0B452), onSecondary = Color(0xFF2A1A00), secondaryContainer = Color(0xFF4A3712), onSecondaryContainer = Color(0xFFF8E7C3),
    tertiary = Color(0xFF58C2B8), onTertiary = Color(0xFF00201E), tertiaryContainer = Color(0xFF16413D), onTertiaryContainer = Color(0xFFD3ECEA),
    error = Color(0xFFE77B72), onError = Color(0xFF3B0A0A), errorContainer = Color(0xFF5A2326), onErrorContainer = Color(0xFFF5DAD6),
    background = Palette.Night, onBackground = Color(0xFFE8ECF3), surface = Palette.Night, onSurface = Color(0xFFE8ECF3),
    surfaceVariant = Palette.NightRaised, onSurfaceVariant = Color(0xFFB4BED0), outline = Color(0xFF6B768A), outlineVariant = Color(0xFF2E384B),
    surfaceContainerLowest = Color(0xFF0B0F18), surfaceContainerLow = Palette.NightCard, surfaceContainer = Color(0xFF1A2232),
    surfaceContainerHigh = Palette.NightRaised, surfaceContainerHighest = Color(0xFF283247),
)

// ---------------------------------------------------------------- type
val Kufi = FontFamily(Font(R.font.reem_kufi_medium, FontWeight.Medium), Font(R.font.reem_kufi_bold, FontWeight.Bold))
val Plex = FontFamily(
    Font(R.font.plex_arabic_regular, FontWeight.Normal), Font(R.font.plex_arabic_medium, FontWeight.Medium),
    Font(R.font.plex_arabic_semibold, FontWeight.SemiBold), Font(R.font.plex_arabic_bold, FontWeight.Bold),
)
val Naskh = FontFamily(Font(R.font.noto_naskh_regular, FontWeight.Normal), Font(R.font.noto_naskh_bold, FontWeight.Bold))

private val tight = LineHeightStyle(LineHeightStyle.Alignment.Center, LineHeightStyle.Trim.None)

val QTypography = Typography(
    displayLarge = TextStyle(fontFamily = Kufi, fontWeight = FontWeight.Bold, fontSize = 44.sp, lineHeight = 60.sp),
    displayMedium = TextStyle(fontFamily = Kufi, fontWeight = FontWeight.Bold, fontSize = 36.sp, lineHeight = 50.sp),
    displaySmall = TextStyle(fontFamily = Kufi, fontWeight = FontWeight.Bold, fontSize = 30.sp, lineHeight = 42.sp),
    headlineLarge = TextStyle(fontFamily = Kufi, fontWeight = FontWeight.Bold, fontSize = 28.sp, lineHeight = 40.sp),
    headlineMedium = TextStyle(fontFamily = Kufi, fontWeight = FontWeight.Bold, fontSize = 24.sp, lineHeight = 36.sp),
    headlineSmall = TextStyle(fontFamily = Kufi, fontWeight = FontWeight.Bold, fontSize = 21.sp, lineHeight = 32.sp),
    titleLarge = TextStyle(fontFamily = Kufi, fontWeight = FontWeight.Bold, fontSize = 20.sp, lineHeight = 30.sp),
    titleMedium = TextStyle(fontFamily = Plex, fontWeight = FontWeight.SemiBold, fontSize = 17.sp, lineHeight = 26.sp),
    titleSmall = TextStyle(fontFamily = Plex, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, lineHeight = 23.sp),
    bodyLarge = TextStyle(fontFamily = Plex, fontWeight = FontWeight.Normal, fontSize = 16.sp, lineHeight = 27.sp, lineHeightStyle = tight),
    bodyMedium = TextStyle(fontFamily = Plex, fontWeight = FontWeight.Normal, fontSize = 14.5.sp, lineHeight = 24.sp, lineHeightStyle = tight),
    bodySmall = TextStyle(fontFamily = Plex, fontWeight = FontWeight.Normal, fontSize = 13.sp, lineHeight = 20.sp),
    labelLarge = TextStyle(fontFamily = Plex, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, lineHeight = 22.sp),
    labelMedium = TextStyle(fontFamily = Plex, fontWeight = FontWeight.Medium, fontSize = 13.sp, lineHeight = 18.sp),
    labelSmall = TextStyle(fontFamily = Plex, fontWeight = FontWeight.Medium, fontSize = 11.5.sp, lineHeight = 16.sp),
)

val QShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp), small = RoundedCornerShape(12.dp), medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp), extraLarge = RoundedCornerShape(30.dp),
)

/** How long-form lesson text is set. */
@Immutable
data class ReadingStyle(val family: FontFamily, val scale: Float) {
    val body: TextStyle get() = TextStyle(fontFamily = family, fontSize = (17 * scale).sp, lineHeight = (17 * scale * if (family == Naskh) 1.95f else 1.8f).sp)
}

/** Digit preferences: Eastern Arabic (١٢٣) or Western (123) in the interface, and optional conversion of book text. */
@Immutable
data class DigitsPref(val eastern: Boolean, val convertContent: Boolean)

val LocalQColors = staticCompositionLocalOf { LightQ }
val LocalReading = staticCompositionLocalOf { ReadingStyle(Naskh, 1f) }
val LocalDigits = staticCompositionLocalOf { DigitsPref(eastern = true, convertContent = false) }

object Q {
    val colors: QColors @Composable get() = LocalQColors.current
}

@Composable
fun QamariyaTheme(settings: Settings, content: @Composable () -> Unit) {
    val dark = when (settings.theme) { ThemeMode.SYSTEM -> isSystemInDarkTheme(); ThemeMode.LIGHT -> false; ThemeMode.DARK -> true }
    val scheme: ColorScheme = if (dark) DarkScheme else LightScheme
    MaterialTheme(colorScheme = scheme, typography = QTypography, shapes = QShapes) {
        CompositionLocalProvider(
            LocalQColors provides if (dark) DarkQ else LightQ,
            LocalReading provides ReadingStyle(if (settings.readingFont == ReadingFont.NASKH) Naskh else Plex, settings.textScale),
            LocalDigits provides DigitsPref(settings.easternDigits, settings.convertContentDigits),
            // The interface is Arabic-first: always right-to-left, whatever the device language.
            LocalLayoutDirection provides LayoutDirection.Rtl,
            content = content,
        )
    }
}
