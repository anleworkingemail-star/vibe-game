# Game Design Document — PUZZLE WORLD

## Core Gameplay Loop
`Discover Game -> Read Rules -> Select Difficulty/Level -> Interact with Board -> Validate Result -> Grant XP/Stars/Achievements -> Save Progress -> Unlock Next Tier`

## Difficulty Model
- `Beginner` (1.0x XP) -> `Easy` (1.25x) -> `Normal` (1.5x) -> `Hard` (2.0x) -> `Expert` (2.5x) -> `Master` (3.0x).
- Complexity scales structurally (clue count, vial count, polyomino complexity) with deterministic seeds (`seed: Long`).

## Progression & Rewards
- **XP & Player Rank**: Earned per win, scaled by difficulty and clean clears (zero mistakes / under par moves).
- **Stars (1–3 per level)**: Awarded for accuracy and efficiency; unlocks badges and higher tiers.
- **Daily & Weekly Challenges**: Seeded cross-genre challenges with bonus XP and Stars.
