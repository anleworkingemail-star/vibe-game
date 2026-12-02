package com.example.data.local

import androidx.room.withTransaction
import com.example.data.local.entity.AchievementEntity
import com.example.data.local.entity.DailyChallengeEntity
import com.example.data.local.entity.GameEntity
import com.example.data.local.entity.GameLevelEntity
import com.example.data.local.entity.PlayerAchievementEntity
import com.example.data.local.entity.PlayerEntity
import com.example.domain.model.DifficultyTier
import com.example.domain.model.GameVisualStyle
import com.example.domain.model.PuzzleCategory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object PuzzleWorldDatabaseSeeder {
  suspend fun seedIfNeeded(database: PuzzleWorldDatabase) {
    database.withTransaction {
      val playerDao = database.playerDao()
      val catalogDao = database.gameCatalogDao()
      val challengeDao = database.challengeAndAchievementDao()

      if (playerDao.getPlayerOnce() == null) {
        playerDao.upsertPlayer(PlayerEntity())
      }

      if (catalogDao.getGameCount() == 0) {
        catalogDao.insertGames(initialGames())
      }

      if (catalogDao.getLevelCount() == 0) {
        catalogDao.insertLevels(initialMvpLevels())
      }

      val achievements = initialAchievements()
      challengeDao.insertAchievements(achievements)
      challengeDao.insertPlayerAchievements(
        achievements.map { PlayerAchievementEntity(achievementId = it.achievementId) }
      )

      if (challengeDao.getChallengeCount() == 0) {
        challengeDao.insertChallenges(initialChallenges())
      }
    }
  }

  private fun todayIso(): String =
    SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

  fun initialGames(): List<GameEntity> {
    var order = 1
    fun game(
      id: String,
      title: String,
      category: PuzzleCategory,
      style: GameVisualStyle,
      summary: String,
      rules: String,
      mvp: Boolean = false,
      featured: Boolean = false,
    ) =
      GameEntity(
        gameId = id,
        title = title,
        category = category,
        visualStyle = style,
        summary = summary,
        rulesOverview = rules,
        isMvpTarget = mvp,
        isPlayable = false, // Flips to true in Phase 3 as each module launches
        isFeatured = featured,
        isUnlocked = mvp,
        sortOrder = order++,
      )

    return listOf(
      // 3.1 Logic & Brain Puzzles
      game(
        id = "sudoku",
        title = "Sudoku",
        category = PuzzleCategory.LOGIC,
        style = GameVisualStyle.PREMIUM_MODERN,
        summary = "Classic 9x9 number deduction with smart notes, mistake tracking, and logical hints.",
        rules = "Fill every row, column, and 3x3 subgrid with digits 1–9 without repeating any number.",
        mvp = true,
        featured = true,
      ),
      game(
        id = "nonogram",
        title = "Nonogram",
        category = PuzzleCategory.LOGIC,
        style = GameVisualStyle.MINIMALIST,
        summary = "Reveal hidden pixel art using numeric row and column clues.",
        rules = "Use the clue sequences along each edge to shade exact cell runs and mark empty squares.",
      ),
      game(
        id = "minesweeper",
        title = "Minesweeper",
        category = PuzzleCategory.LOGIC,
        style = GameVisualStyle.MINIMALIST,
        summary = "Deduce mine locations cleanly without guessing.",
        rules = "Numbers indicate adjacent hazards. Flag every mine and uncover all safe tiles.",
      ),
      game(
        id = "binary_puzzle",
        title = "Binary Puzzle",
        category = PuzzleCategory.LOGIC,
        style = GameVisualStyle.MINIMALIST,
        summary = "Balance 0s and 1s across symmetrical logic grids.",
        rules = "No more than two identical digits adjacent; equal counts per row and column.",
      ),
      game(
        id = "mastermind",
        title = "Mastermind",
        category = PuzzleCategory.LOGIC,
        style = GameVisualStyle.PREMIUM_MODERN,
        summary = "Crack secret color or peg codes using deductive feedback.",
        rules = "Exact and partial match pegs narrow down the hidden sequence in limited turns.",
      ),
      game(
        id = "logic_grid",
        title = "Logic Grid",
        category = PuzzleCategory.LOGIC,
        style = GameVisualStyle.PREMIUM_MODERN,
        summary = "Cross-reference clues to solve multi-attribute mysteries.",
        rules = "Eliminate impossible pairings in the matrix until every clue aligns.",
      ),
      game(
        id = "kakuro",
        title = "Kakuro",
        category = PuzzleCategory.LOGIC,
        style = GameVisualStyle.MINIMALIST,
        summary = "Crossword-meets-math number sums.",
        rules = "Fill white cells with 1–9 so each run matches its sum clue with unique digits.",
      ),
      game(
        id = "kenken",
        title = "KenKen",
        category = PuzzleCategory.LOGIC,
        style = GameVisualStyle.PREMIUM_MODERN,
        summary = "Arithmetic cages combined with Latin-square uniqueness.",
        rules = "Satisfy each bold cage's target operation while keeping rows and columns unique.",
      ),

      // 3.2 Matching Puzzles
      game(
        id = "match_3",
        title = "Match-3",
        category = PuzzleCategory.MATCHING,
        style = GameVisualStyle.COLORFUL_CASUAL,
        summary = "Swap luminous gems for cascades and strategic combos.",
        rules = "Align 3 or more matching tiles to clear objectives within your move budget.",
      ),
      game(
        id = "mahjong_solitaire",
        title = "Mahjong Solitaire",
        category = PuzzleCategory.MATCHING,
        style = GameVisualStyle.CUTE_COZY,
        summary = "Clear layered tile monuments by pairing free matching symbols.",
        rules = "Select identical unblocked tiles with at least one open left or right edge.",
      ),
      game(
        id = "triple_match",
        title = "Triple Match",
        category = PuzzleCategory.MATCHING,
        style = GameVisualStyle.COLORFUL_CASUAL,
        summary = "Collect sets of three before your holding tray overflows.",
        rules = "Tap uncovered tiles into the 7-slot tray to fuse matching triplets.",
      ),
      game(
        id = "connect_dots",
        title = "Connect the Dots",
        category = PuzzleCategory.MATCHING,
        style = GameVisualStyle.MINIMALIST,
        summary = "Route non-crossing paths between matching color nodes.",
        rules = "Pair every colored endpoint while filling the entire grid cleanly.",
      ),

      // 3.3 Sorting & Physics Puzzles
      game(
        id = "water_sort",
        title = "Water Sort",
        category = PuzzleCategory.SORTING_PHYSICS,
        style = GameVisualStyle.COLORFUL_CASUAL,
        summary = "Pour vibrant layered liquids until every glass vial holds a single pure hue.",
        rules = "Pour only onto matching top colors or empty vials with sufficient remaining capacity.",
        mvp = true,
        featured = true,
      ),
      game(
        id = "ball_sort",
        title = "Ball Sort",
        category = PuzzleCategory.SORTING_PHYSICS,
        style = GameVisualStyle.CUTE_COZY,
        summary = "Group tactile spheres into matching tubes with clean undo steps.",
        rules = "Move one top sphere at a time onto a matching color or empty tube.",
      ),
      game(
        id = "rope_puzzle",
        title = "Rope Puzzle",
        category = PuzzleCategory.SORTING_PHYSICS,
        style = GameVisualStyle.COLORFUL_CASUAL,
        summary = "Untangle tensioned cords and route anchors cleanly.",
        rules = "Reposition pins so no ropes intersect.",
      ),
      game(
        id = "gravity_puzzle",
        title = "Gravity Puzzle",
        category = PuzzleCategory.SORTING_PHYSICS,
        style = GameVisualStyle.PREMIUM_MODERN,
        summary = "Rotate gravity vectors to guide cores into goal chambers.",
        rules = "Shift tilt direction strategically using obstacles to stop momentum.",
      ),

      // 3.4 Spatial & Shape Puzzles
      game(
        id = "block_puzzle",
        title = "Block Puzzle",
        category = PuzzleCategory.SPATIAL_SHAPE,
        style = GameVisualStyle.PREMIUM_MODERN,
        summary = "Drag polyomino blocks onto the 10x10 board and clear full lines for multi-line combos.",
        rules = "Place all offered shapes without overlap. Complete full rows or columns to clear space.",
        mvp = true,
        featured = true,
      ),
      game(
        id = "tangram",
        title = "Tangram",
        category = PuzzleCategory.SPATIAL_SHAPE,
        style = GameVisualStyle.CREATIVE_ARTISTIC,
        summary = "Assemble seven classic geometric tans into crisp silhouettes.",
        rules = "Rotate and snap every polygon into the target outline without overlap.",
      ),
      game(
        id = "sliding_puzzle",
        title = "Sliding Puzzle",
        category = PuzzleCategory.SPATIAL_SHAPE,
        style = GameVisualStyle.MINIMALIST,
        summary = "Order numbered or illustrated tiles with minimum slide moves.",
        rules = "Slide adjacent tiles into the empty slot until the sequence aligns.",
      ),
      game(
        id = "pipe_connection",
        title = "Pipe Connection",
        category = PuzzleCategory.SPATIAL_SHAPE,
        style = GameVisualStyle.PREMIUM_MODERN,
        summary = "Rotate conduit segments to establish continuous flow.",
        rules = "Connect source to target valves with zero open leaks.",
      ),
      game(
        id = "jigsaw",
        title = "Jigsaw Puzzle",
        category = PuzzleCategory.SPATIAL_SHAPE,
        style = GameVisualStyle.CUTE_COZY,
        summary = "Piece together curated illustrated worlds at your own pace.",
        rules = "Snap interlocking edge and interior pieces into cohesive scenes.",
      ),

      // 3.5 Word Puzzles
      game(
        id = "word_search",
        title = "Word Search",
        category = PuzzleCategory.WORD,
        style = GameVisualStyle.CUTE_COZY,
        summary = "Swipe hidden themed vocabulary across letter matrices.",
        rules = "Trace horizontal, vertical, and diagonal words from the clue list.",
      ),
      game(
        id = "word_connect",
        title = "Word Connect",
        category = PuzzleCategory.WORD,
        style = GameVisualStyle.CUTE_COZY,
        summary = "Link circular letter wheels into interlocking crosswords.",
        rules = "Swipe letter sequences to discover target words and bonus vocabulary.",
      ),
      game(
        id = "anagram",
        title = "Anagram",
        category = PuzzleCategory.WORD,
        style = GameVisualStyle.MINIMALIST,
        summary = "Unscramble letter sets against clean logical hints.",
        rules = "Rearrange all given letters into valid dictionary solutions.",
      ),
      game(
        id = "word_guessing",
        title = "Word Guessing",
        category = PuzzleCategory.WORD,
        style = GameVisualStyle.PREMIUM_MODERN,
        summary = "Deduce the secret 5-letter word in six sharp attempts.",
        rules = "Use exact and misplaced letter highlights to converge on the answer.",
      ),

      // 3.6 Adventure & Mystery Puzzles
      game(
        id = "escape_room",
        title = "Escape Room",
        category = PuzzleCategory.ADVENTURE_MYSTERY,
        style = GameVisualStyle.MYSTERY_ADVENTURE,
        summary = "Inspect atmospheric chambers, combine items, and unlock secrets.",
        rules = "Examine objects closely and solve multi-step environmental locks.",
      ),
      game(
        id = "hidden_objects",
        title = "Hidden Objects",
        category = PuzzleCategory.ADVENTURE_MYSTERY,
        style = GameVisualStyle.MYSTERY_ADVENTURE,
        summary = "Spot cleverly concealed artifacts inside rich scenes.",
        rules = "Find every item on your investigation list using zoom and clues.",
      ),
      game(
        id = "clue_investigation",
        title = "Clue Investigation",
        category = PuzzleCategory.ADVENTURE_MYSTERY,
        style = GameVisualStyle.MYSTERY_ADVENTURE,
        summary = "Piece together witness statements and forensic evidence.",
        rules = "Match contradictions and identify the true timeline.",
      ),

      // 3.7 Creative & Experimental Puzzles
      game(
        id = "draw_to_solve",
        title = "Draw to Solve",
        category = PuzzleCategory.CREATIVE_EXPERIMENTAL,
        style = GameVisualStyle.CREATIVE_ARTISTIC,
        summary = "Sketch bridges and shields that interact with live physics.",
        rules = "Draw continuous strokes to protect or guide targets to safety.",
      ),
      game(
        id = "pattern_recognition",
        title = "Pattern Recognition",
        category = PuzzleCategory.CREATIVE_EXPERIMENTAL,
        style = GameVisualStyle.CREATIVE_ARTISTIC,
        summary = "Identify visual transformations across abstract motifs.",
        rules = "Select the missing geometric figure that completes the rule.",
      ),
      game(
        id = "sequence_puzzle",
        title = "Sequence Puzzle",
        category = PuzzleCategory.CREATIVE_EXPERIMENTAL,
        style = GameVisualStyle.MINIMALIST,
        summary = "Decode rhythmic, chromatic, and numerical progressions.",
        rules = "Predict the next states in evolving multi-rule sequences.",
      ),
    )
  }

  private fun initialMvpLevels(): List<GameLevelEntity> {
    val difficulties =
      listOf(
        DifficultyTier.BEGINNER,
        DifficultyTier.EASY,
        DifficultyTier.NORMAL,
        DifficultyTier.HARD,
        DifficultyTier.EXPERT,
        DifficultyTier.MASTER,
      )
    val levels = mutableListOf<GameLevelEntity>()
    listOf("sudoku", "water_sort", "block_puzzle").forEachIndexed { gameIndex, gameId ->
      difficulties.forEachIndexed { diffIndex, diff ->
        val num = diffIndex + 1
        levels.add(
          GameLevelEntity(
            levelId = "${gameId}_lvl_$num",
            gameId = gameId,
            levelNumber = num,
            difficulty = diff,
            seed = 10_000L * (gameIndex + 1) + num * 137L,
            configJson = """{"difficulty":"${diff.name}","tier":$num}""",
            initialStateJson = "{}",
            parMoves = 20 + num * 10,
            parTimeSec = 90 + num * 45,
            isUnlocked = num == 1,
          )
        )
      }
    }
    return levels
  }

  private fun initialAchievements(): List<AchievementEntity> =
    listOf(
      AchievementEntity(
        achievementId = "first_steps",
        title = "First Spark",
        description = "Complete your very first puzzle in any world.",
        category = null,
        targetValue = 1,
        rewardXp = 100,
        rewardStars = 2,
        badgeIconKey = "bolt",
        sortOrder = 1,
      ),
      AchievementEntity(
        achievementId = "star_collector_15",
        title = "Constellation Seeker",
        description = "Earn 15 Stars across Puzzle World levels.",
        category = null,
        targetValue = 15,
        rewardXp = 250,
        rewardStars = 3,
        badgeIconKey = "star",
        sortOrder = 2,
      ),
      AchievementEntity(
        achievementId = "streak_7",
        title = "Weekly Habit",
        description = "Maintain a 7-day puzzle streak.",
        category = null,
        targetValue = 7,
        rewardXp = 400,
        rewardStars = 5,
        badgeIconKey = "flame",
        sortOrder = 3,
      ),
      AchievementEntity(
        achievementId = "sudoku_purist",
        title = "Pure Deduction",
        description = "Solve 5 Sudoku grids with zero mistakes.",
        category = PuzzleCategory.LOGIC,
        targetValue = 5,
        rewardXp = 300,
        rewardStars = 3,
        badgeIconKey = "grid",
        sortOrder = 4,
      ),
      AchievementEntity(
        achievementId = "water_alchemist",
        title = "Liquid Harmony",
        description = "Complete 10 Water Sort levels without using Undo.",
        category = PuzzleCategory.SORTING_PHYSICS,
        targetValue = 10,
        rewardXp = 300,
        rewardStars = 3,
        badgeIconKey = "water",
        sortOrder = 5,
      ),
      AchievementEntity(
        achievementId = "block_architect",
        title = "Line Architect",
        description = "Clear 50 lines in Block Puzzle.",
        category = PuzzleCategory.SPATIAL_SHAPE,
        targetValue = 50,
        rewardXp = 350,
        rewardStars = 4,
        badgeIconKey = "blocks",
        sortOrder = 6,
      ),
      AchievementEntity(
        achievementId = "genre_explorer",
        title = "World Traveler",
        description = "Win at least one level in 3 different puzzle categories.",
        category = null,
        targetValue = 3,
        rewardXp = 250,
        rewardStars = 3,
        badgeIconKey = "compass",
        sortOrder = 7,
      ),
      AchievementEntity(
        achievementId = "daily_champion",
        title = "Daily Tactician",
        description = "Finish 5 Daily Challenges.",
        category = null,
        targetValue = 5,
        rewardXp = 350,
        rewardStars = 4,
        badgeIconKey = "calendar",
        sortOrder = 8,
      ),
      AchievementEntity(
        achievementId = "word_weaver",
        title = "Lexicon Master",
        description = "Discover 100 words across Word Puzzle modules.",
        category = PuzzleCategory.WORD,
        targetValue = 100,
        rewardXp = 300,
        rewardStars = 3,
        badgeIconKey = "text",
        sortOrder = 9,
      ),
      AchievementEntity(
        achievementId = "mystery_detective",
        title = "Case Closed",
        description = "Uncover all clues in an Adventure & Mystery chapter.",
        category = PuzzleCategory.ADVENTURE_MYSTERY,
        targetValue = 1,
        rewardXp = 400,
        rewardStars = 5,
        badgeIconKey = "search",
        sortOrder = 10,
      ),
    )

  private fun initialChallenges(): List<DailyChallengeEntity> {
    val today = todayIso()
    return listOf(
      DailyChallengeEntity(
        challengeId = "daily_sudoku_$today",
        dateIso = today,
        title = "Morning Logic Grid",
        subtitle = "Seeded 9x9 Sudoku — Zero-guess deduction path",
        gameId = "sudoku",
        difficulty = DifficultyTier.NORMAL,
        seed = 2026120101L,
        rewardStars = 3,
        rewardXp = 180,
        isWeeklyEvent = false,
      ),
      DailyChallengeEntity(
        challengeId = "daily_watersort_$today",
        dateIso = today,
        title = "Prismatic Vials",
        subtitle = "6-color Water Sort calibration challenge",
        gameId = "water_sort",
        difficulty = DifficultyTier.EASY,
        seed = 2026120102L,
        rewardStars = 2,
        rewardXp = 140,
        isWeeklyEvent = false,
      ),
      DailyChallengeEntity(
        challengeId = "weekly_block_marathon",
        dateIso = today,
        title = "Weekly Spatial Marathon",
        subtitle = "Score 2,500+ points in Block Puzzle with combo clears",
        gameId = "block_puzzle",
        difficulty = DifficultyTier.HARD,
        seed = 2026120199L,
        rewardStars = 6,
        rewardXp = 450,
        isWeeklyEvent = true,
      ),
    )
  }
}
