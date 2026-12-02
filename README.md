# Event-Driven Programming Portfolio

**Course:** Event-Driven Programming  
**Course Code:** RBCS 7312  
**Author:** John Calvins Ogola Omamo

## About this portfolio

This repository contains my practical coursework and Java projects for the Event-Driven Programming unit. It brings together the weekly activities, explanations, demonstrations, and a final capstone project developed around the main concepts covered in the course.

The portfolio follows the progression from understanding events and event-driven programming to building interactive applications with Java Swing and JavaFX. It includes examples of event sources, listeners and handlers, the Observer pattern, GUI components, event propagation, observable properties and bindings, asynchronous tasks, and database-backed application design.

The aim of this repository is to provide an organised record of the practical work and show how the concepts are applied in working examples. Each weekly folder contains its own project files and README with instructions for running and checking that week's work.

## Learning areas covered

Across the ten weeks, the portfolio explores how to:

- Explain event-driven programming and distinguish it from other programming approaches.
- Identify event sources, events, listeners and handlers, and understand how event queues and dispatching work.
- Apply the Observer pattern to notify multiple observers when data changes.
- Build Java Swing interfaces using components, containers and layout managers.
- Respond to user actions and component-state changes through event listeners.
- Use advanced Swing components to display and navigate structured information.
- Build JavaFX applications using both programmatic layouts and FXML.
- Handle JavaFX action, mouse and keyboard events, event propagation, drag-and-drop and custom events.
- Work with observable properties, listeners and bindings to create reactive interfaces.
- Use background tasks and services to keep interfaces responsive while work is being processed.

## Portfolio contents

The repository is arranged by week to make it easier to follow the course and locate the practical work.

| Week | Topic | Main practical work |
|---|---|---|
| [Week 1 — Event-driven foundations](week-01-event-driven-foundations/) | Events, sources, listeners, handlers, programming paradigms, event loop and queue | Swing calculator and event-loop demonstrations |
| [Week 2 — Observer pattern](week-02-observer-pattern/) | Subject/Observer design, notifications and alternative mechanisms | Weather station and custom observer examples |
| [Week 3 — Swing foundations](week-03-swing-foundations/) | Swing windows, components, layouts and the Event Dispatch Thread | Static Student Portal interface |
| [Week 4 — Swing event handling](week-04-swing-event-handling/) | Listener styles, component events and validation | Interactive registration form |
| [Week 5 — Advanced Swing](week-05-advanced-swing/) | Lists, tables, trees, renderers, menus, dialogs and navigation | Multi-pane workspace explorer |
| [Week 6 — JavaFX foundations](week-06-javafx-foundations/) | JavaFX application structure, programmatic layouts and FXML | JavaFX dashboard and FXML form |
| [Week 7 — JavaFX events](week-07-javafx-events/) | Action, keyboard and mouse events, propagation, drag-and-drop and custom events | JavaFX event lab |
| [Week 8 — JavaFX properties and bindings](week-08-javafx-bindings/) | Observable properties, listeners and one-way/two-way bindings | Reactive registration form |
| [Week 9 — JavaFX asynchronous programming](week-09-javafx-asynchronous/) | Background tasks, services, cancellation and progress updates | Asynchronous work lab |
| [Week 10 — University Management System](week-10-university-management-system/) | Event-driven architecture, JavaFX, background work, scheduled updates and MySQL persistence | University Management System capstone |

## Final capstone project

The final project is a **University Management System** developed using JavaFX and Maven. It brings together several of the ideas introduced throughout the course, including FXML-based navigation, observable JavaFX properties, form validation, asynchronous save/load/count operations, scheduled dashboard updates and database access through a DAO interface.

The project can be run in an in-memory demonstration mode without a database. MySQL persistence is also supported when a database is configured. The capstone folder contains its own setup, run and verification instructions.

## Repository structure

- `week-01-event-driven-foundations/` through `week-10-university-management-system/` — weekly practical projects and their supporting documentation.
- `docs/` — course outcome mapping, verification information and runtime evidence.
- `scripts/check-all.sh` — runs the available automated checks across the weekly modules.
- `.github/workflows/ci.yml` — runs the repository checks through GitHub Actions on pushes and pull requests.

For a week-by-week connection between the course outcomes and the implementation, see the [outcome map](docs/outcome-map.md).

## Requirements and how to run the projects

The projects use Java. Most modules require JDK 17 or later. The JavaFX modules use Maven 3.8+ to resolve their dependencies. A graphical desktop environment is needed to open the Swing and JavaFX application windows.

Some modules can be checked without opening a graphical interface. Individual weekly README files provide the exact requirements and commands for running that module.

To run the available automated checks from the repository root:

```sh
./scripts/check-all.sh
```

The script compiles and checks the plain Java and Swing modules and runs the Maven test/package checks for the JavaFX modules. The Week 10 MySQL integration check is separate and requires a configured database; the capstone also provides an in-memory demo mode.

## Documentation and verification

The [verification record](docs/verification.md) describes the checks performed, their results and the remaining environment-specific acceptance work. The [evidence folder](docs/evidence/) contains selected screenshots captured from actual application runs.

Examples include the [Week 3 Student Portal](docs/evidence/week-03-student-portal.png), [Week 7 JavaFX Event Lab](docs/evidence/week-07-event-lab.png), [Week 10 in-memory demonstration](docs/evidence/week-10-university-system.png), and [Week 10 MySQL sandbox run](docs/evidence/week-10-university-system-mysql-sandbox.png).

The screenshots and verification notes document the runs described in the repository. They should not be taken as a claim that every interface has been tested on every device or accepted by an instructor.

## Academic use and attribution

This repository is intended to organise and present the practical work completed for the Event-Driven Programming unit. The weekly folders contain the implementation details, explanations and instructions relevant to each activity.

**Author:** John Calvins Ogola Omamo  
**License:** ISC License — Copyright (c) 2026 John Calvins Ogola Omamo
