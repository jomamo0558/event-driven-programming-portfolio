# Week 1 — Event-driven foundations

A compact Java portfolio module for the Week 1 outcomes: identify event, source, listener and handler; compare procedural, functional and event-driven styles; explain FIFO queue/loop dispatch and Swing's Event Dispatch Thread (EDT); and map interactive real-world systems. The examples and worksheets are authored for this module. No personal learning claims are made.

## Requirements

JDK 17 or later (the sources use standard Java and Swing only). Swing is included with a full JDK; no Maven, JavaFX, external library, credential or network access is needed. A graphical desktop session is required to open the Swing demos.

## Run from this folder

```sh
./check.sh
```

The script compiles all production and test sources into a temporary directory outside this project, runs deterministic checks, and removes the temporary build on exit. GUI demonstrations can be launched individually after compiling:

```sh
BUILD_DIR="$(mktemp -d)"
find src/main/java src/test/java -name '*.java' -print0 | xargs -0 javac -d "$BUILD_DIR"
java -ea -cp "$BUILD_DIR" edu.portfolio.week01.SmokeChecks
java -cp "$BUILD_DIR" edu.portfolio.week01.queue.EventQueueDemo
java -cp "$BUILD_DIR" edu.portfolio.week01.debug.NonBlockingWorkDemo
java -cp "$BUILD_DIR" edu.portfolio.week01.debug.EventPitfallsDemo
java -cp "$BUILD_DIR" edu.portfolio.week01.system.SmartHomePrototype
rm -rf "$BUILD_DIR"
```

## Contents

- calculator package — procedural console and event-driven Swing calculators.
- queue/EventQueueDemo.java — explicit FIFO teaching model, not a reimplementation of Swing internals.
- debug/NonBlockingWorkDemo.java — SwingWorker example that keeps long work off the EDT.
- debug/EventPitfallsDemo.java — missing-listener contrast, safe background completion, wrong-thread diagnostic with safe EDT marshalling, and explicit observer detachment/cleanup.
- system/SmartHomePrototype.java — small interactive Smart Home prototype based on the existing design worksheet.
- docs/ — component maps, paradigm comparison, queue/EDT walkthrough, system design and self-assessment prompts.

## Learning route

1. Read the event map and trace event source, event, listener and handler in the examples.
2. Compare the paired calculators using the paradigm notes.
3. Run the FIFO queue model and discuss why a long handler blocks later events.
4. Run SmartHomePrototype and EventPitfallsDemo; compare the broken and corrected event-handling cases.
5. Run NonBlockingWorkDemo and compare its responsive SwingWorker approach with the deliberately blocking Week 3 demonstration.
6. Answer the self-assessment prompts in your own words. Add a note about the physical event-loop activity only if you personally performed it.

## Module boundaries and evidence

The Smart Home app is a small teaching prototype, not a production home-automation controller. The pitfall demo uses an intentionally inert button to show a missing listener; its thread diagnostic detects a worker thread and marshals the component update back to the EDT rather than deliberately performing an unsafe Swing mutation. The observer cleanup example shows explicit deregistration and window-close cleanup, rather than claiming to measure a memory leak. GUI behavior still requires local desktop verification.
