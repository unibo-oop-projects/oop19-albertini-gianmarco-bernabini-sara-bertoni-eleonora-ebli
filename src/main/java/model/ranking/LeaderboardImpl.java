package model.ranking;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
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
public class LeaderboardImpl implements Leaderboard {

    private final File directory = new File(System.getProperty("user.home"), ".unitype");
    private final File file = new File(directory, FILE_NAME);
    private static final String FILE_NAME = "unitype.json";

//    /**
//     * Returns the instance of this class.
//     * 
//     * @return the instance of this class
//     */
//    public static LeaderboardImpl getLeaderboard() {
//        return LazyHolderLeaderboard.SINGLETON;
//    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void addPlayer(final Player p) {
        final Player player = Objects.requireNonNull(p, "I can't add the invisible man to the leaderboard");
        final Gson gson = new GsonBuilder()
                            .excludeFieldsWithoutExposeAnnotation()
//                            .registerTypeHierarchyAdapter(TimerP.class, new InterfaceAdapter<TimerP>())
                            .create();
        final List<Player> playersList = this.getPlayersList();
        playersList.add(player);
        final String json = gson.toJson(playersList);
        this.checkFile();
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(json);
            writer.flush();
        } catch (JsonIOException | IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Player> getPlayersList() {
        final Gson gson = new Gson();
//        final Gson gson = new GsonBuilder()
//                .excludeFieldsWithoutExposeAnnotation()
//                .registerTypeHierarchyAdapter(TimerP.class, new InterfaceAdapter<TimerP>())
//                .create();
        List<Player> playersList = new ArrayList<>();
        this.checkFile();
        try (JsonReader jsonReader = new JsonReader(new FileReader(file))) {
            final JsonElement js = JsonParser.parseReader(jsonReader);
            if (js.isJsonObject()) {
                final JsonObject jsonObject = js.getAsJsonObject();
                playersList.add(gson.fromJson(jsonObject, PlayerImpl.class));
            } else if (js.isJsonArray()) {
                playersList = gson.fromJson(js,
                        new TypeToken<List<PlayerImpl>>() { }.getType());
            }
        } catch (JsonSyntaxException | JsonIOException | IOException e) {
            e.printStackTrace();
        }
        return playersList;
    }

//    /**
//     * {@inheritDoc}
//     */
//    @Override
//    public void sortPlayersList(final List<Player> playersList) {
//        playersList.sort(new Comparator<Player>() {
//            @Override
//            public int compare(final Player p1, final Player p2) {
//                return p1.compareTo(p2);
//            }
//        });
//        playersList.toString();
//    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Player> getSortedPlayersList() {
        final List<Player> sortedPlayersList = this.getPlayersList();
        sortedPlayersList.sort(new Comparator<Player>() {
            @Override
            public int compare(final Player p1, final Player p2) {
                return p1.compareTo(p2);
            }
        });
//        (p1,p2) -> p1.compareTo(p2)
        return sortedPlayersList;
    }

//    /**
//     * Returns the number of players in the leaderboard.
//     * 
//     * @return the sorted list of players
//     */
//    public long countPlayers() {
//        final List<Player> playersList = this.getPlayersList();
//        return playersList.stream().count();
//    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean deleteLeaderboard() {
        return this.file.delete();
    }

//    private static class LazyHolderLeaderboard {
//        private static final LeaderboardImpl SINGLETON = new LeaderboardImpl();
//    }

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
}
