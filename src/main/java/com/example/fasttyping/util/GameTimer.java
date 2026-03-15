package com.example.fasttyping.util;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

/**
 * A countdown timer built on top of JavaFX's {@link Timeline}.
 * Counts down from a given number of seconds, executing a callback
 * each second and another when the time reaches zero.
 *
 * <p>Used in both {@code GameController} (level timer) and
 * {@code EndlessController} (per-word timer).</p>
 *
 * @author Santiago
 * @version 1.0
 */
public class GameTimer {

    /** JavaFX animation timeline that drives the countdown. */
    private Timeline timeline;

    /** Remaining seconds in the countdown. */
    private int timeRemaining;

    /** Action executed when the countdown reaches zero. */
    private Runnable onTimeUp;

    /** Action executed every second while counting down. */
    private Runnable onTick;

    /**
     * Constructs a GameTimer with the specified duration and callbacks.
     *
     * @param seconds   the number of seconds to count down from
     * @param onTick    called every second — used to update the timer label in the UI
     * @param onTimeUp  called when the countdown reaches zero
     */
    public GameTimer(int seconds, Runnable onTick, Runnable onTimeUp) {
        this.timeRemaining = seconds;
        this.onTick = onTick;
        this.onTimeUp = onTimeUp;

        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> {
                    timeRemaining--;

                    if (onTick != null) {
                        onTick.run();
                    }

                    if (timeRemaining <= 0) {
                        stop();
                        if (onTimeUp != null) {
                            onTimeUp.run();
                        }
                    }
                })
        );

        timeline.setCycleCount(Timeline.INDEFINITE);
    }

    /**
     * Starts the countdown timer.
     */
    public void start() {
        timeline.play();
    }

    /**
     * Stops the countdown timer.
     * Can be called at any point to halt the countdown.
     */
    public void stop() {
        timeline.stop();
    }

    /**
     * Returns the number of seconds remaining in the countdown.
     *
     * @return remaining seconds
     */
    public int getTimeRemaining() {
        return timeRemaining;
    }
}
