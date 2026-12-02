# Week 2 — Observer pattern

A self-contained, plain-Java portfolio module for implementing a custom Subject/Observer, tracing push notifications to independent weather displays, removing observers, refactoring a tightly coupled model, testing behavior, and critically comparing notification mechanisms. All sample weather readings are **synthetic and deterministic**. The deprecated JDK Observer/Observable API is included as a small historical comparison exercise, not as the recommended design.

## Requirements and run

JDK 17 or later (records and standard Java APIs); no external dependencies, credentials, GUI, or network access. From this folder run `./check.sh`. It compiles production and test sources into a temporary directory, runs assertion-based checks, and executes the console demos. To run the legacy comparison separately, compile the module and launch it:

```sh
BUILD_DIR=$(mktemp -d)
find src/main/java src/test/java -name '*.java' -print0 | xargs -0 javac -d "$BUILD_DIR"
java -cp "$BUILD_DIR" edu.portfolio.week02.comparison.LegacyObserverDemo
rm -rf "$BUILD_DIR"
```

## Learning route

1. Read design and outcomes, then run `weather.WeatherStationMain`. Trace registration, immutable pushed snapshots, independent displays, and removal.
2. Read legacy limitations, then run `comparison.LegacyObserverDemo`. Observe how the legacy API passes an untyped Object payload and requires `setChanged()` before notification.
3. Compare the before/after coupling analysis and run `refactor.RefactoredMain`; then inspect `comparison.PropertyChangeDemo`.
4. Use mechanism comparison and self-assessment to review trade-offs. Run `./check.sh` for automated checks.

## Layout

- weather/ — custom observer, subject, snapshot, weather subject and three displays.
- refactor/ — interface-only data-model publisher and three interchangeable observers.
- comparison/ — PropertyChangeSupport and legacy Observer/Observable demonstrations.
- ObserverChecks.java — dependency-free behavior checks.
- docs/ — design mapping, legacy evaluation, mechanism comparison, and reflection prompts.

The legacy API is deprecated and has design limitations; it is present because the learning material asks students to inspect it. The custom typed Observer remains the preferred example in this portfolio. No personal reflections or real measurement data are included.
