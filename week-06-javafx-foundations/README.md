# Week 6 — JavaFX Foundations

A focused Java 17 / Maven / OpenJFX starter module demonstrating the JavaFX application lifecycle, `Stage` → `Scene` → `Node` hierarchy, code-built responsive layouts, and a separate FXML view/controller with event handling. Package: `edu.portfolio.week06`.

## Run and verify

Requirements: JDK 17 or newer and Maven 3.8+. OpenJFX dependencies are resolved by Maven. A graphical desktop session is required to display either app; the automated tests do not require a display.

From this directory:

```sh
mvn test
mvn javafx:run
mvn javafx:run -Djavafx.mainClass=edu.portfolio.week06.FxmlFormApp
```

Or run `./check.sh` for the automated test/build checks. The first command starts the programmatic dashboard; the second starts the separate FXML form. In the dashboard, use **Run UI action** and inspect the label/terminal thread name. In the FXML form, submit empty and completed values to observe controller validation feedback. These fields are synthetic demonstration inputs: no authentication, network request, or persistence occurs.

If JavaFX cannot initialize on a headless machine, `mvn test` remains the UI-independent verification path. Scene Builder is optional for running: the readable FXML resource is already provided and can be opened in Scene Builder for inspection/editing.

## Project map

- `src/main/java/edu/portfolio/week06/ProgrammaticDashboardApp.java` — `Application` subclass; builds header (`HBox`), navigation (`VBox`), metric area (`GridPane`) and shell (`BorderPane`) in Java.
- `src/main/java/edu/portfolio/week06/FxmlFormApp.java` — second entry point that loads the resource through `FXMLLoader`.
- `src/main/resources/edu/portfolio/week06/demo-form.fxml` — distinct FXML view, controller binding, injected controls and `onAction` handler.
- `DemoFormController.java` / `DemoFormValidator.java` — view event logic and deterministic, UI-independent validation rule.
- `app.css` — small JavaFX CSS example.
- `src/test/.../DemoFormValidatorTest.java` — automated validation tests.
- `docs/design-and-outcomes.md` — design rationale, thread model, and course outcome mapping.

All interaction data is transient and entered by the person running the demo; there are no sample records or personal data.
