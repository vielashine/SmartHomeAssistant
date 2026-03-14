package com.example.smarthomeassistant;

import com.example.smarthomeassistant.gui.MainDashboard;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        MainDashboard dashboard = new MainDashboard();
        dashboard.showDashboard(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}