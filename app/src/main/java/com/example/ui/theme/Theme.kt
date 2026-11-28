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
  val brandBlue: Color,
  val brandDarkBlue: Color,
  val brandCobalt: Color,
  val brandGlow: Color,
  val brandBg: Color,
  val brandInk: Color,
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
    background = IcePaperBg,
    cardSurface = CardSurface,
    softSurface = SoftBlueSurface,
    interimSurface = InterimBlueSurface,
    border = BorderBlue,
    strongBorder = StrongBorderBlue,
    ink = NavyInk,
    inkMuted = NavyMuted,
    selectedPillBg = NavyInk,
    selectedPillFg = Color.White,
    brandBlue = TrustBrandBlue,
    brandDarkBlue = TrustBrandDarkBlue,
    brandCobalt = TrustBrandCobalt,
    brandGlow = TrustBrandGlow,
    brandBg = TrustBrandBg,
    brandInk = TrustBrandInk,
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
    highlightInk = NavyInk,
    chipBg = NavyInk,
    chipFg = Color.White,
  )

private val DarkSavdhanPalette =
  SavdhanColors(
    isDark = true,
    background = DarkBlueBg,
    cardSurface = DarkBlueCardSurface,
    softSurface = DarkBlueSoftSurface,
    interimSurface = DarkBlueInterimSurface,
    border = DarkBlueBorder,
    strongBorder = DarkBlueStrongBorder,
    ink = DarkInkWhite,
    inkMuted = DarkInkMuted,
    selectedPillBg = TrustBrandBlue,
    selectedPillFg = Color.White,
    brandBlue = DarkBrandBlue,
    brandDarkBlue = DarkBrandDarkBlue,
    brandCobalt = DarkBrandCobalt,
    brandGlow = DarkBrandGlow,
    brandBg = DarkBrandBg,
    brandInk = DarkBrandInk,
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
    highlightInk = NavyInk,
    chipBg = DarkBrandBlue,
    chipFg = Color.White,
  )

val LocalSavdhanColors = staticCompositionLocalOf { LightSavdhanPalette }

object SavdhanTheme {
  val colors: SavdhanColors
    @Composable get() = LocalSavdhanColors.current
}

private val LightM3Scheme =
  lightColorScheme(
    primary = TrustBrandBlue,
    onPrimary = Color.White,
    secondary = NavyInk,
    onSecondary = Color.White,
    tertiary = CarefulAmber,
    onTertiary = CarefulAmberInk,
    error = DangerRed,
    onError = Color.White,
    background = IcePaperBg,
    onBackground = NavyInk,
    surface = CardSurface,
    onSurface = NavyInk,
    surfaceVariant = SoftBlueSurface,
    onSurfaceVariant = NavyMuted,
    outline = StrongBorderBlue,
  )

private val DarkM3Scheme =
  darkColorScheme(
    primary = DarkBrandBlue,
    onPrimary = Color.White,
    secondary = DarkBrandInk,
    onSecondary = DarkBlueBg,
    tertiary = CarefulAmber,
    onTertiary = CarefulAmberInk,
    error = DangerRed,
    onError = Color.White,
    background = DarkBlueBg,
    onBackground = DarkInkWhite,
    surface = DarkBlueCardSurface,
    onSurface = DarkInkWhite,
    surfaceVariant = DarkBlueSoftSurface,
    onSurfaceVariant = DarkInkMuted,
    outline = DarkBlueStrongBorder,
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
