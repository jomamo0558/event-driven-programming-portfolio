# Week 5 — Advanced Swing

A self-contained Java Swing portfolio module combining the Week 5 list, table, tree, tab, renderer, menu, toolbar, chooser/dialog, and navigation exercises into one teachable sample-workspace explorer. The app uses a deterministic in-memory filesystem and clearly synthetic student/contact records; it does not enumerate the host filesystem or access user files unless the user deliberately chooses **Save notes as…** and confirms the target.

## Requirements and run

JDK 17+ with `java` and `javac` on `PATH`; no Maven, third-party libraries, credentials, or network access. A graphical desktop is needed for the application window. From this module directory:

```sh
./run.sh
```

Equivalent root-independent commands:

```sh
BUILD=$(mktemp -d)
javac -d "$BUILD" src/main/java/edu/portfolio/week05/advancedswing/*.java
java -cp "$BUILD" edu.portfolio.week05.advancedswing.AdvancedSwingExplorer
rm -rf "$BUILD"
```

## Automated check

```sh
./check.sh
```

The script compiles main and test code into a temporary directory, then runs dependency-free assertions against the deterministic data and navigation helpers in headless mode. It does not launch a window or automate native UI interactions. No UI run is claimed unless performed on a graphical desktop.

## Explore the app

- **Explorer:** Resizable `JSplitPane`, hierarchical `JTree`, read-only `JTable`, selected-item preview, right-click popup menu, and double-click folder navigation. Use tree selection, Home/Up/Refresh, and menu navigation.
- **Student records:** `JTable` backed by a `DefaultTableModel`; only Name and Grade cells are editable. GPA cells use conditional red/green rendering. Add and confirmed-delete actions use `JOptionPane`.
- **Contacts:** `JList` with a custom status/detail renderer and finalized-selection feedback.
- **Settings & notes:** nested `JTabbedPane` demonstrates grouped views and controls.
- **File / View / Help:** conventional menus and toolbar, in-app sample text selection, explicitly selected local save destination with confirmation, refresh/navigation and About/exit dialogs.

All displayed names, statuses, student records, dates, sizes, and file contents are **synthetic sample data**. “Open sample text” selects from embedded examples, not disk. The browser table is read-only and is not a real file manager; only the explicit notes-save action writes a user-chosen file.

See [`docs/design-and-outcomes.md`](docs/design-and-outcomes.md) for architecture, activity/outcome mapping, event flow, safety limits, and teaching notes. See [`docs/self-check.md`](docs/self-check.md) for practice prompts and expected behavior.
