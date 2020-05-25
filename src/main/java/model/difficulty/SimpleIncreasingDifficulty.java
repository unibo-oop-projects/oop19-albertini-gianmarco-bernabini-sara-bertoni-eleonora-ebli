package model.difficulty;

/**
 * A class to increase the difficulty of the game constantly. Temporary maybe useful for testing. In the
 * final game i need to increase the difficulty based on the score.
 */
public class SimpleIncreasingDifficulty extends AbstractDifficultyImpl {

    private static final int SPEED_INCREASE = 2;
    private boolean shortTurn = true;

    /**
     * {@inheritDoc}
     */
    @Override
    public void increase() {

        this.increaseOffset(SPEED_INCREASE);
        if (shortTurn) {
            this.incrementShort();
        } else {
            this.incrementLong();
        }

        this.shortTurn = !this.shortTurn;

    }

}
