package model;


public interface GameState {

    boolean isGameOver();
    boolean isPauseState();
    void gameOverState();
    void setPause(boolean pause);


}
