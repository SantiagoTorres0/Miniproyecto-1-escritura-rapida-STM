package com.example.fasttyping.util;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

public class GameTimer {

    private Timeline timeline; /** timer animation*/
    private int timeRemaining; /** time remaining to 0, counts from X to 0*/

    private Runnable onTimeUp; /** keeps an action to be used after the time is over*/
    private Runnable onTick; /** executes each second is used to refresh the timer label*/

/** constructor method */
    public GameTimer(int seconds, Runnable onTick, Runnable onTimeUp) { /** the contrucotr recives how many seconds does the timer has, what to do each second and waht to do when the remiaining times equals 0*/

        this.timeRemaining = seconds; /** asignates the vaiable seconds to the reciebed timeremaingn*/
        this.onTick = onTick;
        this.onTimeUp = onTimeUp;

        timeline = new Timeline( /** this method on each keyframe executes a list of events, first, to the time remaining subsrracts one, then, as ontick gets going, on thick will continue to execute, finally when times comes to 0, it stops */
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

/** on start, plays the timeline*/
    public void start() {
        timeline.play();
    }

   /** when stopping the game, the timer stops*/
    public void stop() {
        timeline.stop();
    }

/** just a getter for the remaining time*/
    public int getTimeRemaining() {
        return timeRemaining;
    }
}