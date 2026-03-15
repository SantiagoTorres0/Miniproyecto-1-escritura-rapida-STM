package com.example.fasttyping.controller;

import com.example.fasttyping.model.WordLoader;
import com.example.fasttyping.view.GameModeAdapter;
import com.example.fasttyping.view.SceneManager;
import com.example.fasttyping.util.GameTimer;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Controller for the Endless Mode game screen.
 * Words appear infinitely with no lives — the game ends when the timer
 * runs out or the player types a wrong word.
 *
 * <p>Difficulty increases every 5 correct words by reducing
 * the time per word by 5 seconds, down to a minimum of 5 seconds.</p>
 *
 * <p>Extends {@link GameModeAdapter} to implement the {@link com.example.fasttyping.view.IGameMode}
 * interface through the Adapter pattern.</p>
 *
 * @author Santiago
 * @version 1.0
 * @see GameModeAdapter
 */
public class EndlessController extends GameModeAdapter {

    /** Label that displays the word the player must type. */
    @FXML private Label wordToWrite;

    /** Label that displays the current score. */
    @FXML private Label scoreLabel;

    /** Label that displays words per minute. */
    @FXML private Label wpmLabel;

    /** Label that displays the remaining time for the current word. */
    @FXML private Label timerLabel;

    /** Text field where the player types words. */
    @FXML private TextField wordInput;

    /** Loads words from the word bank file. */
    private WordLoader wordLoader;

    /** Timer that counts down for each word. */
    private GameTimer gameTimer;

    /** Full list of words loaded from the word bank. */
    private List<String> words;

    /** Remaining words that haven't been shown yet in the current cycle. */
    private List<String> remainingWords;

    /** Number of correct words typed by the player. */
    private int score;

    /** Timestamp of when the game started, used to calculate WPM. */
    private long startTime;

    /**
     * Seconds allowed per word. Starts at 20 and decreases
     * by 5 every 5 correct answers, minimum 5.
     */
    private int SECONDS_PER_WORD = 20;

    /**
     * Initializes the endless mode when the FXML is loaded.
     * Loads the word bank, shuffles words, resets score,
     * shows the first word, and sets up the ENTER key listener.
     */
    @Override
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

    /**
     * Resets the remaining words list by copying and shuffling
     * the full word bank. Called when all words have been shown.
     */
    private void resetWords() {
        remainingWords = new ArrayList<>(words);
        Collections.shuffle(remainingWords);
    }

    /**
     * Displays the next word to the player.
     * If the remaining words list is empty, reshuffles the full bank.
     * Also starts the per-word countdown timer.
     */
    @Override
    public void showNextWord() {
        if (remainingWords.isEmpty()) {
            resetWords();
        }
        wordToWrite.setText(remainingWords.remove(0));
        startTimer();
    }

    /**
     * Starts the countdown timer for the current word.
     * Stops any previously running timer before starting a new one.
     * When time runs out, {@link #checkWord()} is called automatically.
     */
    private void startTimer() {
        if (gameTimer != null) {
            gameTimer.stop();
        }

        gameTimer = new GameTimer(
                SECONDS_PER_WORD,
                () -> Platform.runLater(() ->
                        timerLabel.setText("Time: " + gameTimer.getTimeRemaining())
                ),
                () -> Platform.runLater(() ->
                        checkWord()
                )
        );

        gameTimer.start();
    }

    /**
     * Validates the word typed by the player against the target word.
     * On correct input: increments score, updates WPM, reduces time if milestone reached,
     * and shows the next word.
     * On incorrect input: triggers a red flash and then calls {@link #gameOver()}.
     */
    @Override
    public void checkWord() {
        String typed  = wordInput.getText().trim();
        String target = wordToWrite.getText();

        if (typed.equals(target)) {
            score++;
            scoreLabel.setText("Score: " + score);
            updateWPM();

            if (score % 5 == 0 && SECONDS_PER_WORD > 5) {
                SECONDS_PER_WORD -= 5;
            }

            showNextWord();
        } else {
            triggerErrorFlash();
        }

        wordInput.clear();
        wordInput.requestFocus();
    }

    /**
     * Calculates and updates the words per minute label.
     * Based on elapsed time since the game started and total correct words.
     */
    private void updateWPM() {
        long currentTime = System.currentTimeMillis();
        double minutes = (currentTime - startTime) / 60000.0;
        if (minutes > 0) {
            int wpm = (int) (score / minutes);
            wpmLabel.setText("WPM: " + wpm);
        }
    }

    /**
     * Handles game over state.
     * Stops the timer, disables input, and navigates to the Give Up screen
     * passing the final score.
     */
    @Override
    @FXML
    public void gameOver() {
        gameTimer.stop();
        wordInput.setDisable(true);

        GiveUpController c = SceneManager.switchScene("giveUpView.fxml");
        if (c != null) {
            c.setResults(score);
        }
    }

    /**
     * Displays a red flash overlay that fades out over 350ms.
     * After the animation completes, calls {@link #gameOver()}.
     */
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
            gameOver();
        });
        ft.play();
    }
}
