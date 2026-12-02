package com.example.data.local

import androidx.room.TypeConverter
import com.example.domain.model.DifficultyTier
import com.example.domain.model.GameVisualStyle
import com.example.domain.model.PuzzleCategory
import com.example.domain.model.SessionStatus

class RoomTypeConverters {
  @TypeConverter
  fun fromPuzzleCategory(value: PuzzleCategory): String = value.name

  @TypeConverter
  fun toPuzzleCategory(value: String): PuzzleCategory = PuzzleCategory.valueOf(value)

  @TypeConverter
  fun fromDifficultyTier(value: DifficultyTier): String = value.name

  @TypeConverter
  fun toDifficultyTier(value: String): DifficultyTier = DifficultyTier.valueOf(value)

  @TypeConverter
  fun fromGameVisualStyle(value: GameVisualStyle): String = value.name

  @TypeConverter
  fun toGameVisualStyle(value: String): GameVisualStyle = GameVisualStyle.valueOf(value)

  @TypeConverter
  fun fromSessionStatus(value: SessionStatus): String = value.name

  @TypeConverter
  fun toSessionStatus(value: String): SessionStatus = SessionStatus.valueOf(value)
}
