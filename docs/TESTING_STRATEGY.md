# Testing Strategy — PUZZLE WORLD

## Local JVM & Robolectric Suite (`gradle :app:testDebugUnitTest`)
- **Database & Repository Tests (`PuzzleWorldDatabaseTest`)**: In-memory Room verification of idempotent seeding across all 7 categories, MVP level tiers, achievements, challenges, and DataStore settings persistence.
- **Compose Shell CUJ Tests (`PuzzleWorldShellUiTest`)**: Robolectric UI tests navigating all 6 primary tabs, filtering Explore search results, opening `ModulePreviewDialog`, and verifying semantics/display.
- **Future Phases (2–3)**: Deterministic solver/generator tests verifying 100% solvability across seeds, undo/redo invariants, and board interaction CUJ tests.
