package model.difficulty;

/**
 * A class to increase the difficulty of the game constantly. Temporary maybe
 * useful for testing. In the final game i need to increase the difficulty based
 * on the score.
 */
public class SimpleIncreasingDifficulty extends AbstractDifficultyImpl {

    private static final double SPEED_INCREASE = 0.01;
    private boolean shortTurn = true;
    private final int limit;

    public SimpleIncreasingDifficulty(final int limit) {
        super();
        this.limit = limit;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void increase() {

        if (!isLimitReached()) {
            if (shortTurn) {
                this.incrementShort();
                this.increaseOffset(SPEED_INCREASE);
            } else {
                this.incrementLong();
            }

            this.shortTurn = !this.shortTurn;
        }

    }

    private boolean isLimitReached() {
        return this.getNLong() + this.getNShort() >= limit;
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public void reset() {
        this.resetnShort();
        this.resetOffset();
        this.resetnLong();
        this.shortTurn = true;

    }
}
