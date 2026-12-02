package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.PuzzleWorldDatabase
import com.example.data.preferences.SettingsDataStore
import com.example.data.repository.PuzzleWorldRepository
import com.example.ui.shell.PuzzleWorldApp
import com.example.ui.shell.PuzzleWorldShellViewModel
import com.example.ui.shell.ShellUiState
import com.example.ui.theme.PuzzleWorldTheme
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class PuzzleWorldShellUiTest {

  @get:Rule val composeTestRule = createComposeRule()

  private lateinit var database: PuzzleWorldDatabase
  private lateinit var viewModel: PuzzleWorldShellViewModel

  @Before
  fun setUp() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    database =
      Room.inMemoryDatabaseBuilder(context, PuzzleWorldDatabase::class.java)
        .allowMainThreadQueries()
        .build()
    val repository = PuzzleWorldRepository(database, SettingsDataStore(context))
    viewModel = PuzzleWorldShellViewModel(repository)

    composeTestRule.setContent {
      val uiState = viewModel.uiState.collectAsStateWithLifecycle().value
      val settings = (uiState as? ShellUiState.Ready)?.settings
      PuzzleWorldTheme(
        themeMode = settings?.themeMode ?: com.example.domain.model.ThemeMode.DARK,
        reducedMotion = settings?.reducedMotion ?: false,
        highContrast = settings?.highContrast ?: false,
      ) {
        PuzzleWorldApp(uiState = uiState, viewModel = viewModel)
      }
    }

    composeTestRule.waitUntil(timeoutMillis = 5_000) {
      composeTestRule.onAllNodesWithTag("home_screen").fetchSemanticsNodes().isNotEmpty()
    }
    composeTestRule.waitForIdle()
  }

  @After
  fun tearDown() {
    database.close()
  }

  @Test
  fun `navigate across all six shell sections and inspect sudoku module`() {
    composeTestRule.onNodeWithTag("home_screen").assertIsDisplayed()

    composeTestRule.onNodeWithTag("nav_explore").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("explore_screen").assertIsDisplayed()

    composeTestRule.onNodeWithTag("explore_search_input").performTextInput("Sudoku")
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("game_card_sudoku").assertIsDisplayed().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("Core Rules").assertIsDisplayed()
    composeTestRule.onNodeWithTag("dialog_close_button").performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("nav_challenges").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("challenges_screen").assertIsDisplayed()

    composeTestRule.onNodeWithTag("nav_achievements").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("achievements_screen").assertIsDisplayed()

    composeTestRule.onNodeWithTag("nav_profile").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("profile_screen").assertIsDisplayed()

    composeTestRule.onNodeWithTag("nav_settings").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("settings_screen").assertIsDisplayed()
  }
}
