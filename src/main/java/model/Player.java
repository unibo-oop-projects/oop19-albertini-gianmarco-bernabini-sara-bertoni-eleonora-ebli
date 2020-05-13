package model;

import java.util.Optional;
import java.util.stream.Stream;

/**
 * 
 * Models a player.
 * Remembers the nickname, the time of the game and the final score.
 *
 */
public final class Player implements Comparable<Player> {

    private String nickname;
    private final String gameTimer;
    private final int finalScore;
    private int position;

    private Player(final String gameTimer, final int finalScore) {
        this.gameTimer = gameTimer;
        this.finalScore = finalScore;
    }

    private void setPosition(final Leaderboard lb) {
        final Stream<Player> sortedPlayerStream = lb.getSortedPlayersStream();
        final Optional<Player> replacement = sortedPlayerStream.filter((player) -> player.getFinalScore() <= this.getFinalScore()).findFirst();
        if (!replacement.isEmpty()) {
            this.position = replacement.get().getPosition();
            lb.updatePlayersPosition(this);
        } else {
            this.position = 1;
        } 
    }

    /**
     * Builds a new player and computes his position based on the leaderboard.
     * 
     * @param gameTimer
     *      time of the game
     * @param finalScore
     *      the final score
     * @param lb
     *      the leaderboard
     * @return p
     *      the new player
     */
    public static Player createPlayer(final String gameTimer, final int finalScore, final Leaderboard lb) {
        final Player p = new Player(gameTimer, finalScore);
        p.setPosition(lb);
        return p;
    }

    /**
     * Sets the nickname of the player.
     *
     * @param s
     *      name of the player
     */
    public void setNickname(final String s) {
        this.nickname = s;
    }

    /**
     * Returns the nickname of this player.
     * 
     * @return the nickname
     */
    public String getNickname() {
        return this.nickname;
    }

    /**
     * Returns the time of the game of this player.
     * 
     * @return the time of the game
     */
    public String getGameTimer() {
        return this.gameTimer;
    }

    /**
     * Returns the final score of this player.
     * 
     * @return the score
     */
    public int getFinalScore() {
        return this.finalScore;
    }

    /**
     * Returns the final score of this player.
     * 
     * @return the score
     */
    public int getPosition() {
        return this.position;
    }

    /**
     * Increments the current position by one.
     */
    public void incPosition() {
        this.position++;
    }

    @Override
    public int compareTo(final Player p) {
        return p.finalScore - this.finalScore;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + finalScore;
        return result;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Player other = (Player) obj;
        return this.finalScore != other.finalScore;
    }
}
