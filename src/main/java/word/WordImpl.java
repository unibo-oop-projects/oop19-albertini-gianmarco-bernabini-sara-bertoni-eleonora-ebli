package word;

import java.util.Set;

import javafx.util.Pair;

//devi importare personaggio e punteggio, generatore(per il set a cui aggiungo, tolgo)!

public class WordImpl {
    //aggiungo la parola al set di parole in word
/**
 * @javadoc
 * 
 */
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
//    //aggiungo il thread alla parola DUBBI GRANDI!!!1
    private Threads thread = new ThreadsImpl();
    { thread.run(); }
    /**
     * @return a 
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
     * @return a 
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
     * @return a 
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
     * @return a 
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
     * @return a 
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
     * @return a 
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
     * @return a 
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

//metodi
    private int changeActive(final int combo) {
        int point;
        if (this.length == this.typed) {
          combo++;
          personaggio.changeAim(); //da attivo per quella parola lo disattivo
          point = points.setPoints(this.typed, combo);
          wordSet.remove(this.word);
        }
        if (this.length > this.typed) {
            error(combo);
            this.length = this.length - this.typed;
            this.typed = 0;
            this.isActive = false;
            point = points.setPoints(this.typed, combo);
        }
        return point;
    }

    private void isHit(final int combo) {
        if (this.isActive) {
            this.typed++;
            this.firstLetter = word.charAt(this.typed);
            changeActive(combo);
            //il settagio del personaggio lo faccio in changeActive

        } else {
            //flag!?
            throw new IllegalArgumentException();
            //System.out.println("non sono la parola su cui stai lavorando");
        }
    }
    /**
     * 
     * @param word
     * @return the first letter of the word
     */
    public char pickFirstLetter(final String word) {
      return word.charAt(0);
    }

    /**
     * 
     * @param setWord
     * @param  word 
     */
    public void addWordToSet(final Set<String> setWord, final String word) {
        setWord.add(word);
    }

    private void error(int combo) {
         combo = 1;
    }
}
