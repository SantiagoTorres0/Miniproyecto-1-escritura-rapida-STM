package com.example.fasttyping.controller;

import com.example.fasttyping.util.SceneManager;
import javafx.fxml.FXML;

/** controls the game over screen */
public class GameOverController {

    /** restart the game */
    @FXML
    private void retryGame() {

        SceneManager.switchScene("playView.fxml");

    }

    /** return to main menu */
    @FXML
    private void backToMenu() {

        SceneManager.switchScene("mainMenuView.fxml");

    }

}