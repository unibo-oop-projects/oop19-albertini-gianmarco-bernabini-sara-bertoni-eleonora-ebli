package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Spliterator;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * 
 * Tests the Leaderboard's methods.
 *
 */
public class LeaderboardTest {

    private static Leaderboard lb;
    private static Player p1;
    private static Player p2;
    private static Player p3;
    private static Player p4;
    private static Player p5;


    @BeforeAll
    public static void setup() {
        lb = Leaderboard.getLeaderboard();
        p1 = Player.createPlayer("00:01", 10, lb);
        p2 = Player.createPlayer("00:02", 2, lb);
        p3 = Player.createPlayer("00:03", 5, lb);
        p4 = Player.createPlayer("00:04", 20, lb);
        p5 = Player.createPlayer("00:05", 100, lb);
    }

    @Test
    public void testAddPlayerAndGetPlayersList() {
        lb.addPlayer(p1);
        lb.addPlayer(p2);
        lb.addPlayer(p3);
        lb.addPlayer(p4);
        lb.addPlayer(p5);
        List<Player> list = lb.getPlayersList();
        for (Player p : list) {
            assertTrue(list.contains(p));
        }
    }

    @Test
    public void testGetSortedPlayersStream() {
        Stream<Player> stream = lb.getSortedPlayersStream();
        assertTrue(stream.spliterator().hasCharacteristics(Spliterator.SORTED));
    }

    @Test
    public void testCountPlayers() {
        long count = lb.countPlayers();
        assertEquals(5L, count);
    }

    @Test
    public void testUpdatePlayersPosition() {
        Player p6 = Player.createPlayer("00:06", 50, lb);
        lb.addPlayer(p6);
        assertEquals(2, p6.getPosition());
    }
}
