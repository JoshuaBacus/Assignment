package com.example.passwordvalidator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private static final String FXML_FILE = "password-view.fxml";
    private static final String TITLE     = "Password Validation";
    private static final int    WIDTH     = 300;
    private static final int    HEIGHT    = 150;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getResource(FXML_FILE));
        Scene scene = new Scene(loader.load(), WIDTH, HEIGHT);

        stage.setTitle(TITLE);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}