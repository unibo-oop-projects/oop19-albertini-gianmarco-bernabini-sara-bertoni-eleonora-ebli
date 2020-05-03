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

    private void inBetweenPause() throws InterruptedException {
        Thread.sleep(IN_BETWEEN_PAUSE);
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

//    public boolean isWordSetPause() {
//        return wordSetPause;
//    }

    /**
     * Sets whether the game is on in-between pause between two sets.
     * 
     * @param status
     *          the status of the pause
     */
    public void setWordSetPause(final boolean status) {
        this.wordSetPause = status;
    }
 
    private synchronized void update() {
        try {
            super.sleepForASecond();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        globalScore.decreaseScore();
        super.increment();
        System.out.print(this.toString());
        this.checkWordSetPause();
    }

    /**
     * Sleeps for a second, then decreases the score and updates
     * the timer. If the current set of words has ended, it pauses for a few seconds.
     */
    @Override
    public void run() {
        while (this.isRunning()) {
            this.update();
        }
    }
}
