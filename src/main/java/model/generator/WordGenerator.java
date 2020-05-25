package model.generator;

import java.util.Iterator;
import java.util.Random;
import java.util.Set;

import javafx.util.Pair;
import model.difficulty.Difficulty;
import word.WordImpl;

/**
 * 
 * This class task is to add the words to the game updating the "global" set.
 *
 */
public class WordGenerator {
    // DOVRO' METTERE INTERFACCIA
    // AGGIUNGERE LIMITE MASSIMO PAROLE
    // stringManager, positionSelector, speedSelector
    private final Set<WordImpl> words;
    private final Difficulty difficulty; 
    private final StringManager wordsSelector;

    public WordGenerator(final Set<WordImpl> words, final Difficulty difficulty, final StringManager sm) {
        this.words = words;
        this.difficulty = difficulty;
        this.wordsSelector = sm;

    }

    /**
     * This method is used for creating the wave of words to defeat.
     * 
     * @param minX
     *                 the minimum value that can be assumed by the x
     * @param maxX
     *                 the maximum value that can be assumed by the x
     * @param minY
     *                 the value that is assumed by y
     */
    public void spawnWords(final int minX, final int maxX, final int minY) { // me li passa il model
        final Set<String> strings = this.wordsSelector.getWords(difficulty.getNShort(), difficulty.getNLong());
        Iterator<String> it = strings.iterator();
        while (it.hasNext()) {
            int speed = selectSpeed(difficulty.getMinSpeed(), difficulty.getMaxSpeed());
            Pair<Integer, Integer> position = new Pair<>(selectX(minX, maxX), minY);
            this.words.add(new WordImpl(it.next(), speed, position));

        }
    }

    private int randomRangeInclusive(final int minValue, final int maxValue) {
        final Random random = new Random();
        return random.nextInt(maxValue - minValue + 1) + minValue;

    }

    private int selectX(final int minX, final int maxX) {
        while (true) {
            int x = randomRangeInclusive(minX, maxX);
            if (words.stream().filter(w -> w.getPosition().getKey().equals(x)).count() >= 0) {
                return x;
            }
        }
    }

    private int selectSpeed(final int minSpeed, final int maxSpeed) {
        return randomRangeInclusive(difficulty.getMinSpeed(), difficulty.getMaxSpeed());
    }
}
