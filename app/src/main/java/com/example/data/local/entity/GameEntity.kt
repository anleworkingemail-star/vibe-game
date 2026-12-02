package com.example.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.domain.model.GameVisualStyle
import com.example.domain.model.PuzzleCategory

@Entity(tableName = "games")
data class GameEntity(
  @PrimaryKey val gameId: String,
  val title: String,
  val category: PuzzleCategory,
  val visualStyle: GameVisualStyle,
  val summary: String,
  val rulesOverview: String,
  val isMvpTarget: Boolean,
  val isPlayable: Boolean,
  val isFeatured: Boolean,
  val isUnlocked: Boolean,
  val sortOrder: Int,
)
