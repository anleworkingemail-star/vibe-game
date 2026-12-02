package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.domain.model.PuzzleCategory

@Entity(tableName = "achievements")
data class AchievementEntity(
  @PrimaryKey val achievementId: String,
  val title: String,
  val description: String,
  val category: PuzzleCategory?,
  val targetValue: Int,
  val rewardXp: Int,
  val rewardStars: Int,
  val badgeIconKey: String,
  val sortOrder: Int,
)
