package com.example.fasttyping.controller;

import com.example.fasttyping.model.WordLoader;
import com.example.fasttyping.util.SceneManager;
import com.example.fasttyping.util.GameTimer;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EndlessController {

    @FXML
    private Label wordToWrite;
    @FXML
    private Label scoreLabel;
    @FXML
    private Label wpmLabel;
    @FXML
    private Label timerLabel;
    @FXML
    private TextField wordInput;

    private WordLoader wordLoader;
    private GameTimer gameTimer;

    private List<String> words;
    private List<String> remainingWords;

    private int score;
    private long startTime;

    private static final int SECONDS_PER_WORD = 6; /** You can change the time that will be used for each word here*/

    @FXML
    public void initialize() {

        wordLoader = new WordLoader();
        words = wordLoader.getWordBank();
        resetWords();

        score = 0;
        startTime = System.currentTimeMillis();

        showNextWord();

        wordInput.setOnKeyPressed((KeyEvent event) -> {
            if (event.getCode() == KeyCode.ENTER) {
                checkWord();
            }
        });
    }

    private void resetWords() {
        remainingWords = new ArrayList<>(words);
        Collections.shuffle(remainingWords);
    }

    private void showNextWord() {
        if (remainingWords.isEmpty()) {
            resetWords();
        }

        wordToWrite.setText(remainingWords.remove(0));

        startTimer(); // ← arranca timer para cada palabra
    }

    private void startTimer() {

        // detiene el timer anterior si existe
        if (gameTimer != null) {
            gameTimer.stop();
        }

        gameTimer = new GameTimer(
                SECONDS_PER_WORD,
                () -> Platform.runLater(() ->
                        timerLabel.setText("Time: " + gameTimer.getTimeRemaining())
                ),
                () -> Platform.runLater(() ->
                        gameOver() // ← se acaba el tiempo = game over
                )
        );

        gameTimer.start();
    }

    private void checkWord() {

        String typed = wordInput.getText().trim();
        String target = wordToWrite.getText();

        if (typed.equals(target)) {
            score++;
            scoreLabel.setText("Score: " + score);
            updateWPM();
            showNextWord();
        } else {
            triggerErrorFlash();
        }

        wordInput.clear();
        wordInput.requestFocus();
    }

    private void updateWPM() {
        long currentTime = System.currentTimeMillis();
        double minutes = (currentTime - startTime) / 60000.0;
        if (minutes > 0) {
            int wpm = (int) (score / minutes);
            wpmLabel.setText("WPM: " + wpm);
        }
    }
@FXML
    private void gameOver() {
        gameTimer.stop();
        wordInput.setDisable(true);
        GiveUpController c = SceneManager.switchScene("giveUpView.fxml");
        if (c != null) {
            c.setResults(score);
        }

    }

    private void triggerErrorFlash() {

        StackPane root = (StackPane) wordInput.getScene().getRoot();

        javafx.scene.shape.Rectangle flash = new javafx.scene.shape.Rectangle();
        flash.setFill(javafx.scene.paint.Color.RED);
        flash.setOpacity(0.35);

        flash.widthProperty().bind(root.widthProperty());
        flash.heightProperty().bind(root.heightProperty());

        root.getChildren().add(flash);

        javafx.animation.FadeTransition ft = new javafx.animation.FadeTransition(
                Duration.millis(350), flash
        );
        ft.setFromValue(0.35);
        ft.setToValue(0.0);
        ft.setOnFinished(e -> {
            flash.widthProperty().unbind();
            flash.heightProperty().unbind();
            root.getChildren().remove(flash);
            gameOver(); // ← AQUÍ, después del flash
        });
        ft.play();
    }
}