package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.local.entity.PlayerEntity
import com.example.data.local.entity.PlayerStatisticsEntity
import com.example.data.local.entity.RewardHistoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlayerDao {
  @Query("SELECT * FROM players WHERE id = :playerId LIMIT 1")
  fun observePlayer(playerId: String = "local_player"): Flow<PlayerEntity?>

  @Query("SELECT * FROM players WHERE id = :playerId LIMIT 1")
  suspend fun getPlayerOnce(playerId: String = "local_player"): PlayerEntity?

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertPlayer(player: PlayerEntity)

  @Query("SELECT * FROM player_statistics")
  fun observeAllStatistics(): Flow<List<PlayerStatisticsEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertStatistics(stats: PlayerStatisticsEntity)

  @Query("SELECT * FROM reward_history ORDER BY grantedAtEpochMs DESC LIMIT 50")
  fun observeRewardHistory(): Flow<List<RewardHistoryEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun insertReward(reward: RewardHistoryEntity)
}
