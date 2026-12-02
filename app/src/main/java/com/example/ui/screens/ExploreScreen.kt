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
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.designsystem.EmptyStateView
import com.example.core.designsystem.GameCatalogCard
import com.example.core.designsystem.categoryIcon
import com.example.data.local.entity.GameEntity
import com.example.domain.model.PuzzleCategory
import com.example.ui.shell.ShellUiState

@Composable
fun ExploreScreen(
  state: ShellUiState.Ready,
  onSearchQueryChanged: (String) -> Unit,
  onCategorySelected: (PuzzleCategory?) -> Unit,
  onToggleMvpOnly: () -> Unit,
  onInspectGame: (GameEntity) -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier.fillMaxSize().testTag("explore_screen")) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = stringResource(R.string.explore_title),
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
          text = "${state.filteredGames.size} worlds",
          style = MaterialTheme.typography.labelLarge,
          color = MaterialTheme.colorScheme.primary,
        )
      }

      OutlinedTextField(
        value = state.searchQuery,
        onValueChange = onSearchQueryChanged,
        modifier = Modifier.fillMaxWidth().testTag("explore_search_input"),
        placeholder = { Text(stringResource(R.string.explore_search_hint)) },
        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
        trailingIcon = {
          if (state.searchQuery.isNotEmpty()) {
            IconButton(
              onClick = { onSearchQueryChanged("") },
              modifier = Modifier.testTag("explore_search_clear"),
            ) {
              Icon(Icons.Rounded.Clear, contentDescription = "Clear search")
            }
          }
        },
        singleLine = true,
        shape = MaterialTheme.shapes.large,
      )

      LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        item {
          FilterChip(
            selected = state.selectedCategory == null && !state.onlyMvpFilter,
            onClick = {
              onCategorySelected(null)
              if (state.onlyMvpFilter) onToggleMvpOnly()
            },
            label = { Text(stringResource(R.string.explore_filter_all)) },
            modifier = Modifier.testTag("filter_chip_all"),
          )
        }
        item {
          FilterChip(
            selected = state.onlyMvpFilter,
            onClick = onToggleMvpOnly,
            label = { Text(stringResource(R.string.explore_filter_playable)) },
            modifier = Modifier.testTag("filter_chip_mvp"),
          )
        }
        items(PuzzleCategory.entries) { category ->
          FilterChip(
            selected = state.selectedCategory == category,
            onClick = {
              onCategorySelected(if (state.selectedCategory == category) null else category)
            },
            leadingIcon = {
              Icon(
                imageVector = categoryIcon(category),
                contentDescription = null,
              )
            },
            label = { Text(category.shortLabel) },
            modifier = Modifier.testTag("filter_chip_${category.name.lowercase()}"),
          )
        }
      }
    }

    LazyColumn(
      modifier = Modifier.fillMaxSize(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      if (state.filteredGames.isEmpty()) {
        item {
          EmptyStateView(
            icon = Icons.Rounded.SearchOff,
            title = stringResource(R.string.explore_empty_title),
            subtitle = stringResource(R.string.explore_empty_subtitle),
          )
        }
      } else {
        items(state.filteredGames, key = { it.gameId }) { game ->
          GameCatalogCard(game = game, onClick = { onInspectGame(game) })
        }
      }
    }
  }
}
