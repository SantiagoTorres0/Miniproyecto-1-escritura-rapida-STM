package com.example.fasttyping.view;

/**
 * Interface that defines the contract for all game modes in the application.
 * Any class that represents a playable game mode must implement these methods.
 *
 * <p>This interface is part of the Adapter design pattern used in this project.
 * {@link GameModeAdapter} provides default empty implementations,
 * and concrete controllers override only what they need.</p>
 *
 * @author Santiago
 * @version 1.0
 */
public interface IGameMode {

    /**
     * Initializes the game mode.
     * Called automatically by JavaFX when the associated FXML is loaded.
     */
    void initialize();

    /**
     * Validates the word currently typed by the player.
     * Handles both correct and incorrect input logic.
     */
    void checkWord();

    /**
     * Handles the game over state.
     * Stops timers and navigates to the appropriate screen.
     */
    void gameOver();

    /**
     * Displays the next word for the player to type.
     * Handles end-of-list logic depending on the game mode.
     */
    void showNextWord();
}
