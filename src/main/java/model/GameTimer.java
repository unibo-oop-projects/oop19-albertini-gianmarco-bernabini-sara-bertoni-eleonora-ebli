package model;

import common.Timer;

/**
 * 
 * Models the specific timer for this game,
 * which decreases the score of one point every second.
 *
 */
public final class GameTimer extends Timer {

    private static final int IN_BETWEEN_PAUSE = 3000;
    private volatile boolean wordSetPause;
    private volatile Score globalScore;

    private static class LazyHolderGameTimer {
        private static final GameTimer SINGLETON = new GameTimer();
    }
    private GameTimer() {
        super();
        this.globalScore = Score.getScore();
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
 
    private synchronized void update() {
        try {
            super.sleepForATenth();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        globalScore.decreaseScore();
        super.increment();
        System.out.print(this.toString() + "\n");
        this.checkWordSetPause();
    }

    /**
     * Returns the instance of this class.
     * 
     * @return the instance of this class
     */
    public static GameTimer getGameTimer() {
        return LazyHolderGameTimer.SINGLETON;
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

    /**
     * Sleeps for a second, then decreases the score and updates the timer.
     * If the current set of words has ended, it pauses for a few seconds.
     */
    @Override
    public void run() {
        while (this.isRunning()) {
            if (!super.isPaused()) {
                this.update();
            } 
        }
    }
}
