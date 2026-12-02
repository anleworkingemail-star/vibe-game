package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
  tableName = "player_achievements",
  foreignKeys =
    [
      ForeignKey(
        entity = AchievementEntity::class,
        parentColumns = ["achievementId"],
        childColumns = ["achievementId"],
        onDelete = ForeignKey.CASCADE,
      )
    ],
)
data class PlayerAchievementEntity(
  @PrimaryKey val achievementId: String,
  val currentValue: Int = 0,
  val isUnlocked: Boolean = false,
  val unlockedAtEpochMs: Long? = null,
)
