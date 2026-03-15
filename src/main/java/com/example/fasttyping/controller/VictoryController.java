package com.example.fasttyping.controller;

import com.example.fasttyping.view.SceneManager;
import javafx.fxml.FXML;

/**
 * Controller for the Victory screen in Story Mode.
 * Displayed when the player completes all levels.
 * Provides options to play again or return to the main menu.
 *
 * @author Santiago
 * @version 1.0
 */
public class VictoryController {

    /**
     * Restarts Story Mode from the beginning.
     */
    @FXML
    private void playAgain() {
        SceneManager.switchScene("playView.fxml");
    }

    /**
     * Returns to the main menu.
     */
    @FXML
    private void backToMenu() {
        SceneManager.switchScene("mainMenuView.fxml");
    }
}
