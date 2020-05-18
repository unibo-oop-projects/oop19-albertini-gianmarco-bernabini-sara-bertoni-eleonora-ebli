package model;

import java.util.List;

import com.google.gson.annotations.Expose;

/**
 * 
 * Models a player.
 * Remembers the nickname, the time of the game and the final score.
 *
 */
public class Player implements Comparable<Player> {

    @Expose
    private final String nickname;
    @Expose
    private final GameTimer gameTimer;
    @Expose
    private final int finalScore;

    /**
     * Builds a new player.
     * 
     * @param nickname
     *      nickname of the player
     * @param gameTimer
     *      time of the game
     * @param finalScore
     *      the final score
     */
    public Player(final String nickname, final GameTimer gameTimer, final int finalScore) {
        this.nickname = nickname;
        this.gameTimer = gameTimer;
        this.finalScore = finalScore;
    }

    private long getAllPrevPlayers() {
        final Leaderboard lb = Leaderboard.getLeaderboard();
        final List<Player> sortedPlayersList = lb.getSortedPlayersList();
        return sortedPlayersList.stream().filter((player) -> player.getFinalScore() > this.getFinalScore()).count();
    }

    private Player getPrevPlayer() {
        final Leaderboard lb = Leaderboard.getLeaderboard();
        final List<Player> sortedPlayersList = lb.getSortedPlayersList();
        final long positions = this.getAllPrevPlayers();
        return sortedPlayersList.stream().filter((player) -> player.getFinalScore() > this.getFinalScore()).skip(positions - 1).findFirst().get();
    }

//    /**
//     * Builds a new player.
//     * 
//     * @param nickname
//     *      nickname of the player
//     * @param gameTimer
//     *      time of the game
//     * @param finalScore
//     *      the final score
//     * @return p
//     *      the new player
//     */
//    public static Player createPlayer(final String nickname, final String gameTimer, final int finalScore) {
//        final Player p = new Player(nickname, gameTimer, finalScore);
//        return p;
//    }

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
    public GameTimer getGameTimer() {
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
     * Returns the current position of this player.
     * 
     * @return the current position
     */
    public int getPosition() {
//        Leaderboard lb = Leaderboard.getLeaderboard();
//        List<Player> sortedPlayersList = lb.getSortedPlayersList();
//        return sortedPlayersList.indexOf(this) + 1;
        final long positions = this.getAllPrevPlayers();
        System.out.println(positions);
        if (positions == 0) {
            return 1;
        } else {
            final Player p = this.getPrevPlayer();
            if (p.finalScore == this.finalScore) {
                return (int) positions;
            } else {
                return (int) positions + 1;
            }
        }
    }

    @Override
    public final int compareTo(final Player p) {
        return (p.finalScore != this.finalScore) ? p.finalScore - this.finalScore : this.gameTimer.compareTo(p.getGameTimer());
    }

    @Override
    public final int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + finalScore;
        return result;
    }

    @Override
    public final boolean equals(final Object obj) {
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
