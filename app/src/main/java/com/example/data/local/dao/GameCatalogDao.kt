package com.example.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.local.entity.GameEntity
import com.example.data.local.entity.GameLevelEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GameCatalogDao {
  @Query("SELECT * FROM games ORDER BY sortOrder ASC")
  fun observeAllGames(): Flow<List<GameEntity>>

  @Query("SELECT COUNT(*) FROM games")
  suspend fun getGameCount(): Int

  @Insert(onConflict = OnConflictStrategy.IGNORE)
  suspend fun insertGames(games: List<GameEntity>)

  @Query("SELECT * FROM game_levels WHERE gameId = :gameId ORDER BY levelNumber ASC")
  fun observeLevelsForGame(gameId: String): Flow<List<GameLevelEntity>>

  @Query("SELECT COUNT(*) FROM game_levels")
  suspend fun getLevelCount(): Int

  @Insert(onConflict = OnConflictStrategy.IGNORE)
  suspend fun insertLevels(levels: List<GameLevelEntity>)
}
