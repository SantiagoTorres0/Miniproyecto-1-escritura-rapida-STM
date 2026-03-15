package com.example.fasttyping;

import com.example.fasttyping.view.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Entry point of the Fast Typing Game application.
 *
 * <p>Initializes the primary JavaFX stage, registers it with {@link SceneManager},
 * and loads the main menu as the first scene.</p>
 *
 * @author Santiago
 * @version 1.0
 */
public class Main extends Application {

    /**
     * Called by JavaFX to start the application.
     * Registers the stage and loads the main menu.
     *
     * @param stage the primary stage provided by JavaFX
     */
    @Override
    public void start(Stage stage) {
        SceneManager.setStage(stage);
        SceneManager.switchScene("mainMenuView.fxml");
        stage.setTitle("Fast Typing Game");
    }

    /**
     * Main method — launches the JavaFX application.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        launch();
    }
}
