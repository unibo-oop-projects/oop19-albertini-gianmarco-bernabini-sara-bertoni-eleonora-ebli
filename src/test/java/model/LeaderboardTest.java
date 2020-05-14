package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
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

    /**
     * 
     */
    @BeforeAll
    public static void prepare() {
        lb = Leaderboard.getLeaderboard();
        p1 = new Player("p1", "10:01", 10);
        lb.addPlayer(p1);
        p2 = new Player("p2", "00:02", 2);
        lb.addPlayer(p2);
        p3 = new Player("p3", "00:03", 5);
        lb.addPlayer(p3);
        p4 = new Player("p4", "00:04", 10);
        lb.addPlayer(p4);
        p5 = new Player("p5", "00:05", 100);
        lb.addPlayer(p5);
        System.out.println(p1.getFinalScore() + p1.getGameTimer() + p1.getNickname() + p1.getPosition());
        System.out.println(p2.getFinalScore() + p2.getGameTimer() + p2.getNickname() + p2.getPosition());
        System.out.println(p3.getFinalScore() + p3.getGameTimer() + p3.getNickname() + p3.getPosition());
        System.out.println(p4.getFinalScore() + p4.getGameTimer() + p4.getNickname() + p4.getPosition());
        System.out.println(p5.getFinalScore() + p5.getGameTimer() + p5.getNickname() + p5.getPosition());
    }

    /**
     * 
     */
    @Test
    public void testAddPlayerAndGetPlayersList() {
        final List<Player> list = lb.getPlayersList();
        for (final Player p : list) {
            assertTrue(list.contains(p));
        }
    }

    /**
     * 
     */
    @Test
    public void testGetSortedPlayersList() {
        final List<Player> orderedList = lb.getSortedPlayersList();
        final List<Player> list = lb.getPlayersList();
//        assertEquals(orderedList, list.stream().sorted(new Comparator<Player>() {
//                @Override
//                public int compare(final Player p1, final Player p2) {
//                    return p2.compareTo(p1);
//                }
//            }).collect(Collectors.toList()));
//        assertTrue(list.stream().spliterator().hasCharacteristics(Spliterator.SORTED));
    }

    /**
     * 
     */
    @Test
    public void testCountPlayers() {
        final long count = lb.countPlayers();
        assertEquals(5L, count);
    }
}
