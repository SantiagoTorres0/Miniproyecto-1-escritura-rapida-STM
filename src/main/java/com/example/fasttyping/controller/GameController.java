package com.example.fasttyping.controller;

import com.example.fasttyping.model.WordLoader;
import com.example.fasttyping.model.ProgressManager;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import com.example.fasttyping.util.GameTimer;
import java.util.List;
import com.example.fasttyping.util.SceneManager;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

public class GameController {

/**Conects the JvaFx to the gamecontroller throgth the id of each element */
    @FXML private Label wordToWrite;
    @FXML private Label timer;
    @FXML private Label currentLevel;
    @FXML private Label lifesRemaining;
    @FXML private TextField wordLabel;

    /** Game varaibles */
    private WordLoader wordLoader;
    private ProgressManager progressManager;

    private List<String> currentWords;

    private int currentWordIndex;
    private int level;
    private int lives;

    private GameTimer timerLogic;
/** runs when openning the wondow*/
    @FXML
    public void initialize() {

        wordLoader      = new WordLoader();
        progressManager = new ProgressManager();

        level = 0;
        lives = 3;

        /** listens to ENTER key*/
        wordLabel.setOnKeyPressed((KeyEvent event) -> {
            if (event.getCode() == KeyCode.ENTER) {
                checkWord();
            }
        });

        startLevel(level);
    }

/** loads words for the level and starts*/
private void startLevel(int level) {

    currentWords     = wordLoader.getLevelWords(level);
    currentWordIndex = 0;

    currentLevel.setText("Level: " + (level + 1));
    lifesRemaining.setText("Lives: " + lives);

    /** stops previous timer if it exists */
    if (timerLogic != null) {
        timerLogic.stop();
    }

    /** timer for the entire level */
    timerLogic = new GameTimer(

            60, /** level time */

            /** updates timer label */
            () -> timer.setText("" + timerLogic.getTimeRemaining()),

            /** when time reaches zero */
            () -> gameOver()
    );

    timerLogic.start();

    showNextWord();
}

/** Tests if there are aby words left to show to thew player, if there are, it shows it. if not, the level is done*/
private void showNextWord() {

    if (currentWordIndex < currentWords.size()) {
        wordToWrite.setText(currentWords.get(currentWordIndex));
    } else {
        levelCompleted();
    }
}

/** checks if the tiped word is correct or calls gameover() whenever lives are equal 0*/
    @FXML
    private void checkWord() {

        String typed  = wordLabel.getText().trim();
        String target = currentWords.get(currentWordIndex);

        if (typed.equals(target)) {
            triggerCorrectFlash();
        }else {
            lives--;
            lifesRemaining.setText("Lives: " + lives);
            triggerErrorFlash();

            if (lives == 0) {
                gameOver();
                return;
            }
        }

        wordLabel.clear();
        wordLabel.requestFocus();/** it keeps the focus on the word label*/
    }

/** calls the method levelcompleted from progress manager, adds one to the variable level and starts the next level*/
private void levelCompleted() {

    progressManager.completeLevel(level);

    level++;

    if (level >= wordLoader.getLevelCount()) {

        victory();

    } else {

        startLevel(level);

    }

}

   /** calls game over whenever the playerś lives countdown to 0*/
   private void gameOver() {

       if (timerLogic != null) {
           timerLogic.stop();
       }

       SceneManager.switchScene("gameOverView.fxml");

   }
    private void victory() {

        if (timerLogic != null) {
            timerLogic.stop();
        }

        SceneManager.switchScene("victoryView.fxml");

    }
    private void triggerErrorFlash() {

        javafx.scene.shape.Rectangle flash = new javafx.scene.shape.Rectangle();
        flash.setFill(javafx.scene.paint.Color.RED);
        flash.setOpacity(0.35);

        Scene scene = wordLabel.getScene();
        flash.setWidth(scene.getWidth());
        flash.setHeight(scene.getHeight());

        StackPane root = (StackPane) scene.getRoot(); // ← StackPane, no VBox
        root.getChildren().add(flash);

        javafx.animation.FadeTransition ft = new javafx.animation.FadeTransition(
                Duration.millis(350), flash
        );
        ft.setFromValue(0.35);
        ft.setToValue(0.0);
        ft.setOnFinished(e -> root.getChildren().remove(flash));
        ft.play();
    }
    private void triggerCorrectFlash() {

        javafx.scene.shape.Rectangle flash = new javafx.scene.shape.Rectangle();
        flash.setFill(javafx.scene.paint.Color.GREEN);
        flash.setOpacity(0.35);

        Scene scene = wordLabel.getScene();
        flash.setWidth(scene.getWidth());
        flash.setHeight(scene.getHeight());

        StackPane root = (StackPane) scene.getRoot(); // ← StackPane, no VBox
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