package com.example.fasttyping.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import com.example.fasttyping.util.SceneManager;

public class GiveUpController {

    @FXML private Label scoreLabel;

    @FXML

    // GiveUpController - recibe el score
    public void setResults(int score) {
        scoreLabel.setText("Score: " + score);
    }

    @FXML
    private void retry() {
        SceneManager.switchScene("endlessView.fxml");
    }

    @FXML
    private void goToMenu() {
        SceneManager.switchScene("mainMenuView.fxml");
    }
}