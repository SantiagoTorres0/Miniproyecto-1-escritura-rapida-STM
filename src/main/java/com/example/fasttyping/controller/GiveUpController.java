package com.example.fasttyping.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import com.example.fasttyping.view.SceneManager;

/**
 * Controller for the Give Up / Results screen in Endless Mode.
 * Displays the final score achieved by the player and provides
 * options to play again or return to the main menu.
 *
 * @author Santiago
 * @version 1.0
 */
public class GiveUpController {

    /** Label that displays the final score. */
    @FXML private Label scoreLabel;

    /**
     * Sets the final score on the results screen.
     * Called from {@link EndlessController} before switching to this scene.
     *
     * @param score the final score achieved by the player
     */
    public void setResults(int score) {
        scoreLabel.setText("Score: " + score);
    }

    /**
     * Restarts Endless Mode.
     */
    @FXML
    private void retry() {
        SceneManager.switchScene("endlessView.fxml");
    }

    /**
     * Returns to the main menu.
     */
    @FXML
    private void goToMenu() {
        SceneManager.switchScene("mainMenuView.fxml");
    }
}
