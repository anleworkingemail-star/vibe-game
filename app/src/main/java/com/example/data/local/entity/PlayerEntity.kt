package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "players")
data class PlayerEntity(
  @PrimaryKey val id: String = "local_player",
  val displayName: String = "Explorer",
  val totalXp: Int = 0,
  val level: Int = 1,
  val totalStars: Int = 0,
  val currentStreak: Int = 0,
  val longestStreak: Int = 0,
  val createdAtEpochMs: Long = System.currentTimeMillis(),
)
