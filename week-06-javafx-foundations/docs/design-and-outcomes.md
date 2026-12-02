# Design notes and Week 6 outcome map

## Architecture in this module

Both entry points extend `javafx.application.Application`; JavaFX calls `start(Stage)` after `launch` initializes the toolkit. The `Stage` is the top-level window. A `Scene` owns a root `Node`; the root and its descendants form the visual scene graph. A `Button`, `Label`, and layout pane are all Nodes. The Stage can display one Scene at a time and can be assigned a different Scene later.

The code-built dashboard deliberately combines layout responsibilities: an `HBox` header, `VBox` navigation, a `GridPane` content arrangement and an enclosing `BorderPane`. Buttons are event sources; registering `setOnAction` installs a handler that runs in response to the user's action. `FxmlFormApp` instead reads `demo-form.fxml` from the classpath. The FXML specifies the view tree, `fx:controller` names its controller, `fx:id` connects controls to `@FXML` fields, and `onAction="#handleSubmit"` links the event to behavior. The CSS resource styles the FXML scene. This is a small separation-of-concerns example, not a full application framework.

## FX Application Thread rules

JavaFX creates and owns the **JavaFX Application Thread** for event handling and scene-graph work. `start`, UI event handlers, and normal UI updates execute on it. Keep handlers short: blocking I/O, long calculations, or sleeps freeze input and repainting. Perform lengthy work off-thread (for example, with `Task` or an executor), then publish results to the UI using `Platform.runLater(...)` or Task callbacks that JavaFX delivers on the UI thread. Do not directly mutate Nodes from a worker thread. `Platform.runLater` schedules work on the FX thread; it is not a way to make expensive work non-blocking if the expensive work itself is placed inside the callback. The programmatic demo prints `Thread.currentThread().getName()` from its UI event to make the handler thread visible.

## Course outcome and activity mapping

| Course outcome / guide activity | Evidence in this module |
| --- | --- |
| LO1: Create a basic JavaFX application with a window and UI components; Activity 1 Stage/Scene/Node | `ProgrammaticDashboardApp` creates a Stage, Scene, root pane and controls in `start`. |
| LO2: Design layouts programmatically and with FXML; Activities 2–3 | Programmatic `HBox`, `VBox`, `GridPane`, `BorderPane`; separate `demo-form.fxml`, suitable for Scene Builder inspection. |
| LO3: Explain JavaFX architecture and threading model; Activity 1 and self-check | This document describes the hierarchy and FX-thread rules; dashboard action displays/logs the handler thread. |
| LO4: Build a functional, properly structured app; Activities 4–5 | FXMLLoader, FXML `fx:controller`/`fx:id`/`onAction`, controller-backed validation, CSS, and a dashboard composition exercise. |

The guide's login exercise is intentionally represented as a benign form-validation demo, not as a hard-coded password check: real authentication is out of scope and the sample does not collect or retain credentials. Likewise the dashboard has illustrative UI labels, not real operational metrics. The guide's final dashboard activity is represented by a code-built dashboard focused on the requested JavaFX foundations.

## Self-check prompts

1. Which object represents the window, and which contains the visual content? (`Stage` is the window; `Scene` owns the content tree.)
2. Which layout pane places children in a grid? (`GridPane`.) Which arranges top/left/center regions? (`BorderPane`.)
3. Why load FXML? (It separates a declared view hierarchy from controller behavior and can be edited in Scene Builder.)
4. Which thread should update a visible control? (The JavaFX Application Thread.) What should a long-running event operation do? (Run off-thread and hand results back safely.)
5. What does `@FXML` do here? (It permits FXMLLoader to inject the matching `fx:id` control or invoke the annotated handler.)
