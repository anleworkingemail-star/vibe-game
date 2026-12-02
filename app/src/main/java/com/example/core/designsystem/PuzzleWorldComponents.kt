package com.example.core.designsystem

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.GridOn
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Sort
import androidx.compose.material.icons.rounded.Spellcheck
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Widgets
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.entity.GameEntity
import com.example.data.local.entity.GameLevelEntity
import com.example.domain.model.DifficultyTier
import com.example.domain.model.PuzzleCategory
import com.example.ui.theme.HybridGameTheme
import com.example.ui.theme.LocalGameStylePalette
import com.example.ui.theme.LocalReducedMotion
import com.example.ui.theme.TabularMetricStyle

fun categoryIcon(category: PuzzleCategory): ImageVector =
  when (category) {
    PuzzleCategory.LOGIC -> Icons.Rounded.GridOn
    PuzzleCategory.MATCHING -> Icons.Rounded.AutoAwesome
    PuzzleCategory.SORTING_PHYSICS -> Icons.Rounded.Sort
    PuzzleCategory.SPATIAL_SHAPE -> Icons.Rounded.Widgets
    PuzzleCategory.WORD -> Icons.Rounded.Spellcheck
    PuzzleCategory.ADVENTURE_MYSTERY -> Icons.Rounded.Search
    PuzzleCategory.CREATIVE_EXPERIMENTAL -> Icons.Rounded.Psychology
  }

@Composable
fun PuzzleWorldCard(
  modifier: Modifier = Modifier,
  onClick: (() -> Unit)? = null,
  containerColor: Color = MaterialTheme.colorScheme.surface,
  borderColor: Color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f),
  content: @Composable ColumnScope.() -> Unit,
) {
  val colors = CardDefaults.cardColors(containerColor = containerColor)
  val border = BorderStroke(1.dp, borderColor)
  if (onClick != null) {
    Card(
      onClick = onClick,
      modifier = modifier,
      shape = MaterialTheme.shapes.large,
      colors = colors,
      border = border,
      elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
      content = content,
    )
  } else {
    Card(
      modifier = modifier,
      shape = MaterialTheme.shapes.large,
      colors = colors,
      border = border,
      elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
      content = content,
    )
  }
}

@Composable
fun StatusPill(
  text: String,
  containerColor: Color,
  contentColor: Color,
  modifier: Modifier = Modifier,
  icon: ImageVector? = null,
) {
  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(50),
    color = containerColor,
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      if (icon != null) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = contentColor,
          modifier = Modifier.size(13.dp),
        )
      }
      Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        color = contentColor,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}

@Composable
fun DifficultyBadge(difficulty: DifficultyTier, modifier: Modifier = Modifier) {
  val (bg, fg) =
    when (difficulty) {
      DifficultyTier.BEGINNER,
      DifficultyTier.EASY ->
        MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
      DifficultyTier.NORMAL ->
        MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
      DifficultyTier.HARD,
      DifficultyTier.EXPERT ->
        MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
      DifficultyTier.MASTER ->
        MaterialTheme.colorScheme.error.copy(alpha = 0.16f) to MaterialTheme.colorScheme.error
    }
  StatusPill(text = difficulty.displayName, containerColor = bg, contentColor = fg, modifier = modifier)
}

@Composable
fun SectionHeader(
  title: String,
  modifier: Modifier = Modifier,
  trailingLabel: String? = null,
  onTrailingClick: (() -> Unit)? = null,
) {
  Row(
    modifier = modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
  ) {
    Text(
      text = title,
      style = MaterialTheme.typography.titleLarge,
      color = MaterialTheme.colorScheme.onBackground,
    )
    if (trailingLabel != null && onTrailingClick != null) {
      TextButton(onClick = onTrailingClick) {
        Text(
          text = trailingLabel,
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.primary,
        )
      }
    }
  }
}

@Composable
fun XpProgressBar(
  level: Int,
  totalXp: Int,
  modifier: Modifier = Modifier,
) {
  val xpPerLevel = 500
  val xpInLevel = totalXp % xpPerLevel
  val progress = (xpInLevel.toFloat() / xpPerLevel).coerceIn(0f, 1f)
  Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Text(
        text = stringResource(R.string.profile_level_format, level),
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = "$xpInLevel / $xpPerLevel XP",
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
    LinearProgressIndicator(
      progress = { progress },
      modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50)),
      color = MaterialTheme.colorScheme.primary,
      trackColor = MaterialTheme.colorScheme.surfaceVariant,
    )
  }
}

@Composable
fun EmptyStateView(
  icon: ImageVector,
  title: String,
  subtitle: String,
  modifier: Modifier = Modifier,
) {
  PuzzleWorldCard(
    modifier = modifier.fillMaxWidth(),
    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(24.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Box(
        modifier =
          Modifier.size(48.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primaryContainer),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.onPrimaryContainer,
          modifier = Modifier.size(24.dp),
        )
      }
      Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = subtitle,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}

@Composable
fun GameCatalogCard(
  game: GameEntity,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  HybridGameTheme(visualStyle = game.visualStyle) {
    val stylePalette = LocalGameStylePalette.current
    val reducedMotion = LocalReducedMotion.current
    val accentColor by
      animateColorAsState(
        targetValue = stylePalette.accent,
        animationSpec = spring(stiffness = if (reducedMotion) Spring.StiffnessHigh else Spring.StiffnessMediumLow),
        label = "accentAnim",
      )

    PuzzleWorldCard(
      onClick = onClick,
      modifier = modifier.fillMaxWidth().testTag("game_card_${game.gameId}"),
      containerColor = MaterialTheme.colorScheme.surface,
      borderColor =
        if (game.isMvpTarget) accentColor.copy(alpha = 0.55f)
        else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Box(
          modifier =
            Modifier.size(52.dp)
              .clip(MaterialTheme.shapes.medium)
              .background(
                Brush.linearGradient(
                  listOf(accentColor.copy(alpha = 0.24f), stylePalette.accentSoft)
                )
              ),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = categoryIcon(game.category),
            contentDescription = game.category.displayName,
            tint = accentColor,
            modifier = Modifier.size(26.dp),
          )
        }

        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Text(
              text = game.title,
              style = MaterialTheme.typography.titleMedium,
              color = MaterialTheme.colorScheme.onSurface,
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            StatusPill(
              text =
                if (game.isMvpTarget) stringResource(R.string.badge_mvp_module)
                else stringResource(R.string.badge_coming_soon),
              containerColor =
                if (game.isMvpTarget) stylePalette.accentSoft
                else MaterialTheme.colorScheme.surfaceVariant,
              contentColor =
                if (game.isMvpTarget) accentColor else MaterialTheme.colorScheme.onSurfaceVariant,
            )
          }
          Text(
            text = game.summary,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
          )
          Text(
            text = "${game.category.displayName} • ${game.visualStyle.displayName}",
            style = MaterialTheme.typography.labelMedium,
            color = accentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }
    }
  }
}

@Composable
fun MetricPillCard(
  label: String,
  value: String,
  icon: ImageVector,
  accent: Color,
  modifier: Modifier = Modifier,
) {
  PuzzleWorldCard(modifier = modifier) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(14.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      Icon(
        imageVector = icon,
        contentDescription = label,
        tint = accent,
        modifier = Modifier.size(20.dp),
      )
      Text(
        text = value,
        style = TabularMetricStyle,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = label,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
      )
    }
  }
}

@Composable
fun ModulePreviewDialog(
  game: GameEntity,
  levels: List<GameLevelEntity>,
  onDismiss: () -> Unit,
) {
  HybridGameTheme(visualStyle = game.visualStyle) {
    val palette = LocalGameStylePalette.current
    AlertDialog(
      onDismissRequest = onDismiss,
      containerColor = MaterialTheme.colorScheme.surface,
      icon = {
        Box(
          modifier =
            Modifier.size(48.dp)
              .clip(MaterialTheme.shapes.medium)
              .background(palette.accentSoft),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = categoryIcon(game.category),
            contentDescription = null,
            tint = palette.accent,
          )
        }
      },
      title = {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Text(
            text = game.title,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Spacer(Modifier.height(4.dp))
          StatusPill(
            text = "${game.category.displayName} • ${game.visualStyle.displayName}",
            containerColor = palette.accentSoft,
            contentColor = palette.accent,
          )
        }
      },
      text = {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          Text(
            text = game.summary,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Surface(
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
          ) {
            Column(
              modifier = Modifier.fillMaxWidth().padding(12.dp),
              verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Text(
                text = "Core Rules",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text = game.rulesOverview,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }

          if (levels.isNotEmpty()) {
            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
            Text(
              text = "Seeded Difficulty Tiers (${levels.size} Tiers Ready)",
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
              levels.take(4).forEach { lvl ->
                Row(
                  modifier = Modifier.fillMaxWidth(),
                  horizontalArrangement = Arrangement.SpaceBetween,
                  verticalAlignment = Alignment.CenterVertically,
                ) {
                  Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                  ) {
                    Icon(
                      imageVector = if (lvl.isUnlocked) Icons.Rounded.Bolt else Icons.Rounded.Lock,
                      contentDescription = null,
                      tint =
                        if (lvl.isUnlocked) palette.accent
                        else MaterialTheme.colorScheme.onSurfaceVariant,
                      modifier = Modifier.size(16.dp),
                    )
                    Text(
                      text = "Tier ${lvl.levelNumber}: ${lvl.difficulty.displayName}",
                      style = MaterialTheme.typography.bodySmall,
                      color = MaterialTheme.colorScheme.onSurface,
                    )
                  }
                  Text(
                    text = "Seed #${lvl.seed}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                  )
                }
              }
            }
          }

          Surface(
            shape = MaterialTheme.shapes.small,
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth().padding(10.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.Extension,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp),
              )
              Text(
                text =
                  if (game.isMvpTarget) {
                    "Foundation schema & seeded levels ready. Interactive gameplay unlocks in Phase 3 MVP."
                  } else {
                    "Registered in the 7-category catalog. Scheduled for Phase 5 Library Expansion."
                  },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }
      },
      confirmButton = {
        Button(
          onClick = onDismiss,
          modifier = Modifier.testTag("dialog_close_button"),
          colors = ButtonDefaults.buttonColors(containerColor = palette.accent),
        ) {
          Text(stringResource(R.string.action_close), fontWeight = FontWeight.SemiBold)
        }
      },
    )
  }
}

@Composable
fun StarBadge(stars: Int, modifier: Modifier = Modifier) {
  Row(
    modifier = modifier,
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    Icon(
      imageVector = Icons.Rounded.Star,
      contentDescription = null,
      tint = MaterialTheme.colorScheme.tertiary,
      modifier = Modifier.size(16.dp),
    )
    Spacer(Modifier.width(1.dp))
    Text(
      text = "+$stars",
      style = MaterialTheme.typography.labelMedium,
      color = MaterialTheme.colorScheme.tertiary,
    )
  }
}
