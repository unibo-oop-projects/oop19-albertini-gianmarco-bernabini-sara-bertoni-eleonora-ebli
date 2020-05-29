package model;

import java.util.List;

public interface Leaderboard {

    /**
     *Adds a player to the leaderboard.
     *
     * @param p
     *      to add to the leaderboard
     */
    void addPlayer(Player p);

    /**
     * Returns the list of the players in the leaderboard.
     * 
     * @return the list of the players
     */
    List<Player> getPlayersList();

    /**
     * 
     * @param playersList
     *      the list to sort
     */
    void sortPlayersList(List<Player> playersList);

    /**
     * Returns a sorted list of the players.
     * 
     * @return the sorted list of players
     */
    List<Player> getSortedPlayersList();

    /**
     * Deletes the file.
     * 
     * @return true if the file is deleted
     */
    boolean deleteLeaderboard();
}
