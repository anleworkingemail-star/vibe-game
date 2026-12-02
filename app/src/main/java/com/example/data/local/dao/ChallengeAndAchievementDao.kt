package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.local.entity.AchievementEntity
import com.example.data.local.entity.DailyChallengeEntity
import com.example.data.local.entity.PlayerAchievementEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ChallengeAndAchievementDao {
  @Query("SELECT * FROM achievements ORDER BY sortOrder ASC")
  fun observeAchievements(): Flow<List<AchievementEntity>>

  @Query("SELECT * FROM player_achievements")
  fun observePlayerAchievements(): Flow<List<PlayerAchievementEntity>>

  @Insert(onConflict = OnConflictStrategy.IGNORE)
  suspend fun insertAchievements(achievements: List<AchievementEntity>)

  @Insert(onConflict = OnConflictStrategy.IGNORE)
  suspend fun insertPlayerAchievements(playerAchievements: List<PlayerAchievementEntity>)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertPlayerAchievement(playerAchievement: PlayerAchievementEntity)

  @Query("SELECT * FROM daily_challenges ORDER BY isWeeklyEvent ASC, difficulty ASC")
  fun observeChallenges(): Flow<List<DailyChallengeEntity>>

  @Query("SELECT COUNT(*) FROM daily_challenges")
  suspend fun getChallengeCount(): Int

  @Insert(onConflict = OnConflictStrategy.IGNORE)
  suspend fun insertChallenges(challenges: List<DailyChallengeEntity>)

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertChallenge(challenge: DailyChallengeEntity)
}
