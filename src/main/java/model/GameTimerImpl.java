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
//    private volatile Score globalScore;
//    private volatile int count;

    private GameTimerImpl() {
        super();
//        this.globalScore = ScoreImpl.getScore();
    }

    /**
     * Returns the instance of this class.
     * 
     * @return the instance of this class
     */
    public static GameTimerImpl getGameTimer() {
        return LazyHolderGameTimer.SINGLETON;
    }

    @Override
    public synchronized void update() {
        super.update();
//        this.checkScore();
//        System.out.print(this.toString() + "\n");
        this.checkWordSetPause();
    }

    /**
     * {@inheritDoc}
     */
    @Override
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

    private static class LazyHolderGameTimer {
        private static final GameTimerImpl SINGLETON = new GameTimerImpl();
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

//    private void checkScore() {
//        if (this.count == 10) {
//            globalScore.decreaseScore();
//            this.count = 0;
//        } else {
//            this.count++;
//        }
//    }
}
