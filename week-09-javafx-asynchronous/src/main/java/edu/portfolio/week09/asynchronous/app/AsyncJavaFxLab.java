package edu.portfolio.week09.asynchronous.app;

import javafx.application.Application;
import javafx.concurrent.Service;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import edu.portfolio.week09.asynchronous.work.SyntheticWorkPlan;

/** Four focused demonstrations of JavaFX thread ownership and background work. */
public final class AsyncJavaFxLab extends Application {
    private static final SyntheticWorkPlan PLAN = new SyntheticWorkPlan(40, 75);
    private static final int STEPS = PLAN.steps();
    private static final long STEP_MILLIS = PLAN.delayMillisPerStep();

    @Override public void start(Stage stage) {
        TabPane tabs = new TabPane(tab("1 · UI-thread freeze", freezePane()),
                tab("2 · One-shot Task", taskPane()), tab("3 · Progress properties", progressPane()),
                tab("4 · Restartable Service", servicePane()));
        stage.setTitle("Week 9 — Asynchronous JavaFX");
        stage.setScene(new Scene(tabs, 620, 360));
        stage.show();
    }

    private Tab tab(String title, javafx.scene.Node content) {
        Tab tab = new Tab(title, content); tab.setClosable(false); return tab;
    }
    private VBox pane(javafx.scene.Node... nodes) {
        VBox box = new VBox(14, nodes); box.setPadding(new Insets(22)); return box;
    }
    private Label note(String text) { Label label = new Label(text); label.setWrapText(true); return label; }

    private VBox freezePane() {
        Label status = new Label("Ready"); Button button = new Button("Block UI for 3 seconds");
        button.setOnAction(e -> {
            status.setText("Blocking the JavaFX Application Thread…");
            // Deliberately incorrect: this demonstration blocks event handling and repainting.
            try { Thread.sleep(3000); } catch (InterruptedException ex) { Thread.currentThread().interrupt(); }
            status.setText("Finished; the window was unresponsive during the pause.");
        });
        return pane(note("Intentional anti-pattern (LO1): click, then try to move or resize the window. Never put blocking work on the JavaFX Application Thread."), button, status);
    }

    private VBox taskPane() {
        Label status = new Label("Ready"); Button start = new Button("Run one-shot Task");
        Button cancel = new Button("Cancel"); cancel.setDisable(true);
        start.setOnAction(e -> {
            Task<Void> task = new Task<>() {
                @Override protected Void call() throws Exception {
                    updateMessage("Working in background…");
                    for (int i=0; i<STEPS; i++) { if (isCancelled()) return null; Thread.sleep(STEP_MILLIS); }
                    return null;
                }
            };
            status.setText("Starting background work…");
            status.textProperty().bind(task.messageProperty());
            start.setDisable(true); cancel.setDisable(false);
            task.setOnSucceeded(event -> finish(status, start, cancel, "Task complete."));
            task.setOnCancelled(event -> finish(status, start, cancel, "Task cancelled."));
            task.setOnFailed(event -> finish(status, start, cancel, "Task failed: " + task.getException()));
            cancel.setOnAction(event -> task.cancel(true));
            Thread worker = new Thread(task, "week09-one-shot-task"); worker.setDaemon(true); worker.start();
        });
        return pane(note("A Task is a one-use computation. Its call() runs off the UI thread; Task message/progress properties are designed for safe observation by controls. Lifecycle handlers execute on the JavaFX Application Thread, so they can update controls directly (no redundant Platform.runLater)."), new HBox(10, start, cancel), status);
    }

    private VBox progressPane() {
        Label status = new Label("Ready"); ProgressBar bar = new ProgressBar(0); bar.setMaxWidth(Double.MAX_VALUE);
        Button start = new Button("Start simulated work");
        start.setOnAction(e -> {
            Task<Void> task = new Task<>() {
                @Override protected Void call() throws Exception {
                    for (int i=1; i<=STEPS; i++) {
                        if (isCancelled()) break;
                        Thread.sleep(STEP_MILLIS);
                        updateProgress(i, STEPS); updateMessage("Processing step " + i + " of " + STEPS);
                    }
                    return null;
                }
            };
            bar.progressProperty().bind(task.progressProperty()); status.textProperty().bind(task.messageProperty());
            start.setDisable(true);
            task.setOnSucceeded(ev -> progressDone(bar,status,start,"Complete."));
            task.setOnCancelled(ev -> progressDone(bar,status,start,"Cancelled."));
            task.setOnFailed(ev -> progressDone(bar,status,start,"Failed: " + task.getException()));
            Thread worker = new Thread(task, "week09-progress-task"); worker.setDaemon(true); worker.start();
        });
        return pane(note("LO3–LO4: updateProgress/updateMessage are the preferred Task-to-UI channel for progress. The controls bind to observable Task properties; no background thread touches a control."), bar, status, start);
    }

    private VBox servicePane() {
        Label status = new Label("Ready"); ProgressIndicator spinner = new ProgressIndicator(); spinner.setVisible(false);
        Button start = new Button("Sync (start/restart)"), cancel = new Button("Cancel"); cancel.setDisable(true);
        Service<String> service = new Service<>() {
            @Override protected Task<String> createTask() {
                return new Task<>() {
                    @Override protected String call() throws Exception {
                        for (int i=0; i<STEPS; i++) {
                            if (isCancelled()) return "Cancelled.";
                            Thread.sleep(STEP_MILLIS); updateProgress(i+1, STEPS); updateMessage("Sync step " + (i+1) + " / " + STEPS);
                        }
                        return "Synthetic sync completed.";
                    }
                };
            }
        };
        service.messageProperty().addListener((obs, old, value) -> { if (value != null && !value.isBlank()) status.setText(value); });
        start.setOnAction(e -> { service.restart(); spinner.setVisible(true); start.setDisable(true); cancel.setDisable(false); });
        cancel.setOnAction(e -> service.cancel());
        service.setOnSucceeded(e -> serviceDone(status,spinner,start,cancel,service.getValue()));
        service.setOnCancelled(e -> serviceDone(status,spinner,start,cancel,"Sync cancelled; start again to restart."));
        service.setOnFailed(e -> serviceDone(status,spinner,start,cancel,"Sync failed: " + service.getException()));
        return pane(note("LO2–LO4: Service creates a fresh Task when started or restarted. Cancellation is cooperative: the loop checks isCancelled and blocking work must respond to interruption."), new HBox(10,start,cancel), spinner, status);
    }
    private void finish(Label label, Button start, Button cancel, String message) {
        label.textProperty().unbind(); label.setText(message); start.setDisable(false); cancel.setDisable(true);
    }
    private void progressDone(ProgressBar bar, Label status, Button start, String message) {
        bar.progressProperty().unbind(); status.textProperty().unbind(); status.setText(message); start.setDisable(false);
    }
    private void serviceDone(Label status, ProgressIndicator spinner, Button start, Button cancel, String message) {
        status.setText(message); spinner.setVisible(false); start.setDisable(false); cancel.setDisable(true);
    }
    public static void main(String[] args) { launch(args); }
}
