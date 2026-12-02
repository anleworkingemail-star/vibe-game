# PUZZLE WORLD

Offline-first multi-genre mobile puzzle gaming platform built natively for Android with **Kotlin, Jetpack Compose, Material 3, Room SQLite, Preferences DataStore, and Navigation Compose**.

## Current Phase
- **Phase 1 — Foundation (Completed)**: Native Android shell, 6-tab adaptive navigation (`Home`, `Explore`, `Challenges`, `Badges`, `Profile`, `Settings`), Hybrid Visual Design System (`Space Grotesk`, `Plus Jakarta Sans`, `JetBrains Mono`), 10-entity Room SQLite database with idempotent catalog seeding, DataStore preferences, and Robolectric verification tests.

## Architecture Overview
- `domain/model`: Shared `PuzzleCategory`, `DifficultyTier`, `GameVisualStyle`, and the `GameModule` contract.
- `data/local`: Room SQLite database (`PuzzleWorldDatabase`), 10 entities, 4 DAOs, and `PuzzleWorldDatabaseSeeder`.
- `data/preferences`: Jetpack Preferences DataStore (`SettingsDataStore`).
- `data/repository`: `PuzzleWorldRepository` combining Room Flows and DataStore preferences.
- `ui/theme` & `core/designsystem`: Premium Modern Tactile Light/Dark themes, `HybridGameTheme`, and shared components.
- `ui/navigation`, `ui/shell`, `ui/screens`: Type-safe Navigation Compose shell and 6 primary sections.

## Build & Test
- Build APK: `gradle assembleDebug`
- Run Unit & Robolectric Tests: `gradle :app:testDebugUnitTest`

See `docs/` for full architecture, database, design system, and roadmap specifications.
