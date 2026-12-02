package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.TextFields
import androidx.compose.material.icons.rounded.WaterDrop
import androidx.compose.material.icons.rounded.Widgets
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.designsystem.PuzzleWorldCard
import com.example.core.designsystem.StarBadge
import com.example.core.designsystem.StatusPill
import com.example.ui.shell.ShellUiState

private fun achievementIcon(key: String): ImageVector =
  when (key) {
    "bolt" -> Icons.Rounded.Bolt
    "star" -> Icons.Rounded.Star
    "flame" -> Icons.Rounded.LocalFireDepartment
    "grid" -> Icons.Rounded.GridView
    "water" -> Icons.Rounded.WaterDrop
    "blocks" -> Icons.Rounded.Widgets
    "compass" -> Icons.Rounded.Explore
    "calendar" -> Icons.Rounded.CalendarMonth
    "text" -> Icons.Rounded.TextFields
    else -> Icons.Rounded.Search
  }

@Composable
fun AchievementsScreen(
  state: ShellUiState.Ready,
  modifier: Modifier = Modifier,
) {
  val unlockedCount = state.achievements.count { it.progress.isUnlocked }
  val totalCount = state.achievements.size

  LazyColumn(
    modifier = modifier.fillMaxSize().testTag("achievements_screen"),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(14.dp),
  ) {
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = stringResource(R.string.achievements_title),
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onBackground,
        )
        StatusPill(
          text = stringResource(R.string.achievements_unlocked_count, unlockedCount, totalCount),
          containerColor = MaterialTheme.colorScheme.primaryContainer,
          contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        )
      }
    }

    items(state.achievements, key = { it.achievement.achievementId }) { item ->
      val isUnlocked = item.progress.isUnlocked
      PuzzleWorldCard(
        modifier =
          Modifier.fillMaxWidth().testTag("achievement_card_${item.achievement.achievementId}")
      ) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(16.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Box(
              modifier =
                Modifier.size(46.dp)
                  .clip(MaterialTheme.shapes.medium)
                  .background(
                    if (isUnlocked) MaterialTheme.colorScheme.secondaryContainer
                    else MaterialTheme.colorScheme.surfaceVariant
                  ),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = achievementIcon(item.achievement.badgeIconKey),
                contentDescription = item.achievement.title,
                tint =
                  if (isUnlocked) MaterialTheme.colorScheme.secondary
                  else MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
              Text(
                text = item.achievement.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text = item.achievement.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }

            Icon(
              imageVector = if (isUnlocked) Icons.Rounded.CheckCircle else Icons.Rounded.Lock,
              contentDescription = if (isUnlocked) "Unlocked" else "Locked",
              tint =
                if (isUnlocked) MaterialTheme.colorScheme.secondary
                else MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }

          LinearProgressIndicator(
            progress = { item.fraction },
            modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(50)),
            color =
              if (isUnlocked) MaterialTheme.colorScheme.secondary
              else MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
          )

          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "${item.progress.currentValue} / ${item.achievement.targetValue}",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
              Text(
                text = "+${item.achievement.rewardXp} XP",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
              )
              StarBadge(item.achievement.rewardStars)
            }
          }
        }
      }
    }
  }
}
