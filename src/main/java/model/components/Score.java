package model.components;

/**
 * 
 *
 *
 */
public interface Score extends WordSetPause, Runnable {

    /**
     * Returns the current score.
     * 
     * @return score
     */
    int getGlobalScore();

    /**
     * Adds points to the global score.
     * 
     * @param letters
     *          the points to add to the score
     */
    void setPoints(int letters);

    /**
     * Increments the combo.
     */
    void incCombo();

    /**
     * Resets the combo.
     */
    void resetCombo();

    /**
     * Resets the global score and the combo.
     */
    void reset();
}
