package model;

/**
 * 
 * Model the score that can change through the game.
 *
 */
public class Score {

    private static final int LETTER_SCORE = 2;
    private int score;
    private int combo;

    /**
     * Build the score for the game.
     */
    public Score() {
        this.combo = 1;
        this.setScore(0);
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
     *          a new score
     */
    public void setScore(final int score) {
        this.score = score;
    }

    /**
     * Add points to the global score.
     * @param amount
     *          the points to add to the score
     */
    public void setPoints(final int amount) {
        this.setScore(this.getScore() + amount);
    }

    /**
     * Compute how many points made the user based on the number of letters,
     * the score of a letter and the current combo.
     * @param letters
     *          the number of letters of a word entered correctly by the user
     * @return the computed points
     */
    public int computePoints(final int letters) {
        return letters * LETTER_SCORE * this.combo;
    }
}
