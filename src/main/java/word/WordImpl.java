package word;

import javafx.util.Pair; //ATTENZIONE RIVEDIIII!

//SE NON VA IMPLEMENTS RUNNABLE E METODO RUN
public class WordImpl implements Word {

    private char firstLetter;
    private String word;
    private boolean isActive;
    private int length;
    private int typed;
    private double speed;
    private Pair<Double, Double> position;

    public WordImpl(final String word, final double speed, final Pair<Double, Double> position) {
        this.firstLetter = word.charAt(0);
        this.word = word;
        this.isActive = false; // se di default è false toglilo
        this.length = this.word.length();
        this.typed = 0;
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
     * @param word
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
    public double getSpeed() {
        return speed;
    }

    /**
     * @param speed
     */
    public void setSpeed(final double speed) {
        this.speed = speed;
    }

    /**
     * @return the second coordinate of this word
     */
    public double wordGetY() {
        return this.getPosition().getValue();
    }
    
    /**
     * 
     * @return the first coordinate of this word
     */
    public double wordGetX() {
        return this.getPosition().getKey();
    }

    /**
     * 
     * @param index
     * @return the char at the index given by param
     *
     */
    public char getCharAt(final int index) {
        return this.word.charAt(index);
    }

}
