package model.word;

import javafx.util.Pair; 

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
        this.isActive = false;
        this.length = this.word.length();
        this.typed = 0;
        this.speed = speed;
        this.position = position;
    }

    /**
     * @return the first letter: word's char at index 0.
     */
    @Override
    public char getFirstLetter() {
        return firstLetter;
    }

    /**
     * @param firstLetter
     */
    @Override
    public void setFirstLetter(final char firstLetter) {
        this.firstLetter = firstLetter;
    }

    /**
     * @return a string with the word.
     */
    @Override
    public String getWord() {
        return this.word;
    }

    /**
     * @param word
     */
    @Override
    public void setWord(final String word) {
        this.word = word;
    }

    /**
     * @return true if the word is active (selected).
     */
    @Override
    public boolean isActive() {
        return this.isActive;
    }

    /**
     * @param isActive
     */
    @Override
    public void setActive(final boolean isActive) {
        this.isActive = isActive;
    }

    /**
     * @return the word's length.
     */
    @Override
    public int getLength() {
        return this.length;
    }

    /**
     * @param length
     */
    @Override
    public void setLength(final int length) {
        this.length = length;
    }

    /**
     * @return how many word's letters were typed.
     */
    @Override
    public int getTyped() {
        return this.typed;
    }

    /**
     * @param typed
     */
    @Override
    public void setTyped(final int typed) {
        this.typed = typed;
    }

    /**
     * @return word's speed
     */
    @Override
    public double getSpeed() {
        return speed;
    }

    /**
     * @param speed
     */
    @Override
    public void setSpeed(final double speed) {
        this.speed = speed;
    }

    /**
     * @return word's position.
     */
    @Override
    public Pair<Double, Double> getPosition() {
        return this.position;
    }

    /**
     * @param position
     */
    @Override
    public void setPosition(final Pair<Double, Double> position) {
        this.position = position;
    }

    /**
     * @return the second word's coordinate
     */
    @Override
    public double wordGetY() {
        return this.getPosition().getValue();
    }

    /**
     * 
     * @return the first word's coordinate
     */
    @Override
    public double wordGetX() {
        return this.getPosition().getKey();
    }

    /**
     * 
     * @param index
     * @return the char at the index given by param
     *
     */
    @Override
    public char getCharAt(final int index) {
        return this.word.charAt(index);
    }

}
