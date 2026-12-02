package edu.portfolio.week10.university.app;

import edu.portfolio.week10.university.controller.MainController;
import edu.portfolio.week10.university.service.DaoProvider;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public final class UniversityApp extends Application {
    private MainController controller;
    @Override public void start(Stage stage) throws Exception {
        FXMLLoader loader=new FXMLLoader(getClass().getResource("/edu/portfolio/week10/university/main-view.fxml"));
        Scene scene=new Scene(loader.load(),1000,680);
        controller=loader.getController(); controller.setDao(DaoProvider.create());
        stage.setTitle("University Management System — Week 10"); stage.setMinWidth(840); stage.setMinHeight(560); stage.setScene(scene); stage.show();
        controller.startHeartbeat();
    }
    @Override public void stop() { if(controller!=null) controller.shutdown(); }
    public static void main(String[] args) { launch(args); }
}
