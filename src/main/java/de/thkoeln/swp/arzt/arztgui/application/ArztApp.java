package de.thkoeln.swp.arzt.arztgui.application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class ArztApp extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader viewLoader = new FXMLLoader(getClass().getResource("/fxml/arzt.fxml"));
        Parent content = viewLoader.load();
        primaryStage.setTitle("SWP - ABC - Arzt");
        primaryStage.setScene(new Scene(content));
        primaryStage.show();
    }
}
