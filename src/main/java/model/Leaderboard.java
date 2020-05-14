package model;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;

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
        if (directory.mkdir() || !file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void checkFile() {
        if (!file.exists()) {
            this.createFile();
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
        final List<Player> playersList = this.getPlayersList();
        playersList.add(p);
        final String json = gson.toJson(playersList);
        this.checkFile();
        try {
            final FileWriter writer = new FileWriter(file);
            writer.write(json);
            writer.close();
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
        this.checkFile();
        try {
            final JsonReader jsonReader = new JsonReader(new FileReader(file));
            final JsonElement js = JsonParser.parseReader(jsonReader);
            if (js.isJsonObject()) {
                final JsonObject jsonObject = js.getAsJsonObject();
                playersList.add(gson.fromJson(jsonObject, Player.class));
            } else if (js.isJsonArray()) {
                playersList = gson.fromJson(js,
                        new TypeToken<List<Player>>() { }.getType());
            }
            jsonReader.close();
        } catch (JsonSyntaxException | JsonIOException | IOException e) {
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
    public List<Player> getSortedPlayersList() {
//        if (!this.getPlayersList().isEmpty()) {
            final List<Player> sortedPlayersList = this.getPlayersList();
            return sortedPlayersList.stream().sorted(new Comparator<Player>() {
                @Override
                public int compare(final Player p1, final Player p2) {
                    return p2.compareTo(p1);
                }
            }).collect(Collectors.toList());
//        } else {
//            return sortedPlayersList;
//        }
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
}
