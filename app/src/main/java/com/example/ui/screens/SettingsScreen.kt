package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.designsystem.PuzzleWorldCard
import com.example.domain.model.AppLanguage
import com.example.domain.model.ThemeMode
import com.example.ui.shell.ShellUiState

@Composable
fun SettingsScreen(
  state: ShellUiState.Ready,
  onSoundChanged: (Boolean) -> Unit,
  onMusicChanged: (Boolean) -> Unit,
  onHapticsChanged: (Boolean) -> Unit,
  onThemeModeChanged: (ThemeMode) -> Unit,
  onReducedMotionChanged: (Boolean) -> Unit,
  onHighContrastChanged: (Boolean) -> Unit,
  onLanguageChanged: (AppLanguage) -> Unit,
  modifier: Modifier = Modifier,
) {
  val settings = state.settings

  LazyColumn(
    modifier = modifier.fillMaxSize().testTag("settings_screen"),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(18.dp),
  ) {
    item {
      Text(
        text = stringResource(R.string.settings_title),
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.onBackground,
      )
    }

    item {
      PuzzleWorldCard {
        Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
          Text(
            text = stringResource(R.string.settings_section_audio),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
          )
          SettingToggleRow(
            title = stringResource(R.string.settings_sound_title),
            subtitle = stringResource(R.string.settings_sound_desc),
            checked = settings.soundEnabled,
            onCheckedChange = onSoundChanged,
            testTag = "switch_sound",
          )
          HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
          SettingToggleRow(
            title = stringResource(R.string.settings_music_title),
            subtitle = stringResource(R.string.settings_music_desc),
            checked = settings.musicEnabled,
            onCheckedChange = onMusicChanged,
            testTag = "switch_music",
          )
          HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
          SettingToggleRow(
            title = stringResource(R.string.settings_haptics_title),
            subtitle = stringResource(R.string.settings_haptics_desc),
            checked = settings.hapticsEnabled,
            onCheckedChange = onHapticsChanged,
            testTag = "switch_haptics",
          )
        }
      }
    }

    item {
      PuzzleWorldCard {
        Column(
          modifier = Modifier.fillMaxWidth().padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Text(
            text = stringResource(R.string.settings_section_appearance),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
          )
          Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
              text = stringResource(R.string.settings_theme_title),
              style = MaterialTheme.typography.titleSmall,
              color = MaterialTheme.colorScheme.onSurface,
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
              items(ThemeMode.entries) { mode ->
                FilterChip(
                  selected = settings.themeMode == mode,
                  onClick = { onThemeModeChanged(mode) },
                  label = { Text(mode.displayName) },
                  modifier = Modifier.testTag("theme_chip_${mode.name.lowercase()}"),
                )
              }
            }
          }
          HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
          SettingToggleRow(
            title = stringResource(R.string.settings_reduced_motion_title),
            subtitle = stringResource(R.string.settings_reduced_motion_desc),
            checked = settings.reducedMotion,
            onCheckedChange = onReducedMotionChanged,
            testTag = "switch_reduced_motion",
          )
          HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
          SettingToggleRow(
            title = stringResource(R.string.settings_high_contrast_title),
            subtitle = stringResource(R.string.settings_high_contrast_desc),
            checked = settings.highContrast,
            onCheckedChange = onHighContrastChanged,
            testTag = "switch_high_contrast",
          )
          HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
          Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
              text = stringResource(R.string.settings_language_title),
              style = MaterialTheme.typography.titleSmall,
              color = MaterialTheme.colorScheme.onSurface,
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
              items(AppLanguage.entries) { lang ->
                FilterChip(
                  selected = settings.language == lang,
                  onClick = { onLanguageChanged(lang) },
                  label = { Text(lang.displayName) },
                  modifier = Modifier.testTag("lang_chip_${lang.code}"),
                )
              }
            }
          }
        }
      }
    }

    item {
      PuzzleWorldCard {
        Row(
          modifier = Modifier.fillMaxWidth().padding(16.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Icon(
            imageVector = Icons.Rounded.Storage,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary,
          )
          Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
              text = stringResource(R.string.settings_section_data),
              style = MaterialTheme.typography.titleSmall,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = stringResource(R.string.settings_offline_status),
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
        }
      }
    }
  }
}

@Composable
private fun SettingToggleRow(
  title: String,
  subtitle: String,
  checked: Boolean,
  onCheckedChange: (Boolean) -> Unit,
  testTag: String,
) {
  Row(
    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
    Switch(
      checked = checked,
      onCheckedChange = onCheckedChange,
      modifier = Modifier.testTag(testTag),
    )
  }
}
