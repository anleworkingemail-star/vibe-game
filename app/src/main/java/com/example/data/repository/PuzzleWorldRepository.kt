package com.example.data.repository

import com.example.data.local.PuzzleWorldDatabase
import com.example.data.local.PuzzleWorldDatabaseSeeder
import com.example.data.local.entity.AchievementEntity
import com.example.data.local.entity.DailyChallengeEntity
import com.example.data.local.entity.GameEntity
import com.example.data.local.entity.GameLevelEntity
import com.example.data.local.entity.GameSessionEntity
import com.example.data.local.entity.PlayerAchievementEntity
import com.example.data.local.entity.PlayerEntity
import com.example.data.local.entity.PlayerStatisticsEntity
import com.example.data.local.entity.RewardHistoryEntity
import com.example.data.preferences.AppSettings
import com.example.data.preferences.SettingsDataStore
import com.example.domain.model.AppLanguage
import com.example.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

data class AchievementDisplayItem(
  val achievement: AchievementEntity,
  val progress: PlayerAchievementEntity,
) {
  val fraction: Float
    get() =
      if (achievement.targetValue <= 0) 0f
      else (progress.currentValue.toFloat() / achievement.targetValue).coerceIn(0f, 1f)
}

data class ActiveSessionDisplayItem(
  val session: GameSessionEntity,
  val gameTitle: String,
)

class PuzzleWorldRepository(
  private val database: PuzzleWorldDatabase,
  private val settingsDataStore: SettingsDataStore,
) {
  private val seedMutex = Mutex()
  private var seeded = false

  private val playerDao = database.playerDao()
  private val catalogDao = database.gameCatalogDao()
  private val progressionDao = database.progressionDao()
  private val challengeDao = database.challengeAndAchievementDao()

  suspend fun ensureSeeded() {
    if (seeded) return
    seedMutex.withLock {
      if (!seeded) {
        PuzzleWorldDatabaseSeeder.seedIfNeeded(database)
        seeded = true
      }
    }
  }

  val playerFlow: Flow<PlayerEntity?> = playerDao.observePlayer()

  val gamesFlow: Flow<List<GameEntity>> = catalogDao.observeAllGames()

  val statisticsFlow: Flow<List<PlayerStatisticsEntity>> = playerDao.observeAllStatistics()

  val rewardHistoryFlow: Flow<List<RewardHistoryEntity>> = playerDao.observeRewardHistory()

  val challengesFlow: Flow<List<DailyChallengeEntity>> = challengeDao.observeChallenges()

  val settingsFlow: Flow<AppSettings> = settingsDataStore.settingsFlow

  val achievementsFlow: Flow<List<AchievementDisplayItem>> =
    combine(challengeDao.observeAchievements(), challengeDao.observePlayerAchievements()) {
      achievements,
      progressList ->
      val progressById = progressList.associateBy { it.achievementId }
      achievements.map { item ->
        AchievementDisplayItem(
          achievement = item,
          progress = progressById[item.achievementId] ?: PlayerAchievementEntity(item.achievementId),
        )
      }
    }

  val activeSessionsFlow: Flow<List<ActiveSessionDisplayItem>> =
    combine(progressionDao.observeActiveSessions(), catalogDao.observeAllGames()) { sessions, games
      ->
      val titlesById = games.associateBy({ it.gameId }, { it.title })
      sessions.map { session ->
        ActiveSessionDisplayItem(
          session = session,
          gameTitle = titlesById[session.gameId] ?: session.gameId,
        )
      }
    }

  fun observeLevelsForGame(gameId: String): Flow<List<GameLevelEntity>> =
    catalogDao.observeLevelsForGame(gameId)

  suspend fun setSoundEnabled(enabled: Boolean) = settingsDataStore.setSoundEnabled(enabled)

  suspend fun setMusicEnabled(enabled: Boolean) = settingsDataStore.setMusicEnabled(enabled)

  suspend fun setHapticsEnabled(enabled: Boolean) = settingsDataStore.setHapticsEnabled(enabled)

  suspend fun setThemeMode(mode: ThemeMode) = settingsDataStore.setThemeMode(mode)

  suspend fun setReducedMotion(enabled: Boolean) = settingsDataStore.setReducedMotion(enabled)

  suspend fun setHighContrast(enabled: Boolean) = settingsDataStore.setHighContrast(enabled)

  suspend fun setLanguage(language: AppLanguage) = settingsDataStore.setLanguage(language)
}
