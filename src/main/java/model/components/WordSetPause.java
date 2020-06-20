package model.components;

public interface WordSetPause {

    int IN_BETWEEN_PAUSE = 3000;

    /**
     * Sets whether the game is on in-between pause between two sets.
     * 
     * @param pauseStatus
     */
    void setWordSetPause(boolean pauseStatus);

    /**
     * 
     * @param time
     * @throws InterruptedException
     */
    default void sleepForX(int time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
//            e.printStackTrace();
            Thread.currentThread().interrupt(); // Here!
//            throw new RuntimeException(e);
        }
    }

    /**
     * 
     * @param isPaused
     *      
     */
    default void checkWordSetPause(boolean isPaused) {
        if (isPaused) {
            this.sleepForX(IN_BETWEEN_PAUSE);
        }
    }
}
