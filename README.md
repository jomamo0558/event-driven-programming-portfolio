# Event-Driven Programming Portfolio

A course-aligned Java portfolio for **RBCS 7312: Event-Driven Programming**. It follows the supplied Week 1–10 materials from event-driven foundations through Swing and JavaFX to an integrated University Management System capstone.

The modules are intentionally independent so a reader can study one concept at a time. Examples use synthetic data unless stated otherwise. The repository contains implementation notes and reproducible tests; it does not claim to be a record of personal lab experiences. Any personal reflections or observations should be added by the learner from work they actually performed.

## Course path

| Week | Learning focus | Main artifact |
|---|---|---|
| 1 | Event sources, events, listeners, handlers; paradigms; event loop and queue | Swing calculator and event-loop demonstrations |
| 2 | Observer pattern; notification alternatives; legacy API evaluation | Weather station and custom observer examples |
| 3 | Swing windows, components, layouts and EDT | Static Student Portal |
| 4 | Swing listener styles and component state changes | Interactive registration form |
| 5 | Advanced Swing lists, tables, trees, renderers and navigation | Multi-pane explorer |
| 6 | JavaFX architecture, programmatic layouts and FXML | JavaFX dashboard and FXML form |
| 7 | JavaFX event types, propagation, drag-and-drop and custom events | Event lab |
| 8 | Observable properties, listeners and bindings | Reactive registration form |
| 9 | Background `Task`/`Service`, cancellation and progress | Asynchronous work lab |
| 10 | Event-driven architecture, MySQL, background work and scheduled updates | University Management System |

See [the outcome map](docs/outcome-map.md) for the mapping from each week’s objectives to code, documentation, and checks. Each weekly README contains its own run and verification steps.

## Requirements and verification

Use JDK 21 (or another JDK compatible with the module’s Java 17 baseline) and Maven 3.8+. Swing and JavaFX windows need a graphical desktop. Maven may need internet access the first time it resolves dependencies. Week 10 can run in mock mode without MySQL; real database acceptance requires MySQL configured using environment variables described in its README. Never put real credentials in the repository.

Run all available automated checks from the repository root:

```sh
./scripts/check-all.sh
```

This compiles/tests the plain Java weeks and runs the Maven test/package checks for JavaFX weeks. It does not imply that every GUI was manually exercised. Week 10 MySQL integration has a separate opt-in check, recorded with its exact scope and limits in [verification status](docs/verification.md). Runtime images in [`docs/evidence/`](docs/evidence/) are captured from actual application runs in the virtual desktop; they do not prove a learner’s local setup.

Selected runtime captures: [Week 3 Swing portal](docs/evidence/week-03-student-portal.png), [Week 7 event propagation after a button click](docs/evidence/week-07-event-lab.png), [Week 10 in-memory demo](docs/evidence/week-10-university-system.png), and [Week 10 sandbox MySQL run with synthetic seed data](docs/evidence/week-10-university-system-mysql-sandbox.png).

## Repository map

- `week-01-event-driven-foundations/` through `week-10-university-management-system/` contain weekly projects.
- `docs/` contains course traceability, verification status and evidence notes.
- `scripts/check-all.sh` runs the weekly automated checks.
- `.github/workflows/ci.yml` runs the checks on pushes and pull requests.

## Academic use and attribution

This repository was prepared with AI assistance. Review the source, run the activities yourself, and follow your institution’s rules on AI-assisted work and disclosure. Do not present generated implementation notes as personal reflections. The self-assessment materials are prompts or technical explanations, not claims that a student completed an activity or experienced a specific result.
