# Week 4 — Swing Event Handling

A self-contained Java Swing module demonstrating ActionListener styles, ItemListener and DocumentListener behavior, live form feedback, validation, and interactive controls. It contains a registration form plus focused counter and live-search exercises.

## Requirements and run

JDK 17 or newer. The implementation uses only the JDK; no external libraries, credentials, network or user data are required. A graphical desktop is required to launch the windows.

```sh
./run.sh
./run-listener-demo.sh
```

The registration form opens on the Swing Event Dispatch Thread (EDT). Submit validates required fields; Clear resets controls; Escape is bound to Clear; Enter in name/email invokes Submit. Password values are not included in confirmation output.

Additional activities can be launched after compiling all module sources:

```sh
BUILD=$(mktemp -d)
javac -d "$BUILD" src/main/java/edu/portfolio/week04/swing/*.java
java -cp "$BUILD" edu.portfolio.week04.swing.CounterDemo
java -cp "$BUILD" edu.portfolio.week04.swing.LiveSearchDemo
rm -rf "$BUILD"
```

## Automated check

Run `./check.sh`. The dependency-free check compiles main and test sources, then runs assertions and Swing component events on the EDT in headless mode. It exercises model validation, live document feedback, submit data gathering and clear behavior. It does not automate native dialogs or replace manual interaction on a graphical desktop.

## Examples and data handling

- ItemListenerDemo — named class, anonymous class, lambda and method-reference listener styles.
- RegistrationForm — ActionListener, ItemListener and DocumentListener use in a complete form.
- CounterDemo — increment, decrement and reset actions update a shared count.
- LiveSearchDemo — a DocumentListener filters a list as the user types.

All example names, email addresses and records are synthetic. The programs do not persist or transmit submissions. Run the two focused demos locally and capture genuine evidence if the lecturer requests it.
