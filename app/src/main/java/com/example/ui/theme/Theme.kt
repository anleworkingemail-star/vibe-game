package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.example.domain.model.GameVisualStyle
import com.example.domain.model.ThemeMode

private val PuzzleDarkColorScheme =
  darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = DarkSecondary,
    onSecondary = DarkOnSecondary,
    secondaryContainer = DarkSecondaryContainer,
    onSecondaryContainer = DarkOnSecondaryContainer,
    tertiary = DarkTertiary,
    onTertiary = DarkOnTertiary,
    tertiaryContainer = DarkTertiaryContainer,
    onTertiaryContainer = DarkOnTertiaryContainer,
    background = DarkBackground,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkTextSecondary,
    surfaceContainerHigh = DarkSurfaceHigh,
    outline = DarkOutline,
    error = DarkError,
    onError = Color(0xFF3E0505),
  )

private val PuzzleLightColorScheme =
  lightColorScheme(
    primary = LightPrimary,
    onPrimary = LightOnPrimary,
    primaryContainer = LightPrimaryContainer,
    onPrimaryContainer = LightOnPrimaryContainer,
    secondary = LightSecondary,
    onSecondary = LightOnSecondary,
    secondaryContainer = LightSecondaryContainer,
    onSecondaryContainer = LightOnSecondaryContainer,
    tertiary = LightTertiary,
    onTertiary = LightOnTertiary,
    tertiaryContainer = LightTertiaryContainer,
    onTertiaryContainer = LightOnTertiaryContainer,
    background = LightBackground,
    onBackground = LightTextPrimary,
    surface = LightSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightTextSecondary,
    surfaceContainerHigh = LightSurfaceHigh,
    outline = LightOutline,
    error = LightError,
    onError = Color.White,
  )

val LocalIsDarkTheme = staticCompositionLocalOf { true }
val LocalReducedMotion = staticCompositionLocalOf { false }
val LocalHighContrast = staticCompositionLocalOf { false }
val LocalGameStylePalette =
  staticCompositionLocalOf {
    stylePaletteFor(GameVisualStyle.PREMIUM_MODERN, darkTheme = true)
  }

@Composable
fun PuzzleWorldTheme(
  themeMode: ThemeMode = ThemeMode.DARK,
  reducedMotion: Boolean = false,
  highContrast: Boolean = false,
  content: @Composable () -> Unit,
) {
  val systemDark = isSystemInDarkTheme()
  val isDark =
    when (themeMode) {
      ThemeMode.SYSTEM -> systemDark
      ThemeMode.LIGHT -> false
      ThemeMode.DARK -> true
    }

  val baseScheme = if (isDark) PuzzleDarkColorScheme else PuzzleLightColorScheme
  val colorScheme =
    if (highContrast) {
      baseScheme.copy(
        outline = if (isDark) Color(0xFF7B8CA8) else Color(0xFF475569),
        surfaceVariant = if (isDark) Color(0xFF222D45) else Color(0xFFE2E8F5),
      )
    } else {
      baseScheme
    }

  CompositionLocalProvider(
    LocalIsDarkTheme provides isDark,
    LocalReducedMotion provides reducedMotion,
    LocalHighContrast provides highContrast,
    LocalGameStylePalette provides stylePaletteFor(GameVisualStyle.PREMIUM_MODERN, isDark),
  ) {
    MaterialTheme(
      colorScheme = colorScheme,
      typography = PuzzleWorldTypography,
      shapes = PuzzleWorldShapes,
      content = content,
    )
  }
}

@Composable
fun HybridGameTheme(
  visualStyle: GameVisualStyle,
  content: @Composable () -> Unit,
) {
  val isDark = LocalIsDarkTheme.current
  val palette = stylePaletteFor(visualStyle, isDark)
  CompositionLocalProvider(LocalGameStylePalette provides palette) { content() }
}
