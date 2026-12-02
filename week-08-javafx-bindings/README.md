# Week 8 — JavaFX Properties and Bindings

A self-contained Java 17 / Maven / OpenJFX lab for observable JavaFX model properties, `InvalidationListener` and `ChangeListener`, unidirectional and bidirectional bindings, and a reactive registration form. The unique package is `edu.portfolio.week08.bindings`.

## Run and verify

Requirements: JDK 17+ and Maven 3.8+. Maven downloads OpenJFX and JUnit on first use. A graphical desktop session is needed for the interactive application; model and derived-value tests run without showing a window.

From this directory:

```sh
./check.sh       # mvn test package
./run.sh         # mvn javafx:run
```

The app has three tabs: **Model & listeners** (edit name and age, observe an automatically bound summary and listener reporting), **Bindings** (type in the source field and move either the slider or numeric field), and **Reactive form** (try blank/malformed inputs, edit the bio to its 150-character boundary, and observe the preview/count and submit enabled state).

All form entries and names are transient synthetic demonstration data. Submission only updates an in-app status label; the project has no real registration, authentication, network service, or persistence. On a headless machine, run the automated checks; launching the interactive UI may be unavailable.

## Project map

- `src/main/java/edu/portfolio/week08/bindings/model/Person.java` — StringProperty and IntegerProperty with bean-style and property accessors.
- `src/main/java/edu/portfolio/week08/bindings/model/RegistrationFormModel.java` — observable form inputs and computed character count, preview, and validity.
- `src/main/java/edu/portfolio/week08/bindings/app/BindingsLabApp.java` — listener, one-way, two-way, and capstone UI demonstrations.
- `src/test/...` — deterministic model, listener, validation, and computed-binding tests.
- `docs/design-and-outcomes.md` — outcome mapping, implementation decisions, exercises, and self-check answers.

No external credentials, personal records, or supplied portfolio prose/code are required.
