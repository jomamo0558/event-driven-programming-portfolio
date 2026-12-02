# Week-by-week outcome map

This map follows the learning outcomes and practical activities in the supplied RBCS 7312 archive. The course packet sometimes describes a full activity sequence while a portfolio module presents one integrated demonstration of the same concepts; module READMEs note those choices. No external datasets were included in the packet. Any example records in this repository are synthetic.

| Week | Outcomes represented | Primary implementation | Documentation and checks |
|---|---|---|---|
| 1 | Define event/source/listener/handler; compare procedural, functional and event-driven paradigms; explain the event loop/queue; map real-world systems | `week-01-event-driven-foundations/src/main/java/edu/portfolio/week01/` | `docs/event-map.md`, `docs/paradigms.md`, `docs/event-loop-and-queue.md`, `check.sh` |
| 2 | Implement Observer; evaluate legacy Observer/Observable; create multi-observer notification; compare Java mechanisms | `week-02-observer-pattern/src/main/java/edu/portfolio/week02/` | `docs/design-and-outcomes.md`, `docs/legacy-limitations.md`, `docs/mechanism-comparison.md`, `check.sh` |
| 3 | Build Swing window; use components/layout managers; follow EDT rule; present static UI | `week-03-swing-foundations/src/main/java/edu/portfolio/week03/swing/StudentPortal.java` | `docs/design-and-outcomes.md`, `check.sh` |
| 4 | Use ActionListener styles; respond to component state changes; choose listener interfaces; build an interactive Swing program | `week-04-swing-event-handling/src/main/java/edu/portfolio/week04/swing/` | `docs/design-and-outcomes.md`, `check.sh` |
| 5 | Use advanced components; render complex data; create dialogs/menus/toolbars; provide multi-pane navigation | `week-05-advanced-swing/src/main/java/edu/portfolio/week05/advancedswing/` | `docs/design-and-outcomes.md`, `docs/self-check.md`, `check.sh` |
| 6 | Build JavaFX app; create programmatic and FXML layouts; explain JavaFX threading; structure a functional app | `week-06-javafx-foundations/src/main/java/edu/portfolio/week06/` and `src/main/resources/` | `docs/design-and-outcomes.md`, `check.sh` |
| 7 | Handle action/key/mouse events; distinguish filters/handlers; implement drag/drop; create/fire custom events | `week-07-javafx-events/src/main/java/edu/portfolio/week07/events/` | `docs/design-and-outcomes.md`, `check.sh` |
| 8 | Create property-backed observable model; add listeners; use one-/two-way bindings; build reactive UI | `week-08-javafx-bindings/src/main/java/edu/portfolio/week08/bindings/` | `docs/design-and-outcomes.md`, `check.sh` |
| 9 | Identify blocking work; use Task/Service; update UI safely; report progress | `week-09-javafx-asynchronous/src/main/java/edu/portfolio/week09/asynchronous/` | `docs/design-and-outcomes.md`, `check.sh` |
| 10 | Explain event-driven architecture; demonstrate producer/consumer and scheduled work; loosely coupled event communication | `week-10-university-management-system/src/main/java/edu/portfolio/week10/university/` plus `src/main/resources/db-schema.sql` | `docs/design-and-outcomes.md`, module README, `check.sh` |

## Scope notes

The packet gives detailed separate exercise sequences, IDE instructions, reflection prompts and sometimes multiple implementation alternatives. The modules prioritize original, runnable demonstrations of the stated outcomes instead of reproducing the handouts. The capstone uses the supplied University Management System scenario; mock mode is available for tests without MySQL. Authentic local MySQL and desktop acceptance remain separate from automated checks.

Before academic submission, compare each module against the instructor’s rubric, run the examples in your own environment, and add only your own observations in your own words.
