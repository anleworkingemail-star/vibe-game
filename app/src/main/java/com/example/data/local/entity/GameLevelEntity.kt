package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.domain.model.DifficultyTier

@Entity(
  tableName = "game_levels",
  foreignKeys =
    [
      ForeignKey(
        entity = GameEntity::class,
        parentColumns = ["gameId"],
        childColumns = ["gameId"],
        onDelete = ForeignKey.CASCADE,
      )
    ],
  indices = [Index("gameId")],
)
data class GameLevelEntity(
  @PrimaryKey val levelId: String,
  val gameId: String,
  val levelNumber: Int,
  val difficulty: DifficultyTier,
  val seed: Long,
  val configJson: String,
  val initialStateJson: String,
  val parMoves: Int,
  val parTimeSec: Int,
  val isUnlocked: Boolean,
)
