package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.data.local.dao.ChallengeAndAchievementDao
import com.example.data.local.dao.GameCatalogDao
import com.example.data.local.dao.PlayerDao
import com.example.data.local.dao.ProgressionDao
import com.example.data.local.entity.AchievementEntity
import com.example.data.local.entity.DailyChallengeEntity
import com.example.data.local.entity.GameEntity
import com.example.data.local.entity.GameLevelEntity
import com.example.data.local.entity.GameProgressEntity
import com.example.data.local.entity.GameSessionEntity
import com.example.data.local.entity.PlayerAchievementEntity
import com.example.data.local.entity.PlayerEntity
import com.example.data.local.entity.PlayerStatisticsEntity
import com.example.data.local.entity.RewardHistoryEntity

@Database(
  entities =
    [
      PlayerEntity::class,
      GameEntity::class,
      GameLevelEntity::class,
      GameProgressEntity::class,
      GameSessionEntity::class,
      PlayerStatisticsEntity::class,
      AchievementEntity::class,
      PlayerAchievementEntity::class,
      DailyChallengeEntity::class,
      RewardHistoryEntity::class,
    ],
  version = 1,
  exportSchema = false,
)
@TypeConverters(RoomTypeConverters::class)
abstract class PuzzleWorldDatabase : RoomDatabase() {
  abstract fun playerDao(): PlayerDao

  abstract fun gameCatalogDao(): GameCatalogDao

  abstract fun progressionDao(): ProgressionDao

  abstract fun challengeAndAchievementDao(): ChallengeAndAchievementDao

  companion object {
    private const val DATABASE_NAME = "puzzle_world.db"

    @Volatile private var instance: PuzzleWorldDatabase? = null

    fun getInstance(context: Context): PuzzleWorldDatabase =
      instance
        ?: synchronized(this) {
          instance
            ?: Room.databaseBuilder(
                context.applicationContext,
                PuzzleWorldDatabase::class.java,
                DATABASE_NAME,
              )
              .build()
              .also { instance = it }
        }
  }
}
