package com.example.ui.shell

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.entity.DailyChallengeEntity
import com.example.data.local.entity.GameEntity
import com.example.data.local.entity.GameLevelEntity
import com.example.data.local.entity.PlayerEntity
import com.example.data.local.entity.PlayerStatisticsEntity
import com.example.data.local.entity.RewardHistoryEntity
import com.example.data.preferences.AppSettings
import com.example.data.repository.AchievementDisplayItem
import com.example.data.repository.ActiveSessionDisplayItem
import com.example.data.repository.PuzzleWorldRepository
import com.example.domain.model.AppLanguage
import com.example.domain.model.PuzzleCategory
import com.example.domain.model.ThemeMode
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface ShellUiState {
  data object Loading : ShellUiState

  data class Ready(
    val player: PlayerEntity,
    val games: List<GameEntity>,
    val filteredGames: List<GameEntity>,
    val activeSessions: List<ActiveSessionDisplayItem>,
    val challenges: List<DailyChallengeEntity>,
    val achievements: List<AchievementDisplayItem>,
    val statistics: List<PlayerStatisticsEntity>,
    val rewardHistory: List<RewardHistoryEntity>,
    val settings: AppSettings,
    val searchQuery: String,
    val selectedCategory: PuzzleCategory?,
    val onlyMvpFilter: Boolean,
    val inspectedGame: GameEntity?,
    val inspectedLevels: List<GameLevelEntity>,
  ) : ShellUiState
}

private data class FilterState(
  val query: String = "",
  val category: PuzzleCategory? = null,
  val onlyMvp: Boolean = false,
)

class PuzzleWorldShellViewModel(private val repository: PuzzleWorldRepository) : ViewModel() {

  private val filterState = MutableStateFlow(FilterState())
  private val inspectedGameFlow = MutableStateFlow<GameEntity?>(null)

  @OptIn(ExperimentalCoroutinesApi::class)
  private val inspectedLevelsFlow =
    inspectedGameFlow.flatMapLatest { game ->
      if (game == null) flowOf(emptyList()) else repository.observeLevelsForGame(game.gameId)
    }

  init {
    viewModelScope.launch { repository.ensureSeeded() }
  }

  private val coreDataFlow =
    combine(
      repository.playerFlow,
      repository.gamesFlow,
      repository.activeSessionsFlow,
      repository.challengesFlow,
      repository.achievementsFlow,
    ) { player, games, sessions, challenges, achievements ->
      CoreSnapshot(player, games, sessions, challenges, achievements)
    }

  private val secondaryDataFlow =
    combine(
      repository.statisticsFlow,
      repository.rewardHistoryFlow,
      repository.settingsFlow,
      filterState,
      inspectedGameFlow,
      inspectedLevelsFlow,
    ) { values ->
      @Suppress("UNCHECKED_CAST")
      SecondarySnapshot(
        statistics = values[0] as List<PlayerStatisticsEntity>,
        rewardHistory = values[1] as List<RewardHistoryEntity>,
        settings = values[2] as AppSettings,
        filter = values[3] as FilterState,
        inspectedGame = values[4] as GameEntity?,
        inspectedLevels = values[5] as List<GameLevelEntity>,
      )
    }

  val uiState: StateFlow<ShellUiState> =
    combine(coreDataFlow, secondaryDataFlow) { core, secondary ->
        val player = core.player ?: PlayerEntity()
        val query = secondary.filter.query.trim().lowercase()
        val filtered =
          core.games.filter { game ->
            val matchesCategory =
              secondary.filter.category == null || game.category == secondary.filter.category
            val matchesMvp = !secondary.filter.onlyMvp || game.isMvpTarget
            val matchesQuery =
              query.isEmpty() ||
                game.title.lowercase().contains(query) ||
                game.summary.lowercase().contains(query) ||
                game.category.displayName.lowercase().contains(query)
            matchesCategory && matchesMvp && matchesQuery
          }
        ShellUiState.Ready(
          player = player,
          games = core.games,
          filteredGames = filtered,
          activeSessions = core.sessions,
          challenges = core.challenges,
          achievements = core.achievements,
          statistics = secondary.statistics,
          rewardHistory = secondary.rewardHistory,
          settings = secondary.settings,
          searchQuery = secondary.filter.query,
          selectedCategory = secondary.filter.category,
          onlyMvpFilter = secondary.filter.onlyMvp,
          inspectedGame = secondary.inspectedGame,
          inspectedLevels = secondary.inspectedLevels,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ShellUiState.Loading,
      )

  fun onSearchQueryChanged(query: String) {
    filterState.value = filterState.value.copy(query = query)
  }

  fun onCategorySelected(category: PuzzleCategory?) {
    filterState.value = filterState.value.copy(category = category)
  }

  fun onToggleMvpOnly() {
    filterState.value = filterState.value.copy(onlyMvp = !filterState.value.onlyMvp)
  }

  fun inspectGame(game: GameEntity) {
    inspectedGameFlow.value = game
  }

  fun inspectGameById(gameId: String) {
    val current = (uiState.value as? ShellUiState.Ready)?.games?.firstOrNull { it.gameId == gameId }
    if (current != null) inspectedGameFlow.value = current
  }

  fun dismissInspectedGame() {
    inspectedGameFlow.value = null
  }

  fun setSoundEnabled(enabled: Boolean) {
    viewModelScope.launch { repository.setSoundEnabled(enabled) }
  }

  fun setMusicEnabled(enabled: Boolean) {
    viewModelScope.launch { repository.setMusicEnabled(enabled) }
  }

  fun setHapticsEnabled(enabled: Boolean) {
    viewModelScope.launch { repository.setHapticsEnabled(enabled) }
  }

  fun setThemeMode(mode: ThemeMode) {
    viewModelScope.launch { repository.setThemeMode(mode) }
  }

  fun setReducedMotion(enabled: Boolean) {
    viewModelScope.launch { repository.setReducedMotion(enabled) }
  }

  fun setHighContrast(enabled: Boolean) {
    viewModelScope.launch { repository.setHighContrast(enabled) }
  }

  fun setLanguage(language: AppLanguage) {
    viewModelScope.launch { repository.setLanguage(language) }
  }

  private data class CoreSnapshot(
    val player: PlayerEntity?,
    val games: List<GameEntity>,
    val sessions: List<ActiveSessionDisplayItem>,
    val challenges: List<DailyChallengeEntity>,
    val achievements: List<AchievementDisplayItem>,
  )

  private data class SecondarySnapshot(
    val statistics: List<PlayerStatisticsEntity>,
    val rewardHistory: List<RewardHistoryEntity>,
    val settings: AppSettings,
    val filter: FilterState,
    val inspectedGame: GameEntity?,
    val inspectedLevels: List<GameLevelEntity>,
  )

  class Factory(private val repository: PuzzleWorldRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
      PuzzleWorldShellViewModel(repository) as T
  }
}
