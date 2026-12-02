# Game Module Specification

Every playable module must provide: Metadata, Config, State, Rules/Validator, Solver/Generator, Hint Provider, Compose Board UI, Touch Controls, and Unit/Robolectric Tests.

## MVP Module Requirements (Phase 3)
1. **Sudoku**: 9x9 grid, row/column/3x3 validation, pencil notes mode, mistake tracking, logical hints, difficulty tiers, unique-solution generator.
2. **Water Sort**: Multi-vial color stacks (capacity 4), legal pour validation (matching top or empty), undo stack, completion detection, backward-shuffled solvable generator.
3. **Block Puzzle**: 10x10 board, 3-piece tray, drag/tap placement validation, simultaneous row & column line clears, combo scoring, no-legal-move game-over detection.
