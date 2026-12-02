package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reward_history")
data class RewardHistoryEntity(
  @PrimaryKey val rewardId: String,
  val sourceType: String,
  val sourceId: String,
  val title: String,
  val xpDelta: Int,
  val starsDelta: Int,
  val grantedAtEpochMs: Long = System.currentTimeMillis(),
)
