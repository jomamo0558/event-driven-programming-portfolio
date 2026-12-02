# Semester reflection

Throughout this semester in Event-Driven Programming, my biggest shift was moving away from traditional procedural scripts where code runs strictly top-to-bottom, and learning how to build applications that wait for and react to user actions and system triggers.

At the start of the unit, I learned the core mechanics of the event loop—how event sources, event objects, and event listeners communicate. Working primarily with Java (using Swing and JavaFX), I practiced structuring graphical user interfaces with layouts, buttons, text fields, and menus, and wiring them up using listener interfaces and lambda expressions so the interface responds cleanly to clicks, keystrokes, and mouse movements.

As the semester progressed, we moved into more practical architecture and data handling:

- **Design Patterns & Architecture:** Implementing the Observer pattern to decouple UI components from background logic, and applying basic Model-View-Controller (MVC) principles so the interface doesn't get tangled up with data processing.
- **Concurrency & Responsiveness:** Understanding why long-running tasks freeze the UI thread, and how to offload heavy operations to background threads so the application stays responsive.
- **Database Integration:** Connecting event-driven interfaces to a MySQL backend using JDBC, allowing form submissions and button triggers to safely execute CRUD operations without crashing on invalid input.

Overall, the unit gave me a much clearer picture of how real desktop and interactive software works under the hood—specifically how to manage application state, validate user inputs properly, and handle exceptions gracefully when a user does something unexpected.
