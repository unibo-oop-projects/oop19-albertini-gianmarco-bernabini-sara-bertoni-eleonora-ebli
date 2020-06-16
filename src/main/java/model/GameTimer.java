package model;

public interface GameTimer extends Comparable<GameTimer>, WordSetPause {

    int getHours();
    int getMinutes();
    int getSeconds();
    int getTenths();
    /**
     * Resets the timer.
     */
    void reset();
}
