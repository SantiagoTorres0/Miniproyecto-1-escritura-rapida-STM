package com.example.fasttyping.view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Utility class that handles all scene transitions in the application.
 *
 * <p>Holds a static reference to the primary {@link Stage} so that any
 * controller can trigger a scene switch without needing direct access
 * to the stage.</p>
 *
 * <p>Usage:</p>
 * <pre>
 *   SceneManager.setStage(primaryStage); // called once in Main
 *   SceneManager.switchScene("mainMenuView.fxml");
 *
 *   // with controller access:
 *   GameOverController c = SceneManager.switchScene("gameOverView.fxml");
 *   c.setLevel(level);
 * </pre>
 *
 * @author Santiago
 * @version 1.0
 */
public class SceneManager {

    /** The primary stage of the application. Set once at startup. */
    private static Stage primaryStage;

    /**
     * Registers the primary stage so SceneManager can control scene switching.
     * Must be called once in {@link com.example.fasttyping.Main#start(Stage)}.
     *
     * @param stage the primary JavaFX stage
     */
    public static void setStage(Stage stage) {
        primaryStage = stage;
    }

    /**
     * Loads an FXML file, sets it as the current scene, and returns its controller.
     *
     * <p>The FXML file must be located in:
     * {@code /com/example/fasttyping/}</p>
     *
     * @param <T>      the type of the controller associated with the FXML
     * @param fxmlFile the name of the FXML file (e.g. {@code "mainMenuView.fxml"})
     * @return the controller instance of the loaded scene, or {@code null} if loading fails
     */
    public static <T> T switchScene(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    SceneManager.class.getResource("/com/example/fasttyping/" + fxmlFile)
            );
            Parent root = loader.load();
            primaryStage.setScene(new Scene(root));
            primaryStage.show();
            return loader.getController();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
