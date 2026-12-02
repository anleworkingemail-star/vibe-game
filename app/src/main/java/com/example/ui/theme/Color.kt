package com.example.ui.theme

import androidx.compose.ui.graphics.Color
import com.example.domain.model.GameVisualStyle

// Signature Premium Modern Tactile Palette — Dark
val DarkBackground = Color(0xFF0E131D)
val DarkSurface = Color(0xFF151C2B)
val DarkSurfaceVariant = Color(0xFF1E273B)
val DarkSurfaceHigh = Color(0xFF26314A)
val DarkOutline = Color(0xFF33415C)
val DarkPrimary = Color(0xFF7B82FF)
val DarkOnPrimary = Color(0xFF0C1033)
val DarkPrimaryContainer = Color(0xFF262C66)
val DarkOnPrimaryContainer = Color(0xFFE0E2FF)
val DarkSecondary = Color(0xFF34D399)
val DarkOnSecondary = Color(0xFF042A1D)
val DarkSecondaryContainer = Color(0xFF103E2E)
val DarkOnSecondaryContainer = Color(0xFFB7F7DF)
val DarkTertiary = Color(0xFFFBBF24)
val DarkOnTertiary = Color(0xFF362200)
val DarkTertiaryContainer = Color(0xFF473106)
val DarkOnTertiaryContainer = Color(0xFFFDE68A)
val DarkTextPrimary = Color(0xFFF3F6FC)
val DarkTextSecondary = Color(0xFF9AA7C0)
val DarkError = Color(0xFFF87171)

// Signature Premium Modern Tactile Palette — Light
val LightBackground = Color(0xFFF5F7FC)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceVariant = Color(0xFFEAEEF8)
val LightSurfaceHigh = Color(0xFFDDE3F2)
val LightOutline = Color(0xFFC5CEE3)
val LightPrimary = Color(0xFF4F46E5)
val LightOnPrimary = Color(0xFFFFFFFF)
val LightPrimaryContainer = Color(0xFFE3E4FF)
val LightOnPrimaryContainer = Color(0xFF1B1464)
val LightSecondary = Color(0xFF059669)
val LightOnSecondary = Color(0xFFFFFFFF)
val LightSecondaryContainer = Color(0xFFD1FAE5)
val LightOnSecondaryContainer = Color(0xFF023B29)
val LightTertiary = Color(0xFFD97706)
val LightOnTertiary = Color(0xFFFFFFFF)
val LightTertiaryContainer = Color(0xFFFEF3C7)
val LightOnTertiaryContainer = Color(0xFF4A2500)
val LightTextPrimary = Color(0xFF111827)
val LightTextSecondary = Color(0xFF52607A)
val LightError = Color(0xFFDC2626)

data class GameStylePalette(
  val accent: Color,
  val accentSoft: Color,
  val boardSurface: Color,
)

fun stylePaletteFor(style: GameVisualStyle, darkTheme: Boolean): GameStylePalette =
  when (style) {
    GameVisualStyle.PREMIUM_MODERN ->
      if (darkTheme) {
        GameStylePalette(Color(0xFF7B82FF), Color(0xFF262C66), Color(0xFF182032))
      } else {
        GameStylePalette(Color(0xFF4F46E5), Color(0xFFE3E4FF), Color(0xFFFFFFFF))
      }
    GameVisualStyle.MINIMALIST ->
      if (darkTheme) {
        GameStylePalette(Color(0xFF38BDF8), Color(0xFF11354A), Color(0xFF121822))
      } else {
        GameStylePalette(Color(0xFF0284C7), Color(0xFFE0F2FE), Color(0xFFFAFAFC))
      }
    GameVisualStyle.CUTE_COZY ->
      if (darkTheme) {
        GameStylePalette(Color(0xFFF472B6), Color(0xFF4B1E38), Color(0xFF211824))
      } else {
        GameStylePalette(Color(0xFFDB2777), Color(0xFFFCE7F3), Color(0xFFFFF8FB))
      }
    GameVisualStyle.COLORFUL_CASUAL ->
      if (darkTheme) {
        GameStylePalette(Color(0xFF34D399), Color(0xFF103E2E), Color(0xFF142224))
      } else {
        GameStylePalette(Color(0xFF059669), Color(0xFFD1FAE5), Color(0xFFF4FBF8))
      }
    GameVisualStyle.MYSTERY_ADVENTURE ->
      if (darkTheme) {
        GameStylePalette(Color(0xFFFBBF24), Color(0xFF473106), Color(0xFF1B1916))
      } else {
        GameStylePalette(Color(0xFFB45309), Color(0xFFFEF3C7), Color(0xFFFDFBF5))
      }
    GameVisualStyle.CREATIVE_ARTISTIC ->
      if (darkTheme) {
        GameStylePalette(Color(0xFFA78BFA), Color(0xFF33235C), Color(0xFF191629))
      } else {
        GameStylePalette(Color(0xFF7C3AED), Color(0xFFEDE9FE), Color(0xFFFAF8FF))
      }
  }
