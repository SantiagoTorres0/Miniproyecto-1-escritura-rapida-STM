package com.example.fasttyping.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/** handles scene switching in the application */
public class SceneManager {

    private static Stage primaryStage;

    /**
     * sets the main stage of the application
     */
    public static void setStage(Stage stage) {
        primaryStage = stage;
    }

    /**
     * loads and switches to another scene
     */
    // SceneManager - agrega el return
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