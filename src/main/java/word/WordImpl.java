package word;

import java.util.Set;
import model.Score; 
import model.World;
import javafx.util.Pair;

//devi importare personaggio e generatore(per il set a cui aggiungo, tolgo)!

//SE NON VA IMPLEMENTS RUNNABLE E METODO RUN
public class WordImpl {
    //aggiungo la parola al set di parole in word

    private char firstLetter; 
    private String word;
    private boolean isActive;
    private int length;
    private int typed;
    private int speed;
    private Pair<Double, Double> position; 

    public WordImpl(final char firstLetter, final String word, final boolean isActive, final int length, final int typed, final int speed,
            final Pair<Double, Double> position) {
        this.firstLetter = firstLetter;
        this.word = word;
        this.isActive = isActive;
        this.length = length;
        this.typed = typed;
        this.speed = speed;
        this.position = position;
    }

    /**
     * @return the char at index 0.
     */
    public char getFirstLetter() {
        return firstLetter;
    }
    /**
     * @param firstLetter
     */
    public void setFirstLetter(final char firstLetter) {
        this.firstLetter = firstLetter;
    }

    /**
     * @return the word.
     */
    public String getWord() {
        return this.word;
    }
    /**
     * @param  word
     */
    public void setWord(final String word) {
        this.word = word;
    }
    /**
     * @return true if the word is active.
     */
    public boolean isActive() {
        return this.isActive;
    }
    /**
     * @param isActive 
     */
    public void setActive(final boolean isActive) {
        this.isActive = isActive;
    }
    /**
     * @return the word length.
     */
    public int getLength() {
        return this.length;
    }
    /**
     * @param length 
     */
    public void setLength(final int length) {
        this.length = length;
    }
    /**
     * @return how many letters of the word were typed. 
     */
    public int getTyped() {
        return this.typed;
    }
    /**
     * @param typed
     */
    public void setTyped(final int typed) {
        this.typed = typed;
    }
    /**
     * @return the word's position.
     */
    public Pair<Double, Double> getPosition() {
        return this.position;
    }
    /**
     * @param position
     */
    public void setPosition(final Pair<Double, Double> position) {
        this.position = position;
    }
    /**
     * @return the word's speed
     */
    public int getSpeed() {
        return speed;
    }
    /**
     * @param speed
     */
    public void setSpeed(final int speed) {
        this.speed = speed;
    }


    private void changeActive(final Set<String> setWord) {
        final Score globalScore = Score.getScore();
        if (this.length == this.typed) {
          globalScore.incCombo();
          globalScore.setPoints(this.typed);
          setWord.remove(this.word);
        }
        if (this.length > this.typed) {
            globalScore.resetCombo();
            this.length = this.length - this.typed;
            this.typed = 0;
            this.isActive = false;
            globalScore.setPoints(this.typed);
        }
        //unicorn.changeAim(); //da attivo per quella parola lo disattivo
     }

    private void isHit(final Set<String> setWord) {
        if (this.isActive) {
            this.typed++;
            this.firstLetter = word.charAt(this.typed);
            changeActive(setWord);
            //il settagio del personaggio lo faccio in changeActive

        } else {
            throw new IllegalArgumentException();
            //System.out.println("non sono la parola su cui stai lavorando");
        }
    }
    /**
     * 
     * @return the first letter of the word
     */
    public char pickFirstLetter() {
      return this.word.charAt(0);
    }

    /**
     * Add the word to the current set.
     * 
     * @param setWord
     * @param  word 
     * 
     */
    public void addWordToSet(final Set<String> setWord, final String word) {
        setWord.add(word);
    }

}
