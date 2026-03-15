package com.example.fasttyping.controller;

import com.example.fasttyping.model.WordLoader;
import com.example.fasttyping.model.ProgressManager;
import com.example.fasttyping.view.GameModeAdapter;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import com.example.fasttyping.util.GameTimer;
import java.util.List;
import com.example.fasttyping.view.SceneManager;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

/**
 * Controller for the Story Mode game screen.
 * Manages word progression, lives, timer, level transitions,
 * and visual feedback for the player.
 *
 * <p>Extends {@link GameModeAdapter} to implement the {@link com.example.fasttyping.view.IGameMode}
 * interface through the Adapter pattern.</p>
 *
 * @author Santiago
 * @version 1.0
 * @see GameModeAdapter
 */
public class GameController extends GameModeAdapter {

    /** Label that displays the word the player must type. */
    @FXML private Label wordToWrite;

    /** Label that displays the remaining time for the current level. */
    @FXML private Label timer;

    /** Label that displays the current level number. */
    @FXML private Label currentLevel;

    /** Label that displays the remaining lives. */
    @FXML private Label lifesRemaining;

    /** Text field where the player types words. */
    @FXML private TextField wordLabel;

    /** Loads words from file for both story and endless modes. */
    private WordLoader wordLoader;

    /** Manages and persists player level progress. */
    private ProgressManager progressManager;

    /** List of words for the current level. */
    private List<String> currentWords;

    /** Index of the current word being displayed. */
    private int currentWordIndex;

    /** Current level number (0-based). */
    private int level;

    /** Number of lives remaining. */
    private int lives;

    /** Timer that counts down each level. */
    private GameTimer timerLogic;

    /**
     * Initializes the game when the FXML is loaded.
     * Sets up the word loader, progress manager, starting level,
     * lives, and ENTER key listener.
     */
    @Override
    @FXML
    public void initialize() {
        wordLoader      = new WordLoader();
        progressManager = new ProgressManager();
        level = 0;
        lives = 3;

        wordLabel.setOnKeyPressed((KeyEvent event) -> {
            if (event.getCode() == KeyCode.ENTER) {
                checkWord();
            }
        });

        startLevel(level);
    }

    /**
     * Loads the words for the given level, resets the word index,
     * updates the UI labels, starts the countdown timer, and shows the first word.
     *
     * @param level the level index to start (0-based)
     */
    private void startLevel(int level) {
        currentWords     = wordLoader.getLevelWords(level);
        currentWordIndex = 0;

        currentLevel.setText("Level: " + (level + 1));
        lifesRemaining.setText("Lives: " + lives);

        if (timerLogic != null) {
            timerLogic.stop();
        }

        timerLogic = new GameTimer(
                60,
                () -> timer.setText("" + timerLogic.getTimeRemaining()),
                () -> gameOver()
        );

        timerLogic.start();
        showNextWord();
    }

    /**
     * Displays the next word in the current level.
     * If all words have been typed, triggers level completion.
     */
    @Override
    public void showNextWord() {
        if (currentWordIndex < currentWords.size()) {
            wordToWrite.setText(currentWords.get(currentWordIndex));
        } else {
            levelCompleted();
        }
    }

    /**
     * Validates the word typed by the player against the target word.
     * On correct input: triggers a green flash and advances to the next word.
     * On incorrect input: decrements lives, triggers a red flash,
     * and calls {@link #gameOver()} if lives reach zero.
     */
    @Override
    @FXML
    public void checkWord() {
        String typed  = wordLabel.getText().trim();
        String target = currentWords.get(currentWordIndex);

        if (typed.equals(target)) {
            triggerCorrectFlash();
        } else {
            lives--;
            lifesRemaining.setText("Lives: " + lives);
            triggerErrorFlash();

            if (lives == 0) {
                gameOver();
                return;
            }
        }

        wordLabel.clear();
        wordLabel.requestFocus();
    }

    /**
     * Called when the player completes all words in a level.
     * Saves progress and advances to the next level.
     * If all levels are completed, triggers victory.
     */
    private void levelCompleted() {
        progressManager.completeLevel(level);
        level++;

        if (level >= wordLoader.getLevelCount()) {
            victory();
        } else {
            startLevel(level);
        }
    }

    /**
     * Handles game over state.
     * Stops the timer and navigates to the Game Over screen,
     * passing the level reached.
     */
    @Override
    public void gameOver() {
        if (timerLogic != null) timerLogic.stop();

        GameOverController c = SceneManager.switchScene("gameOverView.fxml");
        if (c != null) {
            c.setLevel(level);
        }
    }

    /**
     * Handles victory state.
     * Stops the timer and navigates to the Victory screen.
     */
    private void victory() {
        if (timerLogic != null) {
            timerLogic.stop();
        }
        SceneManager.switchScene("victoryView.fxml");
    }

    /**
     * Displays a red flash overlay on the screen to indicate an incorrect word.
     * The flash fades out over 350 milliseconds.
     */
    private void triggerErrorFlash() {
        javafx.scene.shape.Rectangle flash = new javafx.scene.shape.Rectangle();
        flash.setFill(javafx.scene.paint.Color.RED);
        flash.setOpacity(0.35);

        Scene scene = wordLabel.getScene();
        flash.setWidth(scene.getWidth());
        flash.setHeight(scene.getHeight());

        StackPane root = (StackPane) scene.getRoot();
        root.getChildren().add(flash);

        javafx.animation.FadeTransition ft = new javafx.animation.FadeTransition(
                Duration.millis(350), flash
        );
        ft.setFromValue(0.35);
        ft.setToValue(0.0);
        ft.setOnFinished(e -> root.getChildren().remove(flash));
        ft.play();
    }

    /**
     * Displays a green flash overlay on the screen to indicate a correct word.
     * The flash fades out over 350 milliseconds, then advances to the next word.
     */
    private void triggerCorrectFlash() {
        javafx.scene.shape.Rectangle flash = new javafx.scene.shape.Rectangle();
        flash.setFill(javafx.scene.paint.Color.GREEN);
        flash.setOpacity(0.35);

        Scene scene = wordLabel.getScene();
        flash.setWidth(scene.getWidth());
        flash.setHeight(scene.getHeight());

        StackPane root = (StackPane) scene.getRoot();
        root.getChildren().add(flash);

        javafx.animation.FadeTransition ft = new javafx.animation.FadeTransition(
                Duration.millis(350), flash
        );
        ft.setFromValue(0.35);
        ft.setToValue(0.0);
        ft.setOnFinished(e -> root.getChildren().remove(flash));
        ft.play();
        currentWordIndex++;
        showNextWord();
    }
}
