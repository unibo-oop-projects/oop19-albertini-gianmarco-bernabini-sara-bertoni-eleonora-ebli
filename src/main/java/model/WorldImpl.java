package model;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import word.Word;

public class World {

    /**
     * 
     */
    private final Set<Word> setWord = new HashSet<>();
    private Word activeWord;
    private Character unicorn;

    /**
     * 
     * @return active Word
     */
    public Word currentActiveWord() {
        for (var i : this.setWord) {
            if (i.isActive()) {
                activeWord = i;
            }
        }
// SE NON CE NE SONO ATTIVE!?!?
        return activeWord;
    }

    /**
     * 
     */
    public void changeActive() {
        final ScoreImpl globalScore = ScoreImpl.getScore();
        if (this.activeWord.getLength() == this.activeWord.getTyped()) {
          globalScore.incCombo();
          globalScore.setPoints(this.activeWord.getTyped());
          setWord.remove(this.activeWord);
        }
        if (this.activeWord.getLength() > this.activeWord.getTyped()) {
            globalScore.resetCombo();
            this.activeWord.setLength(this.activeWord.getLength() - this.activeWord.getTyped());
            this.activeWord.getTyped();
            this.activeWord.setActive(false);
            globalScore.setPoints(this.activeWord.getTyped());
        }
        //unicorn. //da attivo per quella parola lo disattivo
     }

    /**
     * 
     * @param setWord
     */
    public void isHit(final Set<String> setWord) {
        if (this.activeWord.isActive()) {
            this.activeWord.setTyped(this.activeWord.getTyped() + 1);
            this.activeWord.setFirstLetter(activeWord.getCharAt(this.activeWord.getTyped())); 
            this.changeActive();

        } else {
            throw new IllegalArgumentException();
            //System.out.println("non sono la parola su cui stai lavorando");
        }
    }

    /**
     * 
     */
    public void resetSet() {
        setWord.clear();
    }


}
