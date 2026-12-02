package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.PuzzleWorldDatabase
import com.example.data.local.PuzzleWorldDatabaseSeeder
import com.example.data.preferences.SettingsDataStore
import com.example.data.repository.PuzzleWorldRepository
import com.example.domain.model.AppLanguage
import com.example.domain.model.PuzzleCategory
import com.example.domain.model.ThemeMode
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class PuzzleWorldDatabaseTest {

  private lateinit var context: Context
  private lateinit var database: PuzzleWorldDatabase
  private lateinit var settingsDataStore: SettingsDataStore
  private lateinit var repository: PuzzleWorldRepository

  @Before
  fun setUp() {
    context = ApplicationProvider.getApplicationContext()
    database =
      Room.inMemoryDatabaseBuilder(context, PuzzleWorldDatabase::class.java)
        .allowMainThreadQueries()
        .build()
    settingsDataStore = SettingsDataStore(context)
    repository = PuzzleWorldRepository(database, settingsDataStore)
  }

  @After
  fun tearDown() {
    database.close()
  }

  @Test
  fun `seeder populates all seven categories and three MVP targets idempotently`() = runTest {
    repository.ensureSeeded()
    repository.ensureSeeded()

    val player = repository.playerFlow.first()
    assertNotNull(player)
    assertEquals("Explorer", player?.displayName)

    val games = repository.gamesFlow.first()
    val categories = games.map { it.category }.toSet()
    assertEquals(PuzzleCategory.entries.toSet(), categories)

    val mvpGames = games.filter { it.isMvpTarget }.map { it.gameId }.toSet()
    assertEquals(setOf("sudoku", "water_sort", "block_puzzle"), mvpGames)

    val sudokuLevels = repository.observeLevelsForGame("sudoku").first()
    assertEquals(6, sudokuLevels.size)
    assertTrue(sudokuLevels.first().isUnlocked)
    assertFalse(sudokuLevels.last().isUnlocked)

    val achievements = repository.achievementsFlow.first()
    assertEquals(10, achievements.size)

    val challenges = repository.challengesFlow.first()
    assertEquals(3, challenges.size)
  }

  @Test
  fun `settings data store persists theme accessibility and audio toggles`() = runTest {
    repository.setSoundEnabled(false)
    repository.setMusicEnabled(true)
    repository.setHapticsEnabled(false)
    repository.setThemeMode(ThemeMode.LIGHT)
    repository.setReducedMotion(true)
    repository.setHighContrast(true)
    repository.setLanguage(AppLanguage.VIETNAMESE)

    val settings = repository.settingsFlow.first()
    assertFalse(settings.soundEnabled)
    assertTrue(settings.musicEnabled)
    assertFalse(settings.hapticsEnabled)
    assertEquals(ThemeMode.LIGHT, settings.themeMode)
    assertTrue(settings.reducedMotion)
    assertTrue(settings.highContrast)
    assertEquals(AppLanguage.VIETNAMESE, settings.language)
  }

  @Test
  fun `initialGames helper keeps unique ids and sort orders`() {
    val games = PuzzleWorldDatabaseSeeder.initialGames()
    assertEquals(games.size, games.map { it.gameId }.toSet().size)
    assertEquals(games.size, games.map { it.sortOrder }.toSet().size)
  }
}
