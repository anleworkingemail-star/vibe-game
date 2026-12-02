package com.example.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.model.AppLanguage
import com.example.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.settingsDataStore: DataStore<Preferences> by
  preferencesDataStore(name = "puzzle_world_settings")

data class AppSettings(
  val soundEnabled: Boolean = true,
  val musicEnabled: Boolean = false,
  val hapticsEnabled: Boolean = true,
  val themeMode: ThemeMode = ThemeMode.DARK,
  val reducedMotion: Boolean = false,
  val highContrast: Boolean = false,
  val language: AppLanguage = AppLanguage.ENGLISH,
)

class SettingsDataStore(private val context: Context) {
  private object Keys {
    val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
    val MUSIC_ENABLED = booleanPreferencesKey("music_enabled")
    val HAPTICS_ENABLED = booleanPreferencesKey("haptics_enabled")
    val THEME_MODE = stringPreferencesKey("theme_mode")
    val REDUCED_MOTION = booleanPreferencesKey("reduced_motion")
    val HIGH_CONTRAST = booleanPreferencesKey("high_contrast")
    val LANGUAGE_CODE = stringPreferencesKey("language_code")
  }

  val settingsFlow: Flow<AppSettings> =
    context.settingsDataStore.data.map { prefs ->
      val themeName = prefs[Keys.THEME_MODE] ?: ThemeMode.DARK.name
      val langCode = prefs[Keys.LANGUAGE_CODE] ?: AppLanguage.ENGLISH.code
      AppSettings(
        soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
        musicEnabled = prefs[Keys.MUSIC_ENABLED] ?: false,
        hapticsEnabled = prefs[Keys.HAPTICS_ENABLED] ?: true,
        themeMode = runCatching { ThemeMode.valueOf(themeName) }.getOrDefault(ThemeMode.DARK),
        reducedMotion = prefs[Keys.REDUCED_MOTION] ?: false,
        highContrast = prefs[Keys.HIGH_CONTRAST] ?: false,
        language = AppLanguage.entries.firstOrNull { it.code == langCode } ?: AppLanguage.ENGLISH,
      )
    }

  suspend fun setSoundEnabled(enabled: Boolean) {
    context.settingsDataStore.edit { it[Keys.SOUND_ENABLED] = enabled }
  }

  suspend fun setMusicEnabled(enabled: Boolean) {
    context.settingsDataStore.edit { it[Keys.MUSIC_ENABLED] = enabled }
  }

  suspend fun setHapticsEnabled(enabled: Boolean) {
    context.settingsDataStore.edit { it[Keys.HAPTICS_ENABLED] = enabled }
  }

  suspend fun setThemeMode(mode: ThemeMode) {
    context.settingsDataStore.edit { it[Keys.THEME_MODE] = mode.name }
  }

  suspend fun setReducedMotion(enabled: Boolean) {
    context.settingsDataStore.edit { it[Keys.REDUCED_MOTION] = enabled }
  }

  suspend fun setHighContrast(enabled: Boolean) {
    context.settingsDataStore.edit { it[Keys.HIGH_CONTRAST] = enabled }
  }

  suspend fun setLanguage(language: AppLanguage) {
    context.settingsDataStore.edit { it[Keys.LANGUAGE_CODE] = language.code }
  }
}
