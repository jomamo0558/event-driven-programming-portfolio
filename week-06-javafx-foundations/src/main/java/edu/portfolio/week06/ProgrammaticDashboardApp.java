package edu.portfolio.week06;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

/** A code-built dashboard showing Stage → Scene → Node composition and event handling. */
public final class ProgrammaticDashboardApp extends Application {
    @Override
    public void start(Stage stage) {
        Label header = new Label("Week 6 · JavaFX foundations");
        header.setTextFill(Color.WHITE);
        header.setFont(Font.font(18));
        HBox topBar = new HBox(header);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(16, 22, 16, 22));
        topBar.setStyle("-fx-background-color: #18324b;");

        VBox navigation = new VBox(10);
        navigation.setPadding(new Insets(18));
        navigation.setPrefWidth(165);
        navigation.setStyle("-fx-background-color: #edf2f7;");
        navigation.getChildren().addAll(new Label("DEMO MENU"), new Button("Overview"), new Button("Layouts"), new Button("Threading"));

        GridPane cards = new GridPane();
        cards.setHgap(14);
        cards.setVgap(14);
        cards.setPadding(new Insets(24));
        cards.add(card("Stage", "Top-level window"), 0, 0);
        cards.add(card("Scene", "Content container"), 1, 0);
        cards.add(card("Node", "Visible UI element"), 0, 1);
        Label message = new Label("Select the action to update this Node on the JavaFX Application Thread.");
        Button action = new Button("Run UI action");
        action.setOnAction(event -> {
            message.setText("Handled on: " + Thread.currentThread().getName());
            System.out.println("UI action handled on: " + Thread.currentThread().getName());
        });
        VBox content = new VBox(16, new Label("Programmatic layout"), cards, action, message);
        content.setPadding(new Insets(12));
        BorderPane root = new BorderPane(content, topBar, null, null, navigation);

        stage.setTitle("JavaFX Foundations — Programmatic");
        stage.setScene(new Scene(root, 780, 500));
        stage.show();
    }

    private VBox card(String title, String detail) {
        Label heading = new Label(title);
        heading.setStyle("-fx-font-size: 19px; -fx-font-weight: bold; -fx-text-fill: #18324b;");
        VBox card = new VBox(8, heading, new Label(detail));
        card.setPadding(new Insets(18));
        card.setPrefWidth(205);
        card.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8;");
        return card;
    }

    public static void main(String[] args) { launch(args); }
}
