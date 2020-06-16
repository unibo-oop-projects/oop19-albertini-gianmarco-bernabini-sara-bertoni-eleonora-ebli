package model;


public interface GameState {

    void gameOverState();
    void continueState();
    void pauseState();

    boolean isGameOver();
    boolean isPauseState();

    void startThread();
    void stopThread();
   // void waitThread();

    Thread getTimerThread();

}
