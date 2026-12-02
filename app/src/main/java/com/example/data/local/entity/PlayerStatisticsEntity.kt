package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
  tableName = "player_statistics",
  foreignKeys =
    [
      ForeignKey(
        entity = GameEntity::class,
        parentColumns = ["gameId"],
        childColumns = ["gameId"],
        onDelete = ForeignKey.CASCADE,
      )
    ],
)
data class PlayerStatisticsEntity(
  @PrimaryKey val gameId: String,
  val gamesStarted: Int = 0,
  val gamesWon: Int = 0,
  val totalPlayTimeSec: Long = 0L,
  val currentWinStreak: Int = 0,
  val bestWinStreak: Int = 0,
  val perfectClears: Int = 0,
)
