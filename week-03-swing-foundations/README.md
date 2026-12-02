# Week 3 — Swing Foundations

A small, self-contained Java Swing portfolio module: a polished **static Student Portal** mockup built from ordinary Swing components and nested layout managers. It follows the Week 3 activity’s header, six-item sidebar, welcome section, three academic/account stat cards, four update rows, and status footer. The screen is deliberately a visual prototype, not a functioning student information system.

## Requirements

- JDK 17 or newer (`java` and `javac` on `PATH`). No external libraries or credentials are used.
- A graphical desktop is required to open the application window. The automated check itself is headless and does not require a display.

## Run

From this folder:

```sh
./run.sh
```

Equivalent direct commands (from this folder):

```sh
mkdir -p out
javac -d out src/main/java/edu/portfolio/week03/swing/StudentPortal.java
java -cp out edu.portfolio.week03.swing.StudentPortal
```

The launcher prints an EDT confirmation after showing the window. Close the window to exit. `run.sh` compiles into a temporary directory and removes it on exit, so it does not leave build products in the project.

## Automated check

```sh
./check.sh
```

The dependency-free check compiles the application and test to a temporary directory and runs the dashboard-construction test in headless mode. It checks EDT construction, the required dashboard content, the six-row navigation layout, and that buttons have no action listeners. It does not assert pixel-level appearance or test a live display server.

## Scope and data

All displayed names, amounts, academic metrics, and notification text are **synthetic sample data** for a design exercise; they do not describe a real student or university. The navigation and sign-out buttons are visual affordances only. There are no listeners, authentication, persistence, network calls, or real account data. Making these controls functional is intentionally deferred to a later event-handling lesson.

See [`docs/design-and-outcomes.md`](docs/design-and-outcomes.md) for design rationale, outcome mapping, and Swing threading notes.
