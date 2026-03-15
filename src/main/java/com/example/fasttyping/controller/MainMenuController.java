package com.example.fasttyping.controller;

import com.example.fasttyping.view.SceneManager;
import javafx.fxml.FXML;

/**
 * Controller for the Main Menu screen.
 * Handles navigation to Story Mode, Endless Mode, and application exit.
 *
 * @author Santiago
 * @version 1.0
 */
public class MainMenuController {

    /**
     * Navigates to Story Mode.
     * Loads the play view where the player types words level by level.
     */
    @FXML
    private void startStoryMode() {
        SceneManager.switchScene("playView.fxml");
    }

    /**
     * Navigates to Endless Mode.
     * Loads the endless view where words appear infinitely.
     */
    @FXML
    private void startEndlessMode() {
        SceneManager.switchScene("endlessView.fxml");
    }

    /**
     * Closes the application.
     */
    @FXML
    private void exitGame() {
        System.exit(0);
    }
}
