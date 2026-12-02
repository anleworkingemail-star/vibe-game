package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.designsystem.EmptyStateView
import com.example.core.designsystem.MetricPillCard
import com.example.core.designsystem.PuzzleWorldCard
import com.example.core.designsystem.SectionHeader
import com.example.core.designsystem.StarBadge
import com.example.core.designsystem.XpProgressBar
import com.example.ui.shell.ShellUiState

@Composable
fun ProfileScreen(
  state: ShellUiState.Ready,
  modifier: Modifier = Modifier,
) {
  val totalWins = state.statistics.sumOf { it.gamesWon }

  LazyColumn(
    modifier = modifier.fillMaxSize().testTag("profile_screen"),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(18.dp),
  ) {
    item {
      Text(
        text = stringResource(R.string.profile_title),
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.onBackground,
      )
    }

    item {
      PuzzleWorldCard {
        Column(
          modifier = Modifier.fillMaxWidth().padding(18.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
              Text(
                text = state.player.displayName,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text = stringResource(R.string.profile_xp_format, state.player.totalXp),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary,
              )
            }
          }
          XpProgressBar(level = state.player.level, totalXp = state.player.totalXp)
        }
      }
    }

    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        MetricPillCard(
          label = stringResource(R.string.profile_stars_label),
          value = "${state.player.totalStars}",
          icon = Icons.Rounded.Star,
          accent = MaterialTheme.colorScheme.tertiary,
          modifier = Modifier.weight(1f),
        )
        MetricPillCard(
          label = stringResource(R.string.profile_streak_label),
          value = "${state.player.currentStreak}d",
          icon = Icons.Rounded.LocalFireDepartment,
          accent = MaterialTheme.colorScheme.secondary,
          modifier = Modifier.weight(1f),
        )
        MetricPillCard(
          label = stringResource(R.string.profile_wins_label),
          value = "$totalWins",
          icon = Icons.Rounded.CheckCircle,
          accent = MaterialTheme.colorScheme.primary,
          modifier = Modifier.weight(1f),
        )
      }
    }

    item { SectionHeader(title = stringResource(R.string.profile_history_title)) }

    if (state.rewardHistory.isEmpty()) {
      item {
        EmptyStateView(
          icon = Icons.Rounded.History,
          title = "No Rewards Logged Yet",
          subtitle = stringResource(R.string.profile_history_empty),
        )
      }
    } else {
      items(state.rewardHistory, key = { it.rewardId }) { reward ->
        PuzzleWorldCard {
          Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
              Text(
                text = reward.title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text = "+${reward.xpDelta} XP",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary,
              )
            }
            if (reward.starsDelta > 0) {
              StarBadge(reward.starsDelta)
            }
          }
        }
      }
    }
  }
}
