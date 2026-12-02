# Database Schema — Room SQLite & DataStore

## Room Entities (`PuzzleWorldDatabase`, Version 1)
1. `players`: `id`, `displayName`, `totalXp`, `level`, `totalStars`, `currentStreak`, `longestStreak`, `createdAtEpochMs`.
2. `games`: `gameId`, `title`, `category`, `visualStyle`, `summary`, `rulesOverview`, `isMvpTarget`, `isPlayable`, `isFeatured`, `isUnlocked`, `sortOrder`.
3. `game_levels`: `levelId`, `gameId` (FK), `levelNumber`, `difficulty`, `seed`, `configJson`, `initialStateJson`, `parMoves`, `parTimeSec`, `isUnlocked`.
4. `game_progress`: `levelId` (FK), `gameId`, `bestStars`, `bestScore`, `bestTimeSec`, `attempts`, `completions`, `lastPlayedAtEpochMs`.
5. `game_sessions`: `sessionId`, `gameId` (FK), `levelId`, `serializedStateJson`, `elapsedSec`, `movesCount`, `mistakesCount`, `hintsUsed`, `status`, `updatedAtEpochMs`.
6. `player_statistics`: `gameId` (FK), `gamesStarted`, `gamesWon`, `totalPlayTimeSec`, `currentWinStreak`, `bestWinStreak`, `perfectClears`.
7. `achievements`: `achievementId`, `title`, `description`, `category`, `targetValue`, `rewardXp`, `rewardStars`, `badgeIconKey`, `sortOrder`.
8. `player_achievements`: `achievementId` (FK), `currentValue`, `isUnlocked`, `unlockedAtEpochMs`.
9. `daily_challenges`: `challengeId`, `dateIso`, `title`, `subtitle`, `gameId` (FK), `difficulty`, `seed`, `rewardStars`, `rewardXp`, `isWeeklyEvent`, `isCompleted`, `completedAtEpochMs`.
10. `reward_history`: `rewardId`, `sourceType`, `sourceId`, `title`, `xpDelta`, `starsDelta`, `grantedAtEpochMs`.

## Preferences DataStore (`SettingsDataStore`)
- `soundEnabled`, `musicEnabled`, `hapticsEnabled`, `themeMode` (`SYSTEM`, `LIGHT`, `DARK`), `reducedMotion`, `highContrast`, `language`.
