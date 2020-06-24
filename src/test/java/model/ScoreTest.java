package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.components.Score;
import model.components.ScoreImpl;

public class ScoreTest {

    private static final int DEFAULT_POINTS = 100;
    private static final int WITH_COMBO = 1200;
    private static final int WITHOUT_COMBO = 200;
    private static final int DEFAULT_COMBO = 5;
    private Score score;

    @BeforeEach
    public void before() {
        this.score = new ScoreImpl();
        score.setPoints(DEFAULT_POINTS);
    }

    @Test
    public void testSetPoints() {
        assertEquals(WITHOUT_COMBO, score.getGlobalScore());
    }

    @Test
    public void testCombo() {
        for (int i = 0; i < DEFAULT_COMBO; i++) {
            score.incCombo();
        }
        score.setPoints(DEFAULT_POINTS);
        assertNotEquals(WITHOUT_COMBO, score.getGlobalScore());
        assertEquals(WITHOUT_COMBO + WITH_COMBO, score.getGlobalScore());
        score.resetCombo();
        score.setPoints(DEFAULT_POINTS);
        assertEquals(WITHOUT_COMBO + WITH_COMBO + WITHOUT_COMBO, score.getGlobalScore());
        assertNotEquals(WITHOUT_COMBO + WITH_COMBO + WITH_COMBO, score.getGlobalScore());
    }

    @Test
    public void testReset() {
        assertEquals(WITHOUT_COMBO, score.getGlobalScore());
        score.reset();
        assertEquals(0, score.getGlobalScore());
        score.incCombo();
        score.setPoints(DEFAULT_POINTS);
        assertEquals(WITHOUT_COMBO + WITHOUT_COMBO, score.getGlobalScore());
    }
}
