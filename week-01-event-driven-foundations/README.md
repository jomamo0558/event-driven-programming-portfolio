# Week 1 — Event-driven foundations

A compact Java portfolio module for the Week 1 outcomes: identify event, source, listener and handler; compare procedural, functional and event-driven styles; explain FIFO queue/loop dispatch and Swing's Event Dispatch Thread (EDT); and map interactive real-world systems. The examples and worksheets are authored for this module. No personal learning claims are made.

## Requirements

JDK 17 or later (the sources use standard Java and Swing only). Swing is included with a full JDK; no Maven, JavaFX, external library, credential or network access is needed. A graphical desktop session is required to open the two Swing windows.

## Run from this folder

```sh
./check.sh
```

The script compiles all production and test sources into a temporary directory outside this project, runs deterministic checks, and removes the temporary build on exit. Exact equivalent commands:

```sh
BUILD_DIR="$(mktemp -d)"
find src/main/java src/test/java -name '*.java' -print0 | xargs -0 javac -d "$BUILD_DIR"
java -ea -cp "$BUILD_DIR" edu.portfolio.week01.SmokeChecks
java -cp "$BUILD_DIR" edu.portfolio.week01.queue.EventQueueDemo
java -cp "$BUILD_DIR" edu.portfolio.week01.calculator.ProceduralCalculator
java -cp "$BUILD_DIR" edu.portfolio.week01.calculator.EventDrivenCalculator
java -cp "$BUILD_DIR" edu.portfolio.week01.debug.NonBlockingWorkDemo
rm -rf "$BUILD_DIR"
```

The GUI demos must run in a graphical environment; the smoke checks and queue model are headless. Procedural calculator input is three lines: number, operator (`+ - * /`), number. The GUI calculator accepts digit/operator/equals/clear clicks and recovers from division by zero with an `Error` display and clear key.

## Contents

- `src/main/java/edu/portfolio/week01/calculator/` — reusable arithmetic core plus side-by-side procedural console and event-driven Swing calculators.
- `src/main/java/edu/portfolio/week01/queue/EventQueueDemo.java` — small explicit FIFO teaching model, not a reimplementation of Swing internals.
- `src/main/java/edu/portfolio/week01/debug/NonBlockingWorkDemo.java` — repaired long-task example using `SwingWorker` so work runs off the EDT and UI updates return to it.
- `src/test/java/edu/portfolio/week01/SmokeChecks.java` — dependency-free executable checks for arithmetic errors and FIFO dispatch.
- `docs/` — component maps, paradigm comparison, queue/EDT walkthrough, system design and self-assessment prompts.

## Learning route

1. Read [Event map](docs/event-map.md) and trace each of the four components in the calculator and eight systems.
2. Compare the paired calculators using [Paradigms](docs/paradigms.md); discuss where functional techniques fit rather than treating paradigms as mutually exclusive.
3. Walk through the queue and blocking thought experiment in [Event loop and queue](docs/event-loop-and-queue.md), then run `EventQueueDemo`.
4. Inspect [System design](docs/system-design.md) and the three-handlers Swing calculator; try the corrected `NonBlockingWorkDemo`.
5. Answer the prompts in [Self-assessment](docs/self-assessment.md) without reading the suggested checks first.

## Module boundaries and evidence

This is a Week 1 foundation, not a complete production calculator or thread-safe event broker. `CalculatorMath` is intentionally small and pure; the GUI holds its own interaction state. The event queue model demonstrates order and one-at-a-time dispatch only. The test main covers defined deterministic checks; it does not claim to test graphical interaction, every possible input, accessibility, or Swing's internal event queue. No screenshots, user records or real-world measurements are included.
