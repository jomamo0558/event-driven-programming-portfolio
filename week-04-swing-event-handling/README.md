# Week 4 — Swing Event Handling

A self-contained Java Swing registration-form module demonstrating how event handlers turn a GUI into an interactive application. The form includes text and password fields, role radio buttons, interest checkboxes, country selection, comments, live name/email feedback, validation, Submit, Clear, and confirmed Exit actions. It also includes a compact listener-style demonstration and automated headless checks.

## Requirements

- JDK 17 or newer (`java` and `javac` on `PATH`). The implementation uses only the JDK; no Maven, external libraries, credentials, network, or user data are required.
- A graphical desktop is required to launch the windows. The automated check runs headlessly and does not need a display server.

## Run

From this module directory:

```sh
./run.sh
```

Launch the listener comparison independently:

```sh
./run-listener-demo.sh
```

Exact direct commands (from this directory):

```sh
BUILD=$(mktemp -d)
javac -d "$BUILD" src/main/java/edu/portfolio/week04/swing/*.java
java -cp "$BUILD" edu.portfolio.week04.swing.RegistrationForm
rm -rf "$BUILD"
```

The registration app opens on the Swing Event Dispatch Thread (EDT). Submit validates the required name, email syntax, and minimum password length; successful confirmation summarizes the non-secret fields. Clear resets the controls. Escape is bound to Clear. Enter in either name or email field invokes Submit. Close Exit to use the confirmation dialog.

## Automated check

```sh
./check.sh
```

This dependency-free check compiles main and test sources into a temporary directory, then runs Java assertions and real Swing component events on the EDT in headless mode. It exercises model validation, live document feedback, submit data gathering, and clear behavior. It does not assert pixel layout, automate native dialogs, or replace manual interaction on a graphical desktop.

## Examples and data handling

`ItemListenerDemo` displays the named-class, anonymous-class, lambda, and method-reference forms of `ActionListener`. In the registration form, a single named `ItemListener` instance is shared across checkbox and radio controls; a `DocumentListener` monitors name and email documents. Button handlers demonstrate a named listener, anonymous listener, lambda, and method reference (Enter key). `ItemListenerDemo` is also a standalone runnable window.

All example names, email addresses, comments, roles, and choices used in checks or demonstrations are **synthetic sample data**. The program does not persist or transmit submissions. Password characters are validated transiently and not included in the submission model or confirmation output.

See [`docs/design-and-outcomes.md`](docs/design-and-outcomes.md) for outcome mapping, event choices, and teaching notes.
