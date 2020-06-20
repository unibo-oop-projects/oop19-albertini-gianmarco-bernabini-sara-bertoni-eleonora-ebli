package model.ranking;

import model.components.GameTimer;

public interface Player extends Comparable<Player> {

    /**
     * Returns the nickname of this player.
     * 
     * @return the nickname
     */
    String getNickname();

    /**
     * Returns the time of the game of this player.
     * 
     * @return the time of the game as a string
     */
    GameTimer getGameTimer();

    /**
     * Returns the final score of this player.
     * 
     * @return the score
     */
    int getFinalScore();

    /**
     * Returns the current position of this player.
     * 
     * @return the current position
     */
    int getPosition();
}
