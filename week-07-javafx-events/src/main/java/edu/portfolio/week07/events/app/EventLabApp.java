package edu.portfolio.week07.events.app;

import edu.portfolio.week07.events.domain.PlayerPosition;
import edu.portfolio.week07.events.domain.PlayerPosition.Direction;
import edu.portfolio.week07.events.event.LoginSuccessEvent;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

/** Week 7 event-handling portfolio lab. */
public final class EventLabApp extends Application {
    private static final double BOARD_WIDTH = 460;
    private static final double BOARD_HEIGHT = 240;
    private static final double PLAYER_RADIUS = 13;
    private static final double STEP = 15;

    @Override
    public void start(Stage stage) {
        TabPane tabs = new TabPane(
                tab("Propagation", propagationTab()),
                tab("Mouse + keys", inputTab()),
                tab("Drag + drop", dragTab()),
                tab("Custom event", customEventTab()));
        Label heading = new Label("JavaFX Event Lab · Week 7");
        heading.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");
        Label subtitle = new Label("Explore event sources, propagation phases, transfer data, and typed events.");
        VBox shell = new VBox(14, heading, subtitle, tabs);
        shell.setPadding(new Insets(22));
        shell.setStyle("-fx-background-color: #f5f7fb;");
        stage.setTitle("Week 7 — JavaFX Event Lab");
        stage.setScene(new Scene(shell, 760, 620));
        stage.show();
    }

    private javafx.scene.Node propagationTab() {
        Label explanation = new Label("Click the button. A filter captures at the root; target and root handlers run during bubbling. Toggle consumption to stop the click in the filter.");
        explanation.setWrapText(true);
        CheckBox consume = new CheckBox("Consume click in the root capture filter");
        Button button = new Button("Click to trace propagation");
        Label status = new Label("Ready — click the button to see the path.");
        TextArea log = new TextArea();
        log.setEditable(false);
        log.setPrefRowCount(8);
        VBox root = new VBox(12, explanation, consume, button, status, new Label("Event trace (oldest first):"), log);
        root.setPadding(new Insets(18));
        root.addEventFilter(MouseEvent.MOUSE_CLICKED, event -> {
            append(log, "[CAPTURE FILTER] Root observed click before the target.");
            if (consume.isSelected()) {
                event.consume();
                status.setText("Consumed in capture phase: target and bubble handlers do not run.");
                append(log, "[CONSUMED] Propagation stopped here.");
            }
        });
        button.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
            append(log, "[TARGET HANDLER] Button received the click.");
            status.setText("Target handler ran; see trace for bubbling phase.");
        });
        root.addEventHandler(MouseEvent.MOUSE_CLICKED, event ->
                append(log, "[BUBBLE HANDLER] Event reached the root while bubbling."));
        button.setOnAction(event -> {
            append(log, "[ACTION] Button action fired (separate from the mouse-click trace). ");
            if (!consume.isSelected()) status.setText("Action event handled independently of mouse propagation.");
        });
        return root;
    }

    private javafx.scene.Node inputTab() {
        Label instructions = new Label("Move the mouse over the board to read local coordinates. Click the board, then use arrow keys to move the circle. Focus stays on this focusable board.");
        instructions.setWrapText(true);
        Label coordinates = new Label("Mouse: (—, —)");
        Label positionLabel = new Label("Player: (230, 120)");
        Pane board = new Pane();
        board.setPrefSize(BOARD_WIDTH, BOARD_HEIGHT);
        board.setMinSize(BOARD_WIDTH, BOARD_HEIGHT);
        board.setMaxSize(BOARD_WIDTH, BOARD_HEIGHT);
        board.setStyle("-fx-background-color: white; -fx-border-color: #9aa7b7; -fx-border-width: 1;");
        board.setFocusTraversable(true);
        board.setAccessibleText("Arrow-key movement area");
        PlayerPosition[] position = {new PlayerPosition(BOARD_WIDTH / 2, BOARD_HEIGHT / 2)};
        Circle player = new Circle(position[0].x(), position[0].y(), PLAYER_RADIUS, Color.DODGERBLUE);
        board.getChildren().add(player);
        board.setOnMouseMoved(event -> coordinates.setText(String.format("Mouse: (%.1f, %.1f)", event.getX(), event.getY())));
        board.setOnMouseClicked(event -> {
            board.requestFocus();
            coordinates.setText(String.format("Clicked: (%.1f, %.1f) · board focused", event.getX(), event.getY()));
        });
        board.setOnKeyPressed(event -> {
            Direction direction = switch (event.getCode()) {
                case UP -> Direction.UP;
                case DOWN -> Direction.DOWN;
                case LEFT -> Direction.LEFT;
                case RIGHT -> Direction.RIGHT;
                default -> null;
            };
            if (direction != null) {
                position[0] = position[0].move(direction, STEP, PLAYER_RADIUS, PLAYER_RADIUS,
                        BOARD_WIDTH - PLAYER_RADIUS, BOARD_HEIGHT - PLAYER_RADIUS);
                player.setCenterX(position[0].x());
                player.setCenterY(position[0].y());
                positionLabel.setText(String.format("Player: (%.0f, %.0f) · %s", position[0].x(), position[0].y(), event.getCode()));
                event.consume();
            }
        });
        VBox content = new VBox(12, instructions, coordinates, board, positionLabel);
        content.setPadding(new Insets(18));
        content.setAlignment(Pos.TOP_LEFT);
        return content;
    }

    private javafx.scene.Node dragTab() {
        Label instructions = new Label("Drag the card onto the target. The source puts a text payload on the Dragboard; the target advertises MOVE, gives hover feedback, and confirms the accepted drop.");
        instructions.setWrapText(true);
        Label card = new Label("Task card · Review event trace");
        card.setPadding(new Insets(12));
        card.setStyle("-fx-background-color: #315c9b; -fx-text-fill: white; -fx-background-radius: 6; -fx-font-weight: bold;");
        Label dropped = new Label("Drop a task here");
        StackPane target = new StackPane(dropped);
        target.setPrefSize(360, 160);
        target.setStyle("-fx-background-color: #e6ebf2; -fx-border-color: #74849a; -fx-border-width: 2; -fx-border-style: segments(8, 5);");
        Label outcome = new Label("No drop yet.");
        card.setOnDragDetected(event -> {
            Dragboard dragboard = card.startDragAndDrop(TransferMode.MOVE);
            ClipboardContent content = new ClipboardContent();
            content.putString("Review event trace");
            dragboard.setContent(content);
            event.consume();
        });
        target.setOnDragOver(event -> {
            if (event.getGestureSource() != target && event.getDragboard().hasString()) {
                event.acceptTransferModes(TransferMode.MOVE);
            }
            event.consume();
        });
        target.setOnDragEntered(event -> {
            if (event.getGestureSource() != target && event.getDragboard().hasString()) {
                target.setStyle("-fx-background-color: #ccebd7; -fx-border-color: #318457; -fx-border-width: 3;");
            }
        });
        target.setOnDragExited(event -> target.setStyle("-fx-background-color: #e6ebf2; -fx-border-color: #74849a; -fx-border-width: 2; -fx-border-style: segments(8, 5);"));
        target.setOnDragDropped(event -> {
            Dragboard dragboard = event.getDragboard();
            boolean success = dragboard.hasString();
            if (success) {
                dropped.setText("Done: " + dragboard.getString());
                outcome.setText("Drop accepted using TransferMode.MOVE.");
            } else {
                outcome.setText("Drop rejected: no string payload.");
            }
            event.setDropCompleted(success);
            event.consume();
        });
        VBox content = new VBox(18, instructions, card, target, outcome);
        content.setAlignment(Pos.TOP_CENTER);
        content.setPadding(new Insets(18));
        return content;
    }

    private javafx.scene.Node customEventTab() {
        Label instructions = new Label("The action button validates only that a name is present, then fires LoginSuccessEvent on the view root. A separate listener handles the event; no network login or persistence occurs.");
        instructions.setWrapText(true);
        TextField username = new TextField();
        username.setPromptText("Enter a demo name");
        username.setMaxWidth(300);
        Button submit = new Button("Fire login success event");
        Label status = new Label("Enter a name to begin.");
        TextArea log = new TextArea();
        log.setEditable(false);
        log.setPrefRowCount(5);
        VBox root = new VBox(12, instructions, username, submit, status, new Label("Independent event listeners:"), log);
        root.setPadding(new Insets(18));
        submit.setOnAction(action -> {
            if (username.getText() == null || username.getText().isBlank()) {
                status.setText("A non-blank name is required; no event was fired.");
            } else {
                root.fireEvent(new LoginSuccessEvent(username.getText()));
            }
        });
        root.addEventHandler(LoginSuccessEvent.LOGIN_SUCCESS, event -> {
            status.setText("Welcome, " + event.getUsername() + "! (demo only)");
            append(log, "[WELCOME LISTENER] Prepared greeting for " + event.getUsername());
            username.clear();
        });
        root.addEventHandler(LoginSuccessEvent.LOGIN_SUCCESS, event ->
                append(log, "[AUDIT LISTENER] Received event type " + event.getEventType().getName()));
        return root;
    }

    private static Tab tab(String title, javafx.scene.Node content) {
        Tab tab = new Tab(title, content);
        tab.setClosable(false);
        return tab;
    }

    private static void append(TextArea area, String message) {
        area.appendText(message + System.lineSeparator());
        area.positionCaret(area.getLength());
    }

    public static void main(String[] args) { launch(args); }
}
