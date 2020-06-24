package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import model.components.GameTimerImpl;
import model.ranking.Leaderboard;
import model.ranking.LeaderboardImpl;
import model.ranking.Player;
import model.ranking.PlayerImpl;

/**
 * 
 * Tests the Leaderboard's methods.
 *
 */
public class RankingTest {

    private static Leaderboard lb = new LeaderboardImpl();
    private static GameTimerImpl gm = new GameTimerImpl();
    private static Player p1;
    private static Player p2;
    private static Player p3;
    private static Player p4;
    private static Player p5;

    /**
     * Prepares the tests by creating and adding 5 players to the leaderboard.
     */
    @BeforeAll
    public static void before() {
        lb.deleteLeaderboard();
        p1 = new PlayerImpl("p1", gm, 10);
        p2 = new PlayerImpl("p2", gm, 2);
        p3 = new PlayerImpl("p3", gm, 5);
        p4 = new PlayerImpl("p4", gm, 20);
        p5 = new PlayerImpl("p5", gm, 100);
        lb.addPlayer(p1);
        lb.addPlayer(p2);
        lb.addPlayer(p3);
        lb.addPlayer(p4);
        lb.addPlayer(p5);
    }

    /**
     * Creates 5 players and adds them to the leaderboard by writing them on a file,
     * then checks whether they're all correctly in the list.
     */
    @Test
    public void testAddPlayer() {
        List<Player> playersList = new ArrayList<>();
        playersList.addAll(List.of(p1, p2, p3, p4, p5));
        assertEquals(playersList.size(), lb.getSortedPlayersList().size());
    }

    /**
     * Tests the function by comparing a sorted copy of the list with that same list.
     */
    @Test
    public void testGetSortedPlayersList() {
        final List<Player> original = lb.getSortedPlayersList();
        final List<Player> sorted = List.of(p5, p4, p1, p3, p2);
        assertEquals(original.get(0), sorted.get(0));
        assertEquals(original.get(1), sorted.get(1));
        assertEquals(original.get(2), sorted.get(2));
        assertEquals(original.get(3), sorted.get(3));
        assertEquals(original.get(4), sorted.get(4));
    }

    /**
     * Tests the function by comparing a sorted copy of the list with that same list.
     */
    @Test
    public void testComparePlayers() {
        assertEquals(-5, p1.compareTo(p3));
        assertEquals(18, p2.compareTo(p4));
        assertEquals(95, p3.compareTo(p5));
        assertEquals(-10, p4.compareTo(p1));
        assertEquals(-98, p5.compareTo(p2));
    }

    /**
     * Deletes the file after all tests to avoid problems with the leaderboard.
     */
    @AfterAll
    public static void after() {
        lb.deleteLeaderboard();
    }
}
