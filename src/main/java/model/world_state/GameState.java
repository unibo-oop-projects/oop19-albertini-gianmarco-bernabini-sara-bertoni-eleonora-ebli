package model.world_state;

public interface GameState {

    boolean isGameOver();
    boolean isPauseState();
    void setPause(boolean pause);

}
