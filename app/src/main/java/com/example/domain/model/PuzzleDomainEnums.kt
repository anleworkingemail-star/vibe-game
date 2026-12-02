package com.example.domain.model

import kotlinx.serialization.Serializable

@Serializable
enum class PuzzleCategory(val displayName: String, val shortLabel: String) {
  LOGIC("Logic & Brain", "Logic"),
  MATCHING("Matching", "Match"),
  SORTING_PHYSICS("Sorting & Physics", "Sorting"),
  SPATIAL_SHAPE("Spatial & Shape", "Spatial"),
  WORD("Word Puzzles", "Word"),
  ADVENTURE_MYSTERY("Adventure & Mystery", "Mystery"),
  CREATIVE_EXPERIMENTAL("Creative & Experimental", "Creative"),
}

@Serializable
enum class DifficultyTier(val displayName: String, val sortOrder: Int, val xpMultiplier: Float) {
  BEGINNER("Beginner", 1, 1.0f),
  EASY("Easy", 2, 1.25f),
  NORMAL("Normal", 3, 1.5f),
  HARD("Hard", 4, 2.0f),
  EXPERT("Expert", 5, 2.5f),
  MASTER("Master", 6, 3.0f),
}

@Serializable
enum class GameVisualStyle(val displayName: String) {
  PREMIUM_MODERN("Premium Modern"),
  MINIMALIST("Minimalist"),
  CUTE_COZY("Cute & Cozy"),
  COLORFUL_CASUAL("Colorful Casual"),
  MYSTERY_ADVENTURE("Mystery & Adventure"),
  CREATIVE_ARTISTIC("Creative & Artistic"),
}

@Serializable
enum class SessionStatus {
  IN_PROGRESS,
  PAUSED,
  COMPLETED,
  FAILED,
  ABANDONED,
}

@Serializable
enum class ThemeMode(val displayName: String) {
  SYSTEM("System"),
  LIGHT("Light"),
  DARK("Dark"),
}

@Serializable
enum class AppLanguage(val code: String, val displayName: String) {
  ENGLISH("en", "English"),
  VIETNAMESE("vi", "Tiếng Việt"),
  SPANISH("es", "Español"),
  JAPANESE("ja", "日本語"),
}
