# Game Engine Architecture

## Layer Separation
1. **Presentation Layer** (`ui/` & `core/designsystem/`): Compose screens, adaptive navigation, shared HUD & dialogs.
2. **Application Layer** (`ui/shell/` & ViewModels): StateFlow coordination, lifecycle persistence, audio/haptic triggers.
3. **Puzzle Engine Layer** (`domain/model/` & Phase 2 engine): `GameRegistry`, `GameSession`, `ActionHistory` (Undo/Redo), `PuzzleValidator`, `PuzzleSolver`, `PuzzleGenerator`, `HintManager`, `ScoringEngine`, `ProgressionManager`.
4. **Independent Game Modules** (Phase 3+): Implement `GameModule<S, A, C>` cleanly with zero UI/DB coupling.
5. **Data Layer** (`data/`): `PuzzleWorldRepository`, Room DAOs/Entities, and Preferences DataStore.

## Standard Game Contract (`GameModuleContract.kt`)
- `GameMetadata`: catalog identity, category, `GameVisualStyle`, supported difficulties.
- `GameState` & `GameAction`: immutable state + sealed move actions for undo stack and JSON serialization.
- `ValidationResult`: `Valid` or `Invalid(reason, countsAsMistake)`.
- `HintResult`: non-destructive next-step guidance.
- `GameResult`: normalized score, stars, XP, duration, mistakes, hints used.
