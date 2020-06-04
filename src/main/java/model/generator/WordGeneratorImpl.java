package model.generator;

import java.util.Iterator;
import java.util.Random;
import java.util.Set;

import javafx.util.Pair;
import model.difficulty.Difficulty;
import word.Word;
import word.WordImpl;

/**
 * 
 * This class task is to add the words to the game updating the "global" set.
 * It adds the words all together.
 *
 */
public class WordGeneratorImpl implements WordGenerator {

    private final Set<Word> words;
    private final Difficulty difficulty;
    private final StringManager wordsSelector;

    public WordGeneratorImpl(final Set<Word> words, final Difficulty difficulty, final StringManager sm) {
        this.words = words;
        this.difficulty = difficulty;
        this.wordsSelector = sm;

    }
    /**
     * {@inheritDoc}
     */
    @Override
    public void spawnWords(final int minX, final int maxX, final int minY) { // me li passa il model
        if (!words.isEmpty()) {
            throw new IllegalStateException("You can spawn words only if the set is empty");
        }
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
