package com.example.ui.screens

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.designsystem.DifficultyBadge
import com.example.core.designsystem.PuzzleWorldCard
import com.example.core.designsystem.SectionHeader
import com.example.core.designsystem.StarBadge
import com.example.core.designsystem.StatusPill
import com.example.data.local.entity.DailyChallengeEntity
import com.example.ui.shell.ShellUiState

@Composable
fun ChallengesScreen(
  state: ShellUiState.Ready,
  onInspectGameById: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val dailyChallenges = state.challenges.filter { !it.isWeeklyEvent }
  val weeklyEvents = state.challenges.filter { it.isWeeklyEvent }

  LazyColumn(
    modifier = modifier.fillMaxSize().testTag("challenges_screen"),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(18.dp),
  ) {
    item {
      Text(
        text = stringResource(R.string.challenges_title),
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.onBackground,
      )
    }

    item {
      Surface(
        modifier = Modifier.fillMaxWidth().height(176.dp).clip(MaterialTheme.shapes.extraLarge),
        shape = MaterialTheme.shapes.extraLarge,
      ) {
        Box(modifier = Modifier.fillMaxSize()) {
          Image(
            painter = painterResource(id = R.drawable.img_challenges_banner),
            contentDescription = stringResource(R.string.cd_challenges_banner),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
          )
          Box(
            modifier =
              Modifier.fillMaxSize()
                .background(
                  Brush.verticalGradient(
                    listOf(Color.Transparent, Color(0xFF0B101B).copy(alpha = 0.88f))
                  )
                )
          )
          Column(
            modifier = Modifier.align(Alignment.BottomStart).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            StatusPill(
              text = "Deterministic Seeded Challenges",
              containerColor = Color(0xFFFBBF24).copy(alpha = 0.25f),
              contentColor = Color(0xFFFDE68A),
              icon = Icons.Rounded.EmojiEvents,
            )
            Text(
              text = "Daily & Weekly Rotation",
              style = MaterialTheme.typography.titleLarge,
              color = Color.White,
            )
          }
        }
      }
    }

    item { SectionHeader(title = stringResource(R.string.challenges_daily_header)) }

    items(dailyChallenges, key = { it.challengeId }) { challenge ->
      ChallengeItemCard(
        challenge = challenge,
        onClick = { onInspectGameById(challenge.gameId) },
      )
    }

    item { SectionHeader(title = stringResource(R.string.challenges_weekly_header)) }

    items(weeklyEvents, key = { it.challengeId }) { challenge ->
      ChallengeItemCard(
        challenge = challenge,
        onClick = { onInspectGameById(challenge.gameId) },
      )
    }
  }
}

@Composable
private fun ChallengeItemCard(
  challenge: DailyChallengeEntity,
  onClick: () -> Unit,
) {
  PuzzleWorldCard(
    onClick = onClick,
    modifier = Modifier.fillMaxWidth().testTag("challenge_card_${challenge.challengeId}"),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
          Text(
            text = challenge.title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Text(
            text = challenge.subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
        if (challenge.isCompleted) {
          Icon(
            imageVector = Icons.Rounded.CheckCircle,
            contentDescription = "Completed",
            tint = MaterialTheme.colorScheme.secondary,
          )
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          DifficultyBadge(challenge.difficulty)
          StatusPill(
            text = "+${challenge.rewardXp} XP",
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
          )
        }
        StarBadge(challenge.rewardStars)
      }
    }
  }
}
