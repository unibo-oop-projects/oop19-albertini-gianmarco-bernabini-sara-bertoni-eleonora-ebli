package model;

import common.Timer;

/**
 * 
 * Models the specific timer for this game,
 * which decreases the score of one point every second.
 *
 */
public class GameTimer extends Timer {

    private static final int IN_BETWEEN_PAUSE = 3000;
    private volatile boolean wordSetPause;
    private volatile boolean decreasing;
    private volatile Score globalScore;

    /**
     * Builds the timer for the game.
     * 
     * @param score
     *          the global score to decrease every second
     */
    public GameTimer(final Score score) {
        super();
        this.globalScore = score;
    }

    /**
     * Sleeps for a second, then decreases the score and updates
     * the timer. If the current set of words has ended, it pauses for a few seconds.
     */
    @Override
    public void run() {
        while (super.isRunning()) {
            try {
                super.sleepForASecond();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            synchronized (globalScore) {
                if (this.decreasing) {
                    globalScore.decreaseScore();
                }
                super.update();
                System.out.print(this.toString());
                this.checkWordSetPause();
            }
        }
    }

    private void inBetweenPause() throws InterruptedException {
        Thread.sleep(IN_BETWEEN_PAUSE);
    }

    /**
     * Sets whether the game is on in-between pause between two sets.
     * 
     * @param status
     *          the status of the pause
     */
    public void setWordSetPause(final boolean status) {
        this.wordSetPause = status;
    }

    private void checkWordSetPause() {
        if (this.wordSetPause) {
            try {
                this.inBetweenPause();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            this.setWordSetPause(false);
        }
    }

    /**
     * Sets the flag that notifies the timer to start decreasing the score.
     */
    public void startDecreasing() {
        this.decreasing = true;
    }
}
