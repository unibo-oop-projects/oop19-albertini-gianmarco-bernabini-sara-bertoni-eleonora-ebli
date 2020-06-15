package model;

public interface GameTimer extends Comparable<GameTimer> {

    int getHours();
    int getMinutes();
    int getSeconds();
    int getTenths();
    /**
     * Resets the timer.
     */
    void reset();
    /**
     * Sets whether the game is on in-between pause between two sets.
     */
    void setWordSetPause();
}
