package model;

import java.util.Set;

import word.Word;

public interface GameState {

    void gameOverState();
    void continueState();
    void pauseState();

    boolean isGameOver(Set<Word> word);
    boolean isPauseState();

    void startThread();
    void stopThread();
   // void waitThread();
    
    Thread getTimerThread();

}
