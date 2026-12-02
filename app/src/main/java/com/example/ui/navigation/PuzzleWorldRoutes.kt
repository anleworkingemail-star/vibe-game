package com.example.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface PuzzleWorldRoute {
  @Serializable data object Home : PuzzleWorldRoute

  @Serializable data object Explore : PuzzleWorldRoute

  @Serializable data object Challenges : PuzzleWorldRoute

  @Serializable data object Achievements : PuzzleWorldRoute

  @Serializable data object Profile : PuzzleWorldRoute

  @Serializable data object Settings : PuzzleWorldRoute
}
