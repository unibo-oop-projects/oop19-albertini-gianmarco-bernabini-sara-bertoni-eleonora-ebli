package model.difficulty;
/**
 * 
 * Abstract class that models the increasing difficulty of the game.
 * It increases its parameters but it stays generic in how to do it.
 *
 */
public abstract class AbstractDifficultyImpl implements Difficulty {
    /* valori da aggiustare in seguito ai test */
    /* aumento il range delle velocità */
    private static final int BASE_SPEED = 3;
    private static final int DEFAULT_SHORT_WORDS = 2;
    private static final int DEFAULT_LONG_WORDS = 1;

    private int offset;
    private int nShort;
    private int nLong;

    public AbstractDifficultyImpl() {
        this.offset = 0;
        this.nShort = DEFAULT_SHORT_WORDS;
        this.nLong = DEFAULT_LONG_WORDS;
    }

    /**
     * {@inheritDoc}
     */
    public int getMinSpeed() {
        return BASE_SPEED;
    }

    /**
     * {@inheritDoc}
     */
    public int getMaxSpeed() {
        return BASE_SPEED + offset;
    }

    /**
     * {@inheritDoc}
     */
    public int getNShort() {
        return this.nShort;
    }

    /**
     * {@inheritDoc}
     */
    public int getNLong() {
        return this.nLong;
    }

    /**
     * Method to increase the range of value for the speed.
     * 
     * @param n
     *              the increase
     */
    protected void increaseOffset(final int n) {
        this.offset = this.offset + n;
    }

    /**
     * Method to increase the number of short words by 1.
     */
    protected void incrementShort() {
        this.nShort = this.nShort + 1;
    }

    /**
     * Method to increase the number of long words by 1.
     */
    protected void incrementLong() {
        this.nLong = this.nLong + 1;
    }

}
