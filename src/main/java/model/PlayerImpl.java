package model;

import java.util.Iterator;
import java.util.List;
import com.google.gson.annotations.Expose;

import common.TimerImpl;

/**
 * 
 * Models a player.
 * Remembers the nickname, the time of the game and the final score.
 *
 */
public class PlayerImpl implements Player {

    @Expose
    private final String nickname;
    @Expose
    private final GameTimerImpl gameTimer;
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
    public PlayerImpl(final String nickname, final GameTimerImpl gameTimer, final int finalScore) {
        this.nickname = nickname;
        this.gameTimer = gameTimer;
        this.finalScore = finalScore;
    }

    private long getAllPrevPlayers() {
        final Leaderboard lb = LeaderboardImpl.getLeaderboard();
        final List<Player> sortedPlayersList = lb.getSortedPlayersList();
        return sortedPlayersList.stream().filter((player) -> player.getFinalScore() > this.getFinalScore()).count();
    }

    private Player getPrevPlayer() {
        final Leaderboard lb = LeaderboardImpl.getLeaderboard();
        final List<Player> sortedPlayersList = lb.getSortedPlayersList();
        final long positions = this.getAllPrevPlayers();
        return sortedPlayersList.stream().filter((player) -> player.getFinalScore() > this.getFinalScore()).skip(positions - 1).findFirst().get();
    }

    private int computePosition() {
//      Leaderboard lb = LeaderboardImpl.getLeaderboard();
//      List<Player> sortedPlayersList = lb.getSortedPlayersList();
//      return sortedPlayersList.indexOf(this) + 1;
      final long positions = this.getAllPrevPlayers();
      System.out.println(positions);
      if (positions == 0) {
          return 1;
      } else {
          final Player p = this.getPrevPlayer();
          if (p.getFinalScore() == this.finalScore) {
              return (int) positions;
          } else {
              return (int) positions + 1;
          }
      } 
//      int count = 1;
//      Iterator<Player> iterator = sortedPlayersList.iterator();
//      while (!iterator.next().equals(this)) {
//          count++;
//      }
//      return count; 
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
     * {@inheritDoc}
     */
    @Override
    public String getNickname() {
        return this.nickname;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public TimerImpl getGameTimer() {
        return this.gameTimer;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getFinalScore() {
        return this.finalScore;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getPosition() {
        return this.computePosition();
    }

    @Override
    public final int compareTo(final Player p) {
        return (p.getFinalScore() != this.finalScore) ? p.getFinalScore() - this.finalScore : this.gameTimer.compareTo(p.getGameTimer());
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
        final PlayerImpl other = (PlayerImpl) obj;
        return this.finalScore != other.finalScore;
    }
}
