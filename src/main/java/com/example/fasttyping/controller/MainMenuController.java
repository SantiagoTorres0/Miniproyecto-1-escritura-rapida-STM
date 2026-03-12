package com.example.fasttyping.controller;

import com.example.fasttyping.util.SceneManager;
import javafx.fxml.FXML;

/** controls the main menu buttons */
public class MainMenuController {

    /** starts story mode */
    @FXML
    private void startStoryMode() {

        SceneManager.switchScene("playView.fxml");

    }

    /** starts endless mode */
    @FXML
    private void startEndlessMode() {

        SceneManager.switchScene("endlessView.fxml");

    }

    /** closes the game */
    @FXML
    private void exitGame() {

        System.exit(0);

    }

}