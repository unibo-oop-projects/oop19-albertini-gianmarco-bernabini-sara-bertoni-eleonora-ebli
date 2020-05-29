package model;

import common.TimerImpl;

/**
 * 
 * Models the specific timer for this game,
 * which decreases the score of one point every second.
 *
 */
public final class GameTimerImpl extends TimerImpl implements GameTimer {

    private static final int IN_BETWEEN_PAUSE = 3000;
    private volatile boolean wordSetPause;
    private volatile Score globalScore;

    private static class LazyHolderGameTimer {
        private static final GameTimerImpl SINGLETON = new GameTimerImpl();
    }
    private GameTimerImpl() {
        super();
        this.globalScore = ScoreImpl.getScore();
    }

    private void inBetweenPause() throws InterruptedException {
        Thread.sleep(IN_BETWEEN_PAUSE);
    }

    private void checkWordSetPause() {
        if (this.wordSetPause) {
            try {
                this.inBetweenPause();
                this.wordSetPause = false;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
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
    public static GameTimerImpl getGameTimer() {
        return LazyHolderGameTimer.SINGLETON;
    }

    /**
     * {@inheritDoc}
     */
    public void setWordSetPause() {
        this.wordSetPause = true;
    }

    /**
     * Sleeps for a second, then decreases the score and updates the timer.
     * If the current set of words has ended, it pauses for a few seconds.
     */
    @Override
    public void run() {
        while (true) {
            this.update();
        }
    }
}
