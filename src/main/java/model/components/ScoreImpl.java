package model.components;

import java.util.Objects;

/**
 * 
 * Models the score that can change through the game.
 *
 */
public final class ScoreImpl implements Score {

    private static final int LETTER_VALUE = 2;
    private static final int DECREASING_VALUE = 1;
    private static final int ONE_SECOND_PAUSE = 1000;
    private int globalScore;
    private int combo;
    private boolean isPaused;

    public ScoreImpl() {
        this.combo = 1;
        this.globalScore = 0;
    }

//    /**
//     * Returns the instance of this class.
//     * 
//     * @return the instance of this class
//     */
//    public static ScoreImpl getScore() {
//        return LazyHolderScore.SINGLETON;
//    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getGlobalScore() {
        return this.globalScore;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setPoints(final int letters) {
        final int totLetters = Objects.requireNonNull(letters, "You need to give at least one point, null means nothing to me");
        this.globalScore += this.computePoints(totLetters);
    }

//    /**
//     * {@inheritDoc}
//     */
//    @Override
    private void decreaseScore() {
        if (this.globalScore > 0) {
            this.globalScore -= DECREASING_VALUE;
        }
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            this.decreaseScore();
            this.checkWordSetPause(this.isPaused);
            this.setWordSetPause(false);
//            System.out.println("prima della sleep");
            this.sleepForX(ONE_SECOND_PAUSE);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setWordSetPause(final boolean pauseStatus) {
        this.isPaused = pauseStatus;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void incCombo() {
        this.combo++;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void resetCombo() {
        this.combo = 1;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void reset() {
        this.resetGlobalScore();
        this.resetCombo();
    }

    @Override
    public String toString() {
        return Integer.toString(this.globalScore);
    }

//    private static class LazyHolderScore {
//        private static final ScoreImpl SINGLETON = new ScoreImpl();
//    }

    private int computePoints(final int letters) {
        return letters * LETTER_VALUE * this.combo;
    }

    private void resetGlobalScore() {
        this.globalScore = 0;
    }
}
