package model;

/**
 * 
 * Models the score that can change through the game.
 *
 */
public class Score {

    private static final int LETTER_VALUE = 2;
    private static final int DECREASING_VALUE = -1;
    private int score;
    private int combo;

    /**
     * Builds the score for the game.
     */
    public Score() {
        this.combo = 1;
        this.score = 0;
    }

    /**
     * 
     * @return score
     */
    public int getScore() {
        return score;
    }

    /**
     * 
     * @param score
     *          the new score to set
     */
    public void setScore(final int score) {
        this.score = score;
    }

    /**
     * Adds points to the global score.
     * 
     * @param amount
     *          the points to add to the score
     */
    public void setPoints(final int amount) {
        this.setScore(this.getScore() + amount);
    }

    /**
     * Computes how many points made the user based on the number of letters,
     * the score of a letter and the current combo.
     * 
     * @param letters
     *          the number of letters of a word entered correctly by the user
     * @return the computed points
     */
    public int computePoints(final int letters) {
        return letters * LETTER_VALUE * this.combo;
    }

    /**
     * Decreases the score of a specified value.
     */
    public void decreaseScore() {
        this.setPoints(DECREASING_VALUE);
    }

    @Override
    public String toString() {
        return Integer.toString(score);
    }
}
