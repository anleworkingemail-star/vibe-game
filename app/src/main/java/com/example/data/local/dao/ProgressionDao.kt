package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.local.entity.GameProgressEntity
import com.example.data.local.entity.GameSessionEntity
import com.example.domain.model.SessionStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressionDao {
  @Query("SELECT * FROM game_progress")
  fun observeAllProgress(): Flow<List<GameProgressEntity>>

  @Query("SELECT * FROM game_progress WHERE gameId = :gameId")
  fun observeGameProgress(gameId: String): Flow<List<GameProgressEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertProgress(progress: GameProgressEntity)

  @Query(
    "SELECT * FROM game_sessions WHERE status IN (:statuses) ORDER BY updatedAtEpochMs DESC LIMIT 10"
  )
  fun observeActiveSessions(
    statuses: List<SessionStatus> = listOf(SessionStatus.IN_PROGRESS, SessionStatus.PAUSED)
  ): Flow<List<GameSessionEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertSession(session: GameSessionEntity)

  @Query("DELETE FROM game_sessions WHERE sessionId = :sessionId")
  suspend fun deleteSession(sessionId: String)
}
