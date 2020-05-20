package model;

import java.util.Set;

public interface GameState {

    void gameOverState();
    void continueState();
    void pauseState();

}
