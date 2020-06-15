package model;

import java.util.Comparator;
import java.util.Optional;
import java.util.Set;
import javafx.util.Pair;
import word.Word;

public class CharacterImpl implements Character {
    private Pair<Integer, Integer> location;
    private boolean aiming;

    /**
     * 
     * @param pos
     *      Starting character position
     */
    public CharacterImpl(final Pair<Integer, Integer> pos) {
        this.location = pos;
        this.aiming = false;
    }

    /**
     * 
     * @return location
     *      Location of the character at this moment
     */
    public final Pair<Integer, Integer> getLocation() {
        return this.location;
    }

    /**
     * 
     * @param newPos
     *      New position of the character
     */
    public final void setLocation(final Pair<Integer, Integer> newPos) {
        this.location = newPos;
    }

    /**
     * 
     * @return aiming
     *      Returns the aiming state
     */
    public final boolean isAiming() {
        return this.aiming;
    }

    /**
     * 
     * @param aiming
     *      Setter for the aiming state
     */
    public final void changeAiming(final boolean aiming) {
        this.aiming = aiming;
    }

    /**
     * 
     * @param letter
     *      Letter pressed by the player
     * 
     * @param world
     *      Set of words present on the screen at the time
     */
    public final void hit(final char letter, final World world) {
        if (this.isAiming()) {
            if (this.isCorrect(letter, world.currentActiveWord())) {
                world.damageActiveWord();
            } else {
                this.wrongInput();
            }
        } else {
            if (this.checkPresence(letter, world.getWordSet())) {
                Optional<Word> correctWord = getCorrectWord(letter, world.getWordSet());
                this.setLocation(correctWord.get().getPosition());
                correctWord.get().setActive(true);
                this.changeAiming(true);
                this.hit(letter, world);
            } else {
                this.wrongInput();
            }
        }
    }

    private boolean isCorrect(final char letter, final Optional<Word> word) {
        if (word.isPresent()) {
            return letter == word.get().getFirstLetter();
        } else {
            System.out.println("Error, active word not present in the current set");
            return false;
        }
    }

    private boolean checkPresence(final char letter, final Set<Word> wordSet) {
        return wordSet.stream()
                .anyMatch(l -> l.getFirstLetter() == letter);
    }

    private Optional<Word> getCorrectWord(final char letter, final Set<Word> wordSet) {
        return wordSet.stream()
                .filter(l -> l.getFirstLetter() == letter)
                .sorted(Comparator.comparingInt(Word::wordGetY))
                // .reversed()
                // .sorted((w1,w2) -> w1.wordGetY() - w2.wordGetY())
                .findFirst();
    }

    private void wrongInput() {
        ScoreImpl.getScore().resetCombo();
    }
}
