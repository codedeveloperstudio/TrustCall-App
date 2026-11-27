package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class SavdhanColors(
  val isDark: Boolean,
  val background: Color,
  val cardSurface: Color,
  val softSurface: Color,
  val interimSurface: Color,
  val border: Color,
  val strongBorder: Color,
  val ink: Color,
  val inkMuted: Color,
  val selectedPillBg: Color,
  val selectedPillFg: Color,
  val green: Color,
  val greenDeep: Color,
  val greenGlow: Color,
  val greenBg: Color,
  val greenInk: Color,
  val amber: Color,
  val amberBg: Color,
  val amberInk: Color,
  val red: Color,
  val redBg: Color,
  val redInk: Color,
  val highlightBg: Color,
  val highlightInk: Color,
  val chipBg: Color,
  val chipFg: Color,
)

private val LightSavdhanPalette =
  SavdhanColors(
    isDark = false,
    background = WarmPaperBg,
    cardSurface = CardSurface,
    softSurface = SoftSurface,
    interimSurface = Color(0xFFF4F2EC),
    border = BorderBeige,
    strongBorder = StrongBorder,
    ink = InkBlack,
    inkMuted = InkMuted,
    selectedPillBg = InkBlack,
    selectedPillFg = Color.White,
    green = GuardGreen,
    greenDeep = GuardGreenDeep,
    greenGlow = GuardGreenGlow,
    greenBg = GuardGreenBg,
    greenInk = GuardGreenInk,
    amber = CarefulAmber,
    amberBg = CarefulAmberBg,
    amberInk = CarefulAmberInk,
    red = DangerRed,
    redBg = DangerRedBg,
    redInk = DangerRedInk,
    highlightBg = HighlightYellow,
    highlightInk = InkBlack,
    chipBg = InkBlack,
    chipFg = Color.White,
  )

private val DarkSavdhanPalette =
  SavdhanColors(
    isDark = true,
    background = DarkBg,
    cardSurface = DarkCardSurface,
    softSurface = DarkSoftSurface,
    interimSurface = DarkInterimSurface,
    border = DarkBorder,
    strongBorder = DarkStrongBorder,
    ink = DarkInkWhite,
    inkMuted = DarkInkMuted,
    selectedPillBg = Color.White,
    selectedPillFg = InkBlack,
    green = GuardGreen,
    greenDeep = GuardGreenDeep,
    greenGlow = GuardGreenGlow,
    greenBg = DarkGuardGreenBg,
    greenInk = DarkGuardGreenInk,
    amber = CarefulAmber,
    amberBg = DarkCarefulAmberBg,
    amberInk = DarkCarefulAmberInk,
    red = DangerRed,
    redBg = DarkDangerRedBg,
    redInk = DarkDangerRedInk,
    highlightBg = HighlightYellow,
    highlightInk = InkBlack,
    chipBg = Color.White,
    chipFg = InkBlack,
  )

val LocalSavdhanColors = staticCompositionLocalOf { LightSavdhanPalette }

object SavdhanTheme {
  val colors: SavdhanColors
    @Composable get() = LocalSavdhanColors.current
}

private val LightM3Scheme =
  lightColorScheme(
    primary = GuardGreen,
    onPrimary = Color.White,
    secondary = InkBlack,
    onSecondary = Color.White,
    tertiary = CarefulAmber,
    onTertiary = CarefulAmberInk,
    error = DangerRed,
    onError = Color.White,
    background = WarmPaperBg,
    onBackground = InkBlack,
    surface = CardSurface,
    onSurface = InkBlack,
    surfaceVariant = SoftSurface,
    onSurfaceVariant = InkMuted,
    outline = StrongBorder,
  )

private val DarkM3Scheme =
  darkColorScheme(
    primary = GuardGreen,
    onPrimary = Color.White,
    secondary = Color.White,
    onSecondary = InkBlack,
    tertiary = CarefulAmber,
    onTertiary = CarefulAmberInk,
    error = DangerRed,
    onError = Color.White,
    background = DarkBg,
    onBackground = DarkInkWhite,
    surface = DarkCardSurface,
    onSurface = DarkInkWhite,
    surfaceVariant = DarkSoftSurface,
    onSurfaceVariant = DarkInkMuted,
    outline = DarkStrongBorder,
  )

@Composable
fun SavdhanAwaazTheme(
  darkTheme: Boolean = false,
  content: @Composable () -> Unit,
) {
  val palette = if (darkTheme) DarkSavdhanPalette else LightSavdhanPalette
  val m3Scheme = if (darkTheme) DarkM3Scheme else LightM3Scheme

  CompositionLocalProvider(LocalSavdhanColors provides palette) {
    MaterialTheme(
      colorScheme = m3Scheme,
      typography = SavdhanTypography,
      content = content,
    )
  }
}
