package model;


public interface GameState {

    void gameOverState();
    //void continueState();
  //  void pauseState();

    boolean isGameOver();
    boolean isPauseState();

    void setPause(boolean pause);

    void setWakeUp(boolean bool);
    boolean isWake();

   // void startThread();
   // void stopThread();
   // void waitThread();

    //Thread getTimerThread();

}
