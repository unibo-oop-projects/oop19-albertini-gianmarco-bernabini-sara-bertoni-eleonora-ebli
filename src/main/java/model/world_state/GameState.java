package model.world_state;

public interface GameState {

    boolean isGameOver();
    void gameOverState();
    boolean isPauseState();
    void setPause(boolean pause);

}
