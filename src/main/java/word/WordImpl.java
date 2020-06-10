package word;

import javafx.util.Pair; //ATTENZIONE RIVEDIIII!

//SE NON VA IMPLEMENTS RUNNABLE E METODO RUN
public class WordImpl implements Word {

    private char firstLetter; 
    private String word;
    private boolean isActive;
    private int length;
    private int typed;
    private int speed;
    private Pair<Integer, Integer> position; 

    public WordImpl(final String word, final int speed, final Pair<Integer, Integer> position) {
        this.firstLetter = word.charAt(0);
        this.word = word;
        this.isActive = false; //se di default è false toglilo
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
    public Pair<Integer, Integer> getPosition() {
        return this.position;
    }
    /**
     * @param position
     */
    public void setPosition(final Pair<Integer, Integer> position) {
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


//    private void changeActive(final Set<String> setWord) {
//        final ScoreImpl globalScore = ScoreImpl.getScore();
//        if (this.length == this.typed) {
//          globalScore.incCombo();
//          globalScore.setPoints(this.typed);
//          setWord.remove(this.word);
//        }
//        if (this.length > this.typed) {
//            globalScore.resetCombo();
//            this.length = this.length - this.typed;
//            this.typed = 0;
//            this.isActive = false;
//            globalScore.setPoints(this.typed);
//        }
//        //unicorn.changeAim(); //da attivo per quella parola lo disattivo
//     }

//    private void isHit(final Set<String> setWord) {
//        if (this.isActive) {
//            this.typed++;
//            this.firstLetter = word.charAt(this.typed);
//            world.changeActive();
//
//        } else {
//            throw new IllegalArgumentException();
//            //System.out.println("non sono la parola su cui stai lavorando");
//        }
//    }


//    /**
//     * Add the word to the current set.
//     * 
//     * @param setWord
//     * 
//     */
//    public void addWordToSet(final Set<Word> setWord) {
//        setWord.add(this);
//    }

    /**
     * return the char at index 0.
     */
    @Override
    public char getNextLetter(final String word) {
        if (isActive && word.length() > 1) {
            return word.charAt(0);
        }
        return 0;
    }

    /**
     * 
     * @param index
     * @return the chat at index given by param
     */
    public char getCharAt(final int index) {
        return this.word.charAt(index);
    }

    /**
     * @return the second coordinate of this word
     */
    public int wordGetY() {
        return this.getPosition().getValue();
    }

}
