# Week 3 — Swing Foundations

This module contains the static **Student Portal** mockup and a separate **Swing Foundations Showcase**. The showcase provides a component gallery and individual FlowLayout, BorderLayout, GridLayout and combined-layout examples, so the layout exercises can be inspected separately from the portal design.

## Requirements and run

JDK 17 or newer. No external libraries or credentials are used. A graphical desktop is required.

```sh
./run.sh
```

To launch the layout/component showcase, compile the sources and run:

```sh
BUILD=$(mktemp -d)
javac -d "$BUILD" src/main/java/edu/portfolio/week03/swing/*.java
java -cp "$BUILD" edu.portfolio.week03.swing.SwingFoundationsShowcase
rm -rf "$BUILD"
```

## Automated check

Run `./check.sh`. It compiles the module's production sources and Student Portal check, then runs the check headlessly. The check covers the portal construction; it does not automate visual inspection of the showcase or claim that each layout was manually exercised.

## Contents

- StudentPortal.java — static student dashboard mockup.
- SwingFoundationsShowcase.java — common component gallery and FlowLayout, BorderLayout, GridLayout and combined-layout examples.
- StudentPortalCheck.java — headless construction check.
- docs/ — design rationale, outcome mapping and Swing threading notes.

The portal uses synthetic sample data and intentionally leaves navigation buttons inactive for this foundations exercise. Run both applications locally and capture your own screenshots if required by the lecturer.
