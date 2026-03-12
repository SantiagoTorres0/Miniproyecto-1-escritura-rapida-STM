package com.example.fasttyping;

import com.example.fasttyping.util.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

/** entry point of the application */
public class Main extends Application {

    @Override
    public void start(Stage stage) {

        /** registers the primary stage so SceneManager can control it */
        SceneManager.setStage(stage);

        /** loads the first scene (main menu) */
        SceneManager.switchScene("mainMenuView.fxml");

        stage.setTitle("Fast Typing Game");
    }

    public static void main(String[] args) {
        launch();
    }
}