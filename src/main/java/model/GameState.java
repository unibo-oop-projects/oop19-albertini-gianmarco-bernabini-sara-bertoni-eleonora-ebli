package model;

import word.WordImpl;

public interface GameState {

    void gameOverState();
    void continueState();
    void pauseState();
    boolean isGameOver(final WordImpl word);
    void startThread();
    void stopThread();

}
