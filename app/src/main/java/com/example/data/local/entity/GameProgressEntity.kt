package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
  tableName = "game_progress",
  foreignKeys =
    [
      ForeignKey(
        entity = GameLevelEntity::class,
        parentColumns = ["levelId"],
        childColumns = ["levelId"],
        onDelete = ForeignKey.CASCADE,
      )
    ],
  indices = [Index("gameId")],
)
data class GameProgressEntity(
  @PrimaryKey val levelId: String,
  val gameId: String,
  val bestStars: Int = 0,
  val bestScore: Int = 0,
  val bestTimeSec: Int? = null,
  val attempts: Int = 0,
  val completions: Int = 0,
  val lastPlayedAtEpochMs: Long = System.currentTimeMillis(),
)
