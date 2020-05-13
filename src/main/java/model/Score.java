package model;

/**
 * 
 * Models the score that can change through the game.
 *
 */
public final class Score {

    private static final int LETTER_VALUE = 2;
    private static final int DECREASING_VALUE = -1;
    private int globalScore;
    private int combo;

    private static class LazyHolderScore {
        private static final Score SINGLETON = new Score();
    }

    private Score() {
        this.combo = 1;
        this.globalScore = 0;
    }

    private int computePoints(final int letters) {
        return letters * LETTER_VALUE * this.combo;
    }

    /**
     * Returns the instance of this class.
     * 
     * @return the instance of this class
     */
    public static Score getScore() {
        return LazyHolderScore.SINGLETON;
    }

    /**
     * Returns the current score.
     * 
     * @return score
     */
    public int getGlobalScore() {
        return this.globalScore;
    }

    /**
     * Sets a new score.
     * 
     * @param score
     *          the new score to set
     */
    public void setScore(final int score) {
        this.globalScore = score;
    }

    /**
     * Adds points to the global score.
     * 
     * @param letters
     *          the points to add to the score
     */
    public void setPoints(final int letters) {
        this.setScore(this.getGlobalScore() + this.computePoints(letters));
    }

    /**
     * Decreases the score of a specified value.
     */
    public void decreaseScore() {
        if (this.globalScore > 0) {
            this.setPoints(DECREASING_VALUE);
        }
    }

    /**
     * Increments the combo.
     */
    public void incCombo() {
        this.combo++;
    }

    /**
     * Resets the combo.
     */
    public void resetCombo() {
        this.combo = 1;
    }

    @Override
    public String toString() {
        return Integer.toString(globalScore);
    }
}
