package model.generator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * 
 * This class manages the words that will appear during the game. Each wave has
 * words with different initials.
 *
 */
public class StringManagerImpl implements StringManager {

    private final Map<Character, List<String>> wordsGroupedByInitial;
    private final Random random = new Random();
    private final int maxWord;
    private static final int MAX_LETTER_SHORT = 4; // numero idoneo per file e algoritmo di scelta usati

    /**
     * Constructs a new string manager.
     * 
     * @param fileName
     *                     the name of the file it takes words from.
     */
    public StringManagerImpl(final String fileName) {
        this.takeWordsFromFile(fileName);
        this.wordsGroupedByInitial = Collections.unmodifiableMap(new HashMap<>(
                this.takeWordsFromFile(fileName).stream().distinct().collect(Collectors.groupingBy(w -> w.charAt(0)))));

        this.maxWord = this.wordsGroupedByInitial.keySet().size();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<String> getWords(final int nShortWord, final int nLongWord) {

        Set<String> wordsToSpawn = new HashSet<>();
        for (int s = 0, l = 0; s < nShortWord || l < nLongWord;) {
            String newWord = getWord(getRandomLetter(wordsToSpawn));
            if (newWord.length() <= MAX_LETTER_SHORT && s < nShortWord) { // è corta
                wordsToSpawn.add(newWord);
                s++;
            }
            if (newWord.length() > MAX_LETTER_SHORT && l < nLongWord) { // è lunga
                wordsToSpawn.add(newWord);
                l++;
            }

        }
        return wordsToSpawn;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getMaxNWord() {
        return this.maxWord;
    }

    private Character getRandomLetter(final Set<String> wordsToSpawn) {
        Set<Character> initials = new HashSet<>(wordsToSpawn.stream().map(w -> w.charAt(0)).collect(Collectors.toSet()));
        return wordsGroupedByInitial.keySet().stream().filter(l -> !initials.contains(l))
                .skip(random.nextInt(maxWord - initials.size())).findAny().get();
    }

    private String getWord(final char letter) {
        List<String> temp = wordsGroupedByInitial.get(letter);
        return temp.get(random.nextInt(temp.size()));

    }

    private List<String> takeWordsFromFile(final String fileName) {
        List<String> temp = null;
        try {
            temp = Files.lines(Paths.get(fileName)).collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return temp;
    }

}
