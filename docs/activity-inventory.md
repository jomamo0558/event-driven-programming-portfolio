# Activity inventory — RBCS 7312

This inventory connects the supplied Week 1–10 learning materials to the current portfolio. It distinguishes code and documentation already present from work that still needs a learner's own completion or local evidence. A portfolio example is not automatically proof that every classroom or self-paced activity was personally completed.

**Author:** John Calvins Ogola Omamo  
**Course:** Event-Driven Programming (RBCS 7312)

## How to read the status

- **Implemented:** a corresponding runnable example or documented artifact is present in the repository.
- **Partly represented:** the main concept is present, but one or more distinct guide activities or evidence items are not yet represented separately.
- **Learner input needed:** a personal response, practical observation, or authentic evidence must come from the student.
- **Verify locally:** code or resources are present, but visual/IDE-specific interaction should be checked on the student's own machine.

## Week-by-week inventory

| Week | Lecturer material / activity areas | Current portfolio coverage | Remaining action |
|---|---|---|---|
| 1 — Event-driven foundations | Real-world event components; event-loop/FIFO simulation; procedural vs event-driven comparison; debugging EDT/listener/thread/leak problems; design and prototype a complete event-driven system; self-assessment | Calculator comparison, FIFO queue model, non-blocking SwingWorker example, event maps, paradigm notes, Smart Home design worksheet, interactive Smart Home prototype and event-pitfalls demonstration are present. The pitfalls demo contrasts an unwired button with a working listener, demonstrates safe background completion, safely marshals a worker-thread update to the EDT, and supports observer detachment/cleanup. | Run the demonstrations locally; add personal answers and any physical event-loop reflection only after doing the activity. The demo teaches safe thread handling rather than deliberately mutating Swing controls from a worker thread. |
| 2 — Observer pattern | Custom Observer; legacy Observer/Observable; refactoring tight coupling; compare custom Observer, legacy API, PropertyChangeListener and JavaFX properties/bindings; UML and self-assessment | Custom weather-station Observer, refactoring example, PropertyChangeListener demo, mechanism comparison, legacy limitations notes and a runnable legacy Observer/Observable comparison are present. | Run the legacy example and complete the personal UML/self-assessment responses. |
| 3 — Swing foundations | JFrame and component showcase; FlowLayout, BorderLayout, GridLayout and combined layout; EDT freeze/fix; static Student Portal | A static Student Portal mockup, component gallery, separate FlowLayout/BorderLayout/GridLayout/combined-layout examples, and a dedicated blocking-versus-SwingWorker EDT responsiveness demonstration are present. | Run the portal, showcase and responsiveness demo locally and capture genuine evidence if required. |
| 4 — Swing event handling | ActionListener implementation styles; ItemListener and DocumentListener; counter; live search; registration form; mouse/key/drawing bonus | Registration form, listener-style demonstration, item/document listeners, live name/email feedback, a separate counter, focused live-search example and automated checks are present. | Run the new demos locally; check the optional drawing exercise if time permits; capture local GUI evidence where required. |
| 5 — Advanced Swing | JList/custom renderer; JTable; JTree/JTabbedPane; menus/toolbars/dialogs; mini text editor; multi-pane application | Advanced Swing Explorer combines list, table, tree, tabs, renderers, menus, toolbar, dialogs and multi-pane navigation; a separate mini text editor covers New/Open/Save/Save As/Exit and unsaved-change confirmation. | Run both applications locally and verify interactions; capture genuine evidence if required. |
| 6 — JavaFX foundations | JavaFX window and layouts; FXML/Scene Builder; controller wiring; dashboard capstone | Programmatic dashboard, separate FXML form/controller, CSS and automated validation are present. | Inspect and run both applications locally. Scene Builder is a visual editing option in the guide materials; do not claim it was used unless it was. |
| 7 — JavaFX events | Filters vs handlers; mouse/key events; drag-and-drop; custom events | JavaFX Event Lab includes all four areas. | Run the interactive tabs locally and capture genuine evidence if requested. |
| 8 — JavaFX properties and bindings | Observable properties; ChangeListener/InvalidationListener; one-way and bidirectional binding; reactive form | Model properties, both listener types, bindings and reactive registration form are represented. | Run the interactive tabs locally and capture genuine evidence if requested. |
| 9 — JavaFX asynchronous programming | Blocking work; Task and Service; safe UI updates; progress feedback | Freeze contrast, Task, Service, cancellation and progress/message feedback are represented. | Run the interactive tabs locally; verify responsiveness, cancellation and progress behavior. |
| 10 — University Management System capstone | Event-driven architecture; producer/consumer; scheduled work; event-based component communication; JavaFX/FXML; JDBC/MySQL CRUD; background database tasks and bindings | JavaFX/FXML capstone, DAO layer, observable properties, asynchronous database operations, a bounded FIFO producer–consumer queue service with separate producer/consumer executors and FIFO/capacity unit tests, scheduled dashboard heartbeat, MySQL schema and sandbox integration evidence are present. | Run the Event Queue view and database workflows locally. MySQL sandbox evidence is documented, but local database configuration is environment-specific. |

## Personal work that must not be fabricated

The [learner completion guide](learner-completion-guide.md) supplies technical revision answers. The following items still require the student's own participation or confirmation:

- Any physical/card-based event-loop simulation and the observations made during it.
- Use of NetBeans, VS Code, Scene Builder or another IDE during the actual practical sessions.
- Local screenshots, screen recordings or observations not already captured from a real application run.
- Confirmation that each GUI activity was personally run and exercised.
- Any personal reflection beyond the semester reflection already supplied.

## Practical completion checklist

- [ ] Review and rewrite the technical self-check answers in my own words.
- [ ] If required, perform and record the physical event-loop activity.
- [ ] Confirm which IDE(s) I actually used.
- [ ] Run the new and existing Swing/JavaFX applications locally.
- [ ] Capture screenshots from my own environment only where the lecturer requires them.
- [ ] Compare the final portfolio against the lecturer's marking rubric.
