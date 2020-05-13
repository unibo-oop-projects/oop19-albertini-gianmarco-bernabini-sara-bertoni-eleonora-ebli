package model;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;

/**
 * 
 * Models the leaderboard for the game.
 *
 */
public class Leaderboard {

    private final File directory = new File(System.getProperty("user.home"), ".unitype");
    private final File file = new File(directory, FILE_NAME);
    private static final String FILE_NAME = "unitype.json";

    private static class LazyHolderLeaderboard {
        private static final Leaderboard SINGLETON = new Leaderboard();
    }

    private void createFile() {
        if (directory.mkdir()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Returns the instance of this class.
     * 
     * @return the instance of this class
     */
    public static Leaderboard getLeaderboard() {
        return LazyHolderLeaderboard.SINGLETON;
    }

    /**
     *Adds a player to the leaderboard.
     *
     * @param p
     *      to add to the leaderboard
     */
    public void addPlayer(final Player p) {
        final Gson gson = new Gson();
        if (!file.exists()) {
            this.createFile();
        }
        try {
            gson.toJson(p, new FileWriter(directory.toString() + File.separator + FILE_NAME));
        } catch (JsonIOException | IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Returns the list of the players in the leaderboard.
     * 
     * @return the list of the players
     */
    public List<Player> getPlayersList() {
        final Gson gson = new Gson();
        List<Player> playersList = new ArrayList<>();
        try {
            playersList = gson.fromJson(new FileReader(directory.toString() + File.separator + FILE_NAME),
                        new TypeToken<List<Player>>() { }.getType());
        } catch (JsonSyntaxException | JsonIOException | FileNotFoundException e) {
            e.printStackTrace();
        }
        if (playersList.isEmpty()) {
            return new ArrayList<Player>();
        }
        return playersList;
    }

    /**
     * Returns a sorted stream of the players' list.
     * 
     * @return the sorted list of players
     */
    public Stream<Player> getSortedPlayersStream() {
        if (!this.getPlayersList().isEmpty()) {
            final List<Player> sortedPlayersList = this.getPlayersList();
            return sortedPlayersList.stream().sorted(new Comparator<Player>() {
                @Override
                public int compare(final Player p1, final Player p2) {
                    return p2.compareTo(p1);
                }
            });
        } else {
            return Stream.empty();
        }
    }

    /**
     * Returns the number of players in the leaderboard.
     * 
     * @return the sorted list of players
     */
    public long countPlayers() {
        final List<Player> playersList = this.getPlayersList();
        return playersList.stream().count();
    }

    /**
     * Updates the players' positions after adding a new player.
     * 
     * @param p
     *      the new player
     */
    public void updatePlayersPosition(final Player p) {
        final Stream<Player> sortedPlayerStream = this.getSortedPlayersStream();
        sortedPlayerStream.filter((player) -> player.getFinalScore() < p.getFinalScore())
                          .forEach((player) -> player.incPosition());
    }
}
