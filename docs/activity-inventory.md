# Activity inventory — RBCS 7312

This inventory connects the supplied Week 1–10 learning materials to the current portfolio. It distinguishes code and documentation already present from work that still needs a learner's own completion or local evidence. A portfolio example is not automatically proof that every classroom or self-paced activity was personally completed.

**Author:** John Calvins Ogola Omamo  
**Course:** Event-Driven Programming (RBCS 7312)

## How to read the status

- **Implemented:** a corresponding runnable example or documented artifact is present in the repository.
- **Partly represented:** the main concept is present, but one or more distinct guide activities or evidence items are not yet represented separately.
- **Learner input needed:** the repository contains prompts or a technical example, but a personal response, practical observation, or authentic evidence must come from the student.
- **Verify locally:** code or resources are present, but visual/IDE-specific interaction should be checked on the student's own machine.

## Week-by-week inventory

| Week | Lecturer material / activity areas | Current portfolio coverage | Remaining action |
|---|---|---|---|
| 1 — Event-driven foundations | Real-world event components; event-loop/FIFO simulation; procedural vs event-driven comparison; debugging EDT/listener/thread/leak problems; design and prototype a complete event-driven system; self-assessment | Calculator comparison, FIFO queue model, non-blocking SwingWorker example, event maps, paradigm notes, Smart Home design worksheet, interactive Smart Home prototype and event-pitfalls demonstration are present. The pitfalls demo contrasts an unwired button with a working listener, demonstrates safe background completion on the EDT, and supports observer detachment/cleanup. | Run the demonstrations locally; add personal answers and any physical event-loop reflection only after doing the activity. The demo teaches the safe threading pattern rather than deliberately updating Swing controls from the wrong thread. |
| 2 — Observer pattern | Custom Observer; legacy Observer/Observable; refactoring tight coupling; compare custom Observer, legacy API, PropertyChangeListener and JavaFX properties/bindings; UML and self-assessment | Custom weather-station Observer, refactoring example, PropertyChangeListener demo, mechanism comparison, legacy limitations notes and a runnable legacy Observer/Observable comparison are present. | Run the legacy example and complete the personal UML/self-assessment responses. |
| 3 — Swing foundations | JFrame and component showcase; FlowLayout, BorderLayout, GridLayout and combined layout; EDT freeze/fix; static Student Portal | A static Student Portal mockup with nested layouts, an EDT-aware construction check, a component gallery and separate FlowLayout, BorderLayout, GridLayout and combined-layout examples are present. | Run the portal and showcase locally and capture genuine evidence. The showcase demonstrates layout composition; it does not replace any lecturer-required EDT freeze/fix exercise if that was assessed separately. |
| 4 — Swing event handling | ActionListener implementation styles; ItemListener and DocumentListener; counter; live search; registration form; mouse/key/drawing bonus | Registration form, listener-style demonstration, item/document listeners, live name/email feedback, a separate counter, focused live-search example and automated checks are present. | Run the new demos locally; check the optional drawing exercise if time permits; capture local GUI evidence where required. |
| 5 — Advanced Swing | JList/custom renderer; JTable; JTree/JTabbedPane; menus/toolbars/dialogs; mini text editor; multi-pane application | Advanced Swing Explorer combines list, table, tree, tabs, renderers, menus, toolbar, dialogs and multi-pane navigation; a separate mini text editor covers New/Open/Save/Save As/Exit. | Run both applications locally and verify interactions; capture genuine evidence if required. |
| 6 — JavaFX foundations | JavaFX window and layouts; FXML/Scene Builder; controller wiring; dashboard capstone | Programmatic dashboard, separate FXML form/controller, CSS and automated validation are present. | Inspect and run both applications locally. Scene Builder is an optional inspection/editing route in the guide materials; do not claim it was used unless it was. |
| 7 — JavaFX events | Filters vs handlers; mouse/key events; drag-and-drop; custom events | JavaFX Event Lab includes all four areas. | Run the interactive tabs locally and capture genuine evidence if requested. |
| 8 — JavaFX properties and bindings | Observable properties; ChangeListener/InvalidationListener; one-way and bidirectional binding; reactive form | Model properties, both listener types, bindings and reactive registration form are represented. | Run the interactive tabs locally and capture genuine evidence if requested. |
| 9 — JavaFX asynchronous programming | Blocking work; Task and Service; safe UI updates; progress feedback | Freeze contrast, Task, Service, cancellation and progress/message feedback are represented. | Run the interactive tabs locally; verify responsiveness, cancellation and progress behavior. |
| 10 — University Management System capstone | Event-driven architecture; producer/consumer; scheduled work; event-based component communication; JavaFX/FXML; JDBC/MySQL CRUD; background database tasks and bindings | JavaFX/FXML capstone, DAO layer, observable properties, asynchronous database operations, scheduled dashboard heartbeat, MySQL schema and sandbox integration evidence are present. | Confirm the exact producer/consumer and event-only communication requirements against the implementation; verify CRUD and scheduled behavior locally. MySQL sandbox evidence is already documented, but local database configuration is environment-specific. |

## Personal work that must not be fabricated

The following items require the student's own participation or confirmation and are intentionally not marked complete by this inventory:

- Written answers to weekly self-assessment and reflection prompts.
- Any physical/card-based event-loop simulation and the observations made during it.
- Use of NetBeans, VS Code, Scene Builder or another IDE during the actual practical sessions.
- Local screenshots, screen recordings or observations not already captured from a real application run.
- Confirmation that each GUI activity was personally run and exercised.

## Practical completion checklist

- [ ] Complete the Week 1 and Week 2 self-assessment prompts in my own words.
- [ ] Perform and record any required physical event-loop activity.
- [ ] Run the new and existing Swing/JavaFX applications locally.
- [ ] Capture screenshots from my own environment only where the lecturer requires them.
- [ ] Confirm the Week 10 producer/consumer and event-communication requirements.
- [ ] Compare the final portfolio against the lecturer's marking rubric before submission.
