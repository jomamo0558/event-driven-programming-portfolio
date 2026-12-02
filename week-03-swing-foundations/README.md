# Week 3 — Swing Foundations

This module contains the static **Student Portal** mockup and a separate **Swing Foundations Showcase**. The showcase provides a component gallery and individual FlowLayout, BorderLayout, GridLayout and combined-layout examples. A dedicated EDT Responsiveness demo contrasts a deliberately blocking event handler with a SwingWorker repair.

## Requirements and run

JDK 17 or newer. No external libraries or credentials are used. A graphical desktop is required.

```sh
./run.sh
./check.sh
```

To launch the component/layout showcase or EDT demonstration, compile the sources and run the selected class:

```sh
BUILD=$(mktemp -d)
javac -d "$BUILD" src/main/java/edu/portfolio/week03/swing/*.java
java -cp "$BUILD" edu.portfolio.week03.swing.SwingFoundationsShowcase
java -cp "$BUILD" edu.portfolio.week03.swing.EdtResponsivenessDemo
rm -rf "$BUILD"
```

## Automated check

The check script compiles the module's production sources and Student Portal check, then runs the check headlessly. The check covers portal construction; it does not automate visual inspection of the showcase or EDT responsiveness demo.

## Contents

- StudentPortal.java — static student dashboard mockup.
- SwingFoundationsShowcase.java — common component gallery and FlowLayout, BorderLayout, GridLayout and combined-layout examples.
- EdtResponsivenessDemo.java — intentionally blocking EDT handler compared with a SwingWorker background task.
- StudentPortalCheck.java — headless construction check.
- docs/ — design rationale, outcome mapping and Swing threading notes.

The portal uses synthetic sample data and intentionally leaves navigation buttons inactive for this foundations exercise. The blocking button in EdtResponsivenessDemo is deliberately bad teaching code; use the SwingWorker example for real applications. Run the applications locally and capture your own screenshots if required by the lecturer.
