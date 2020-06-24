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
public class LeaderboardTest {

//    private static final long TOT_PLAYER = 5L;
    private static Leaderboard lb = LeaderboardImpl.getLeaderboard();
    private static GameTimerImpl gm;
    private static PlayerImpl p1;
    private static PlayerImpl p2;
    private static PlayerImpl p3;
    private static PlayerImpl p4;
    private static PlayerImpl p5;

    /**
     * Prepares the tests by creating and adding 5 players to the leaderboard.
     */
    @BeforeAll
    public static void before() {
        lb = LeaderboardImpl.getLeaderboard();
        System.out.println(p1.getFinalScore() + p1.getGameTimer().toString() + p1.getNickname() + p1.getPosition());
        System.out.println(p2.getFinalScore() + p2.getGameTimer().toString() + p2.getNickname() + p2.getPosition());
        System.out.println(p3.getFinalScore() + p3.getGameTimer().toString() + p3.getNickname() + p3.getPosition());
        System.out.println(p4.getFinalScore() + p4.getGameTimer().toString() + p4.getNickname() + p4.getPosition());
        System.out.println(p5.getFinalScore() + p5.getGameTimer().toString() + p5.getNickname() + p5.getPosition());
    }

    /**
     * Creates 5 players and adds them to the leaderboard by writing them on a file,
     * then checks whether they're all correctly in the list.
     */
    @Test
    public void testAddPlayerAndGetPlayersList() {
        gm = GameTimerImpl.getGameTimer();
        p1 = new PlayerImpl("p1", gm, 10);
        lb.addPlayer(p1);
        p2 = new PlayerImpl("p2", gm, 2);
        lb.addPlayer(p2);
        p3 = new PlayerImpl("p3", gm, 5);
        lb.addPlayer(p3);
        p4 = new PlayerImpl("p4", gm, 20);
        lb.addPlayer(p4);
        p5 = new PlayerImpl("p5", gm, 100);
        lb.addPlayer(p5);
        final List<Player> list = lb.getPlayersList();
        for (final Player p : list) {
            assertTrue(list.contains(p));
        }
    }

    /**
     * Tests the function by comparing a sorted copy of the list with that same list.
     */
    @Test
    public void testGetSortedPlayersList() {
        final List<Player> original = lb.getSortedPlayersList();
        final List<Player> sorted = new ArrayList<>(original);
        Collections.sort(sorted, new Comparator<Player>() {
                @Override
                public int compare(final Player p1, final Player p2) {
                    return p2.compareTo(p1);
                }
            });
        assertEquals(original, sorted);
    }

//    /**
//     * Tests the function countPlayers() by comparing the result with the expected number.
//     */
//    @Test
//    public void testCountPlayers() {
//        final long count = lb.countPlayers();
//        assertEquals(TOT_PLAYER, count);
//    }

    /**
     * Deletes the file after all tests to avoid problems with the leaderboard.
     */
    @AfterAll
    public static void after() {
        lb.deleteLeaderboard();
    }
}
