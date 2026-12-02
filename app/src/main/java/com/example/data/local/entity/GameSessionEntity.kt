package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.domain.model.SessionStatus

@Entity(
  tableName = "game_sessions",
  foreignKeys =
    [
      ForeignKey(
        entity = GameEntity::class,
        parentColumns = ["gameId"],
        childColumns = ["gameId"],
        onDelete = ForeignKey.CASCADE,
      )
    ],
  indices = [Index("gameId"), Index("status")],
)
data class GameSessionEntity(
  @PrimaryKey val sessionId: String,
  val gameId: String,
  val levelId: String,
  val serializedStateJson: String,
  val elapsedSec: Int = 0,
  val movesCount: Int = 0,
  val mistakesCount: Int = 0,
  val hintsUsed: Int = 0,
  val status: SessionStatus = SessionStatus.IN_PROGRESS,
  val updatedAtEpochMs: Long = System.currentTimeMillis(),
)
