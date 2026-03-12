package com.example.fasttyping.controller;

import com.example.fasttyping.util.SceneManager;
import javafx.fxml.FXML;

/** controls the victory screen */
public class VictoryController {

    /** restarts the game */
    @FXML
    private void playAgain() {

        SceneManager.switchScene("playView.fxml");

    }

    /** returns to main menu */
    @FXML
    private void backToMenu() {

        SceneManager.switchScene("mainMenuView.fxml");

    }

}