package com.example.fasttyping.view;

/**
 * Abstract adapter class that provides default empty implementations
 * of the {@link IGameMode} interface.
 *
 * <p>This class is part of the Adapter design pattern. Instead of forcing
 * every controller to implement all methods of {@link IGameMode},
 * controllers can extend this class and only override the methods they need.</p>
 *
 * <p>Current implementations:</p>
 * <ul>
 *   <li>{@code GameController} - Story mode</li>
 *   <li>{@code EndlessController} - Endless mode</li>
 * </ul>
 *
 * @author Santiago
 * @version 1.0
 * @see IGameMode
 */
public abstract class GameModeAdapter implements IGameMode {

    /**
     * Default empty implementation of initialize.
     * Override in subclasses to provide initialization logic.
     */
    @Override
    public void initialize() {}

    /**
     * Default empty implementation of checkWord.
     * Override in subclasses to provide word validation logic.
     */
    @Override
    public void checkWord() {}

    /**
     * Default empty implementation of gameOver.
     * Override in subclasses to provide game over logic.
     */
    @Override
    public void gameOver() {}

    /**
     * Default empty implementation of showNextWord.
     * Override in subclasses to provide word display logic.
     */
    @Override
    public void showNextWord() {}
}
