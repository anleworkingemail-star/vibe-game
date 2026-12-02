package com.example.domain.model

/**
 * Standardized contract that every independent Puzzle World game module implements in Phase 2/3+.
 * Game modules remain decoupled from Compose navigation and Room persistence.
 */
data class GameMetadata(
  val id: String,
  val title: String,
  val category: PuzzleCategory,
  val visualStyle: GameVisualStyle,
  val summary: String,
  val supportedDifficulties: List<DifficultyTier>,
  val isMvpTarget: Boolean = false,
  val isPlayable: Boolean = false,
)

interface GameConfig

interface GameState {
  val moveCount: Int
  val mistakesCount: Int
  val isSolved: Boolean
  val isFailed: Boolean
}

interface GameAction

data class LevelDefinition(
  val levelId: String,
  val gameId: String,
  val levelNumber: Int,
  val difficulty: DifficultyTier,
  val seed: Long,
  val configJson: String,
  val initialStateJson: String,
  val parMoves: Int,
  val parTimeSec: Int,
)

sealed interface ValidationResult {
  data object Valid : ValidationResult

  data class Invalid(val reason: String, val countsAsMistake: Boolean = false) : ValidationResult
}

data class HintResult(
  val available: Boolean,
  val message: String,
  val highlightedCellOrTarget: String? = null,
)

data class GameResult(
  val gameId: String,
  val levelId: String,
  val won: Boolean,
  val score: Int,
  val starsEarned: Int,
  val xpEarned: Int,
  val elapsedSec: Int,
  val mistakes: Int,
  val hintsUsed: Int,
)

interface GameModule<S : GameState, A : GameAction, C : GameConfig> {
  val metadata: GameMetadata

  fun createInitialState(level: LevelDefinition): S

  fun validateAction(state: S, action: A, config: C): ValidationResult

  fun applyAction(state: S, action: A, config: C): S

  fun checkCompletion(state: S): Boolean

  fun generateHint(state: S): HintResult

  fun serializeState(state: S): String

  fun deserializeState(json: String): S
}
