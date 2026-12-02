package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.domain.model.DifficultyTier

@Entity(
  tableName = "daily_challenges",
  foreignKeys =
    [
      ForeignKey(
        entity = GameEntity::class,
        parentColumns = ["gameId"],
        childColumns = ["gameId"],
        onDelete = ForeignKey.CASCADE,
      )
    ],
  indices = [Index("dateIso"), Index("gameId")],
)
data class DailyChallengeEntity(
  @PrimaryKey val challengeId: String,
  val dateIso: String,
  val title: String,
  val subtitle: String,
  val gameId: String,
  val difficulty: DifficultyTier,
  val seed: Long,
  val rewardStars: Int,
  val rewardXp: Int,
  val isWeeklyEvent: Boolean = false,
  val isCompleted: Boolean = false,
  val completedAtEpochMs: Long? = null,
)
