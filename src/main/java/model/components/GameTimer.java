package model.components;

/**
 * 
 * 
 *
 */
public interface GameTimer extends Comparable<GameTimer>, WordSetPause, Runnable {

    int getHours();
    int getMinutes();
    int getSeconds();
    int getTenths();
    /**
     * Resets the timer.
     */
    void reset();
}
