package edu.portfolio.week06;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/** Loads the view from classpath FXML, keeping layout separate from Java behavior. */
public final class FxmlFormApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(FxmlFormApp.class.getResource("/edu/portfolio/week06/demo-form.fxml"));
        Scene scene = new Scene(loader.load(), 480, 360);
        var stylesheet = FxmlFormApp.class.getResource("/edu/portfolio/week06/app.css");
        if (stylesheet != null) scene.getStylesheets().add(stylesheet.toExternalForm());
        stage.setTitle("JavaFX Foundations — FXML Form");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}
