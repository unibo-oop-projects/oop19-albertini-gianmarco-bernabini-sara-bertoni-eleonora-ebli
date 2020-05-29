package model;

import common.Timer;
import common.TimerImpl;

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
     * @return the time of the game
     */
    TimerImpl getGameTimer();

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
