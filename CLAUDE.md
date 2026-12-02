# PUZZLE WORLD — Studio Working Guidelines

## Stack & Constraints
- **Platform**: Native Android (Kotlin, Jetpack Compose, Material 3, Gradle Kotlin DSL).
- **Persistence**: Offline-first Room SQLite (`PuzzleWorldDatabase`) + Preferences DataStore (`SettingsDataStore`).
- **Package Namespace**: `com.example` (`applicationId = "com.aistudio.puzzleworld.pwkxmz"`).

## Architectural Rules
1. UI Composables must never contain puzzle solver/generator algorithms or direct Room DAO calls.
2. Independent game modules implement `GameModule<S, A, C>` without depending on Compose Navigation or Room directly.
3. All procedural puzzles must use deterministic `seed: Long` values and solver-verified generation on background dispatchers.
4. Keep documentation in `docs/` synchronized at the end of every phase.
5. Verify every phase with `compile_applet` and `gradle :app:testDebugUnitTest` (Robolectric).
