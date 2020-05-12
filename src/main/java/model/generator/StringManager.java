package model.generator;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

/*
 * si occupa delle parole che possono esser spawnate in una determinata wave
 */
/**
 * 
 * This class manages the words that will appear during the game.
 *
 */
public class StringManager {

    private final Map<Character, List<String>> wordsGroupedByInitial;
    private final Random random = new Random();
    private final int maxWord; // dovrei fare getter?
    private static final int MAX_LETTER_SHORT = 4;

    public StringManager(final Collection<String> words) {
        this.wordsGroupedByInitial = Collections
                .unmodifiableMap(new HashMap<>(words.stream().distinct().collect(Collectors.groupingBy(w -> w.charAt(0)))));

        this.maxWord = this.wordsGroupedByInitial.keySet().size();
    }

    /**
     * Method to choose the words appearing in the wave. All of the words will have
     * different first letters.
     * 
     * @param nShortWord
     *                       number of short words to spawn
     * @param nLongWord
     *                       number of long words to spawn
     * @return all the words
     */
    public Set<String> getWords(final int nShortWord, final int nLongWord) {
        // se non usassi il file scelto, o aumentassi troppo MAX_LETTER_SHORT potrei
        // avere dei problemi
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

    // scelgo dal key set quindi sono certa ci siano parole per quella lettera
    private Character getRandomLetter(final Set<String> wordsToSpawn) {
        Set<Character> initials = new HashSet<>(wordsToSpawn.stream().map(w -> w.charAt(0)).collect(Collectors.toSet()));
        return wordsGroupedByInitial.keySet().stream().filter(l -> !initials.contains(l))
                .skip(random.nextInt(maxWord - initials.size())).findAny().get();
    }

    private String getWord(final char letter) {
        List<String> temp = wordsGroupedByInitial.get(letter);
        return temp.get(random.nextInt(temp.size()));

    }
}
