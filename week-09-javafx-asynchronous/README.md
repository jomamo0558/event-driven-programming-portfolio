# Week 9 — Asynchronous Programming in JavaFX

A self-contained Java 17 / Maven / OpenJFX lab showing why long work blocks the JavaFX Application Thread, and how to use `Task` and `Service` for responsive background work, cancellation, safe UI communication, and progress feedback. The unique package is `edu.portfolio.week09.asynchronous`.

## Run and verify

Requirements: JDK 17+ and Maven 3.8+. Maven resolves OpenJFX and JUnit on first use. A graphical desktop session is required to interact with the application; unit tests run without a display.

From this folder:

```sh
./check.sh       # mvn test package
./run.sh         # mvn javafx:run
```

The four tabs follow the guide's activity sequence. **UI-thread freeze** intentionally pauses the window for three seconds; **One-shot Task** runs cancellable work in the background; **Progress properties** binds a progress bar and message to a Task; **Restartable Service** supports cancel and repeated starts. Resize/move the window during either background demo to observe that it remains responsive.

Every workload is deterministic simulated delay only. There is no remote data, file download, credentials, persistence, or personal information. The freeze is deliberately bad practice and isolated as a teaching contrast. Do not use it in production code.

## Project map

- `src/main/java/edu/portfolio/week09/asynchronous/app/AsyncJavaFxLab.java` — four JavaFX activity tabs and event handlers.
- `src/main/java/edu/portfolio/week09/asynchronous/work/SyntheticWorkPlan.java` — validated synthetic duration/progress arithmetic.
- `src/test/java/edu/portfolio/week09/asynchronous/work/SyntheticWorkPlanTest.java` — display-independent JUnit tests.
- `docs/design-and-outcomes.md` — learning-outcome mapping, threading notes, guided exercise, self-check answers.

See [design and outcomes](docs/design-and-outcomes.md) for explanations and discussion prompts.
