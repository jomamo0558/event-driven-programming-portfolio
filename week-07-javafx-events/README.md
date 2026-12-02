# Week 7 — JavaFX Event Handling

A self-contained Java 17 / Maven / OpenJFX lab that makes JavaFX's event model observable: action, keyboard and mouse input; capture filters versus bubbling handlers and event consumption; Dragboard-based drag-and-drop; and a typed custom event with multiple independent listeners. The unique module package is `edu.portfolio.week07.events`.

## Run and verify

Requirements: JDK 17+ and Maven 3.8+. Maven resolves OpenJFX and JUnit. A graphical desktop session is needed to interact with the app; automated tests run without opening a JavaFX window.

From this folder, run:

```sh
mvn test
mvn javafx:run
```

Or run `./check.sh` for tests plus packaging. Use the **Propagation** tab to click with consumption off and then on; **Mouse + keys** to move the pointer, focus the board and use arrow keys; **Drag + drop** to move the task card onto its target; **Custom event** to submit any nonblank demo name and observe both listeners. Keyboard input is deliberately scoped to a focusable board; click the board if it does not have focus. Drag-and-drop requires a mouse or equivalent desktop input.

All login names and task-card content are transient synthetic demonstration values. There is no real authentication, network access, storage, or external service. On headless systems, run `mvn test`; launching the interactive UI may be unavailable.

## Project map

- `src/main/java/edu/portfolio/week07/events/app/EventLabApp.java` — four-tab JavaFX application and registrations for each interaction.
- `src/main/java/edu/portfolio/week07/events/domain/PlayerPosition.java` — immutable, bounded movement rules independent of JavaFX UI.
- `src/main/java/edu/portfolio/week07/events/event/LoginSuccessEvent.java` — typed custom event with validated payload.
- `src/test/.../PlayerPositionTest.java` and `LoginSuccessEventTest.java` — deterministic movement and event-value tests.
- `docs/design-and-outcomes.md` — design choices, course mapping, manual exercise and self-check.
- `check.sh` / `run.sh` — root-independent verification and app launch scripts.

See `docs/design-and-outcomes.md` for the concrete guide outcome mapping and event-flow explanation.
