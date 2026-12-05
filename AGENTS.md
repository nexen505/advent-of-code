# Repository Guidelines

## Project Structure & Module Organization

This repository contains Advent of Code solutions written in Kotlin. Production code lives in
`src/main/kotlin`; year-specific packages such as `aoc_2023`, `aoc_2024`, and `aoc_2025` hold each
day's solution (`Day01.kt`, `Day02.kt`, etc.). Shared helpers belong at the Kotlin source root, for
example `Utils.kt` and `ArrayUtils.kt`. Puzzle inputs and other runtime resources live under
`src/main/resources/<year>/`. The project is a single Gradle module; there is currently no
`src/test` directory.

## Build, Test, and Development Commands

Use the Gradle wrapper so builds use the repository's configured Gradle version:

- `./gradlew build` — compile the project and run any configured verification tasks.
- `./gradlew test` — run tests (add tests under `src/test/kotlin` when introducing them).
- `./gradlew run` — run the application if an `application` entry point is configured; this build
  currently does not configure one.

Run commands from the repository root. The wrapper is also available as `gradlew.bat` on Windows.

## Coding Style & Naming Conventions

Follow standard Kotlin conventions: four spaces for indentation, `UpperCamelCase` for types,
`lowerCamelCase` for functions and properties, and descriptive constants in `UPPER_SNAKE_CASE` where
appropriate. Keep each puzzle solution in its year package and use zero-padded day filenames
(`Day01.kt` through `Day25.kt`) to keep ordering consistent. Prefer small, readable helpers; put
logic reused across years in shared root-level utilities. No formatter or linter is currently
configured.

## Testing Guidelines

There is no test framework or test source set currently present. When adding tests, use Gradle's
`src/test/kotlin` layout and name test files after the behavior or solution they cover, such as
`Day06Test.kt`. Include sample-input checks for puzzle logic and run `./gradlew test` before
submitting changes.

## Commit & Pull Request Guidelines

Recent commits use concise subjects, commonly `<year>: <summary>` (for example, `2025: days 1-4`),
with occasional short maintenance summaries such as `upgrade Kotlin`. Keep commits focused and use
the year prefix for puzzle additions. Pull requests should describe the affected year and days,
explain notable algorithm or input changes, and include the build or test command run. Link a
related issue when one exists; screenshots are not needed for this command-line project.

## Puzzle Input & Configuration

Keep puzzle data in the matching `src/main/resources/<year>/` directory and avoid committing
credentials or private configuration. Preserve existing resource naming when adding inputs so
solution code can locate them consistently.
