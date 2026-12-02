package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Star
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.designsystem.DifficultyBadge
import com.example.core.designsystem.EmptyStateView
import com.example.core.designsystem.GameCatalogCard
import com.example.core.designsystem.PuzzleWorldCard
import com.example.core.designsystem.SectionHeader
import com.example.core.designsystem.StarBadge
import com.example.core.designsystem.StatusPill
import com.example.data.local.entity.GameEntity
import com.example.ui.shell.ShellUiState

@Composable
fun HomeScreen(
  state: ShellUiState.Ready,
  onInspectGame: (GameEntity) -> Unit,
  onOpenExplore: () -> Unit,
  onOpenChallenges: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val featuredMvpGames = state.games.filter { it.isFeatured }
  val recommendedGames = state.games.filter { !it.isMvpTarget }.take(4)

  LazyColumn(
    modifier = modifier.fillMaxSize().testTag("home_screen"),
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(20.dp),
  ) {
    item {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
          Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
          )
          Text(
            text = stringResource(R.string.home_greeting_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          StatusPill(
            text = "${state.player.totalStars}",
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
            icon = Icons.Rounded.Star,
          )
          StatusPill(
            text = "${state.player.currentStreak}d",
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
            icon = Icons.Rounded.LocalFireDepartment,
          )
        }
      }
    }

    item {
      Surface(
        modifier = Modifier.fillMaxWidth().height(206.dp).clip(MaterialTheme.shapes.extraLarge),
        shape = MaterialTheme.shapes.extraLarge,
        onClick = onOpenExplore,
      ) {
        Box(modifier = Modifier.fillMaxSize()) {
          Image(
            painter = painterResource(id = R.drawable.img_hero_banner),
            contentDescription = stringResource(R.string.cd_hero_banner),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
          )
          Box(
            modifier =
              Modifier.fillMaxSize()
                .background(
                  Brush.verticalGradient(
                    colors =
                      listOf(
                        Color(0xFF0B101B).copy(alpha = 0.25f),
                        Color(0xFF0B101B).copy(alpha = 0.90f),
                      )
                  )
                )
          )
          Column(
            modifier = Modifier.align(Alignment.BottomStart).padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            StatusPill(
              text = stringResource(R.string.home_hero_badge),
              containerColor = Color(0xFF6C72FF).copy(alpha = 0.28f),
              contentColor = Color(0xFFE0E2FF),
              icon = Icons.Rounded.AutoAwesome,
            )
            Text(
              text = stringResource(R.string.home_hero_title),
              style = MaterialTheme.typography.headlineSmall,
              color = Color.White,
            )
            Text(
              text = stringResource(R.string.home_hero_subtitle),
              style = MaterialTheme.typography.bodySmall,
              color = Color.White.copy(alpha = 0.85f),
            )
          }
        }
      }
    }

    item {
      SectionHeader(title = stringResource(R.string.home_continue_playing))
      Spacer(Modifier.height(10.dp))
      if (state.activeSessions.isEmpty()) {
        EmptyStateView(
          icon = Icons.Rounded.PlayArrow,
          title = "Ready to Start",
          subtitle = stringResource(R.string.home_no_active_sessions),
        )
      } else {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          state.activeSessions.forEach { item ->
            PuzzleWorldCard(onClick = { /* Resumed in Phase 2/3 */ }) {
              Row(
                modifier = Modifier.fillMaxWidth().padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                  Text(
                    text = item.gameTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = "${item.session.movesCount} moves • ${item.session.elapsedSec}s",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
                StatusPill(
                  text = item.session.status.name,
                  containerColor = MaterialTheme.colorScheme.primaryContainer,
                  contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                )
              }
            }
          }
        }
      }
    }

    item {
      SectionHeader(
        title = stringResource(R.string.home_featured_games),
        trailingLabel = stringResource(R.string.nav_explore),
        onTrailingClick = onOpenExplore,
      )
    }

    items(featuredMvpGames, key = { it.gameId }) { game ->
      GameCatalogCard(game = game, onClick = { onInspectGame(game) })
    }

    item {
      SectionHeader(
        title = stringResource(R.string.home_daily_activity),
        trailingLabel = stringResource(R.string.nav_challenges),
        onTrailingClick = onOpenChallenges,
      )
      Spacer(Modifier.height(10.dp))
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        state.challenges.take(2).forEach { challenge ->
          PuzzleWorldCard(
            onClick = onOpenChallenges,
            modifier = Modifier.testTag("home_challenge_${challenge.challengeId}"),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth().padding(14.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically,
            ) {
              Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
              ) {
                Icon(
                  imageVector = Icons.Rounded.CalendarToday,
                  contentDescription = null,
                  tint = MaterialTheme.colorScheme.primary,
                  modifier = Modifier.size(22.dp),
                )
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                  Text(
                    text = challenge.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                  )
                  Text(
                    text = challenge.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
              Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(4.dp),
              ) {
                DifficultyBadge(challenge.difficulty)
                StarBadge(challenge.rewardStars)
              }
            }
          }
        }
      }
    }

    if (recommendedGames.isNotEmpty()) {
      item {
        SectionHeader(title = stringResource(R.string.home_recommended))
      }
      items(recommendedGames, key = { "rec_${it.gameId}" }) { game ->
        GameCatalogCard(game = game, onClick = { onInspectGame(game) })
      }
    }
  }
}
