package com.example.fasttyping.controller;

import com.example.fasttyping.view.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 * Controller for the Game Over screen in Story Mode.
 * Displays the level the player reached and provides options
 * to retry or return to the main menu.
 *
 * @author Santiago
 * @version 1.0
 */
public class GameOverController {

    /** Label that displays the level the player reached. */
    @FXML private Label levelReached;

    /**
     * Sets the level label on the Game Over screen.
     * Converts from 0-based index to 1-based display.
     *
     * @param level the 0-based level index the player reached
     */
    public void setLevel(int level) {
        levelReached.setText("Level " + (level + 1));
    }

    /**
     * Restarts Story Mode from the beginning.
     */
    @FXML
    private void retryGame() {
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
