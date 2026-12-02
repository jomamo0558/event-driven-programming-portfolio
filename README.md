# Event-Driven Programming Portfolio

**Course:** Event-Driven Programming  
**Course Code:** RBCS 7312  
**Author:** John Calvins Ogola Omamo

## About this portfolio

This repository contains my practical coursework and Java projects for the Event-Driven Programming unit. It brings together the weekly activities, explanations, demonstrations, and a final capstone project developed around the main concepts covered in the course.

The portfolio follows the progression from understanding events and event-driven programming to building interactive applications with Java Swing and JavaFX. It includes examples of event sources, listeners and handlers, the Observer pattern, GUI components, event propagation, observable properties and bindings, asynchronous tasks, and database-backed application design.

## Portfolio contents

| Week | Topic | Main practical work |
|---|---|---|
| [Week 1 — Event-driven foundations](week-01-event-driven-foundations/) | Events, sources, listeners, handlers, programming paradigms, event loop and queue | Calculator, FIFO queue, Smart Home prototype and event-handling pitfalls |
| [Week 2 — Observer pattern](week-02-observer-pattern/) | Subject/Observer design, notifications and alternative mechanisms | Custom weather station, refactoring, PropertyChangeListener and legacy API comparison |
| [Week 3 — Swing foundations](week-03-swing-foundations/) | Swing windows, components, layouts and the Event Dispatch Thread | Student Portal, component/layout showcase and EDT responsiveness demo |
| [Week 4 — Swing event handling](week-04-swing-event-handling/) | Listener styles, component events and validation | Registration form, counter and live-search demos |
| [Week 5 — Advanced Swing](week-05-advanced-swing/) | Lists, tables, trees, renderers, menus, dialogs and navigation | Multi-pane workspace explorer and mini text editor |
| [Week 6 — JavaFX foundations](week-06-javafx-foundations/) | JavaFX application structure, programmatic layouts and FXML | JavaFX dashboard and FXML form |
| [Week 7 — JavaFX events](week-07-javafx-events/) | Action, keyboard and mouse events, propagation, drag-and-drop and custom events | JavaFX event lab |
| [Week 8 — JavaFX properties and bindings](week-08-javafx-bindings/) | Observable properties, listeners and one-way/two-way bindings | Reactive registration form |
| [Week 9 — JavaFX asynchronous programming](week-09-javafx-asynchronous/) | Background tasks, services, cancellation and progress updates | Asynchronous work lab |
| [Week 10 — University Management System](week-10-university-management-system/) | Event-driven architecture, producer–consumer, scheduled work, JavaFX and MySQL | University Management System capstone |

## Final capstone project

The University Management System uses JavaFX and Maven. It brings together FXML-based navigation, observable JavaFX properties, form validation, asynchronous save/load/count operations, a bounded producer–consumer event queue, scheduled dashboard updates and database access through a DAO interface.

The project can be run in an in-memory demonstration mode without a database. MySQL persistence is also supported when a database is configured.

## Repository structure and course records

- Weekly folders contain practical projects and supporting documentation.
- [Activity inventory](docs/activity-inventory.md) compares lecturer activities with portfolio coverage and remaining learner tasks.
- [Semester reflection](docs/semester-reflection.md) contains the reflection supplied for this portfolio.
- [Learner completion guide](docs/learner-completion-guide.md) provides technical revision explanations and clearly identifies personal work that must be confirmed by the student.
- [Outcome map](docs/outcome-map.md) connects course outcomes to implementation.
- [Verification record](docs/verification.md) distinguishes automated checks, sandbox integration, screenshots and local acceptance work.
- The evidence folder contains selected screenshots from actual application runs.
- scripts/check-all.sh runs the available automated checks.
- .github/workflows/ci.yml runs repository checks through GitHub Actions.

## Requirements and verification

Most modules require JDK 17 or later. JavaFX modules use Maven 3.8+ to resolve dependencies. A graphical desktop is needed to open Swing and JavaFX windows.

Run the available automated checks from the repository root:

```sh
./scripts/check-all.sh
```

The Week 10 MySQL integration check is separate and requires a configured database; the capstone also provides an in-memory demo mode. Automated checks do not replace local GUI interaction or instructor review.

## Academic use and attribution

This repository organises practical work and supporting explanations for the Event-Driven Programming unit. Before submission, review the activity inventory, run the examples in your own environment, complete personal self-assessment prompts and add only authentic observations or screenshots.

**Author:** John Calvins Ogola Omamo  
**License:** [ISC License](LICENSE) — Copyright (c) 2026 John Calvins Ogola Omamo
