# Week 5 — Advanced Swing

This module combines the Week 5 JList, JTable, JTree, JTabbedPane, renderer, menu, toolbar, chooser/dialog and multi-pane navigation exercises in a sample-workspace explorer. A separate Mini Text Editor demonstrates common document actions using menus, a text area, file chooser and error dialog.

## Requirements and run

JDK 17+ with java and javac on PATH; no third-party libraries, credentials or network access. A graphical desktop is needed.

```sh
./run.sh
```

To launch the separate text editor after compiling:

```sh
BUILD=$(mktemp -d)
javac -d "$BUILD" src/main/java/edu/portfolio/week05/advancedswing/*.java
java -cp "$BUILD" edu.portfolio.week05.advancedswing.MiniTextEditor
rm -rf "$BUILD"
```

## Automated check

Run `./check.sh`. The script compiles main and test code, then runs dependency-free assertions against deterministic data and navigation helpers in headless mode. It does not launch windows or automate native dialogs.

## Explore the applications

- **Explorer:** Resizable JSplitPane, hierarchical JTree, JTable, selected-item preview, popup menu and double-click navigation.
- **Student records:** JTable with editable Name/Grade columns, conditional GPA renderer, add/delete dialogs.
- **Contacts:** JList with a custom status/detail renderer.
- **Settings & notes:** nested JTabbedPane views.
- **File / View / Help:** menus, toolbar, sample text, explicitly selected save destination and dialogs.
- **Mini Text Editor:** New, Open, Save, Save As and Exit menu actions using JTextArea and JFileChooser.

The explorer uses an in-memory teaching filesystem and synthetic student/contact records. The mini editor reads or writes only a path the user explicitly selects through its file chooser. Verify both applications locally; no local GUI run is claimed by the headless check.
