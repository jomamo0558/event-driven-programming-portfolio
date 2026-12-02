# Week 2 — Observer pattern

A self-contained, plain-Java portfolio module for implementing a custom Subject/Observer, tracing push notifications to independent weather displays, removing observers, refactoring a tightly coupled model, testing behavior, and critically comparing notification mechanisms. All sample weather readings are **synthetic and deterministic**. No legacy `java.util.Observer` / `Observable` types are called or imported.

## Requirements and run

JDK 17 or later (records and standard Java APIs); no external dependencies, credentials, GUI, or network access. From this folder run `./check.sh`. It compiles production and test sources into a temporary directory, runs assertion-based checks, and executes each console demo. To compile and run checks manually from this folder:

```sh
BUILD_DIR=$(mktemp -d)
find src/main/java src/test/java -name '*.java' -print0 | xargs -0 javac -d "$BUILD_DIR"
java -ea -cp "$BUILD_DIR" edu.portfolio.week02.ObserverChecks
java -cp "$BUILD_DIR" edu.portfolio.week02.weather.WeatherStationMain
rm -rf "$BUILD_DIR"
```

## Learning route

1. Read [design and outcomes](docs/design-and-outcomes.md), then inspect and run `weather.WeatherStationMain`. Trace registration, immutable pushed snapshots, independent displays, and removal.
2. Read [legacy limitations](docs/legacy-limitations.md). The historical API is discussed, not executed: it is deprecated and unnecessary to demonstrate the replacement.
3. Compare the before/after coupling analysis and run `refactor.RefactoredMain`; then inspect `comparison.PropertyChangeDemo`.
4. Use [mechanism comparison](docs/mechanism-comparison.md) and [self-assessment](docs/self-assessment.md) to review trade-offs. Run `./check.sh` for automated checks.

## Layout

- `src/main/java/edu/portfolio/week02/weather/` — custom observer, subject, snapshot, weather subject and three displays.
- `src/main/java/edu/portfolio/week02/refactor/` — interface-only data-model publisher and three interchangeable observers.
- `src/main/java/edu/portfolio/week02/comparison/` — standard-library `PropertyChangeSupport` example.
- `src/test/java/edu/portfolio/week02/ObserverChecks.java` — dependency-free behavior checks.
- `docs/` — design mapping, legacy evaluation, mechanism comparison, and reflection prompts.

This is a teaching implementation, not a general-purpose asynchronous event bus. Callback order is not promised by the subject API; callbacks execute synchronously on the caller's thread. See design notes for concurrency scope and cleanup. No personal reflections, learner test claims, or real measurement data are included.
