package word;

import javafx.util.Pair;

public class Word {
    //GESTISCI I FINAL E PRIVATI!!!!!!!!!!!!!
    private char firstLetter; 
    private String word;
    private boolean isActive;
    private int length;
    private int typed;
    private int speed;
    private Pair<Integer, Integer> position; //!??integer, o si deve mettere qualcosa di particolare per lo schermo non a matrice!?

    protected Word(final char firstLetter, final String word, final boolean isActive, final int length, final int typed, final int speed,
            final Pair<Integer, Integer> position) {
        this.firstLetter = firstLetter;
        this.word = word;
        this.isActive = isActive;
        this.length = length;
        this.typed = typed;
        this.speed = speed;
        this.position = position;
    }

//JAVADOCCCCCCCC!!!
//Class 'Word' looks like designed for extension (can be subclassed), 
//    but the method 'getFirstLetter' does not have javadoc 
//    that explains how to do that safely. If class is not designed 
//    for extension consider making the class 'Word' final or making 
//    the method 'getFirstLetter' static/final/abstract/empty, 
//    or adding allowed annotation for the method
    public char getFirstLetter() {
        //return this.word.charAt(0);
        return firstLetter;
    }
//!?!?
    public void setFirstLetter(char firstLetter) {
        this.firstLetter = firstLetter;
    }

    public String getWord() {
        return this.word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public boolean isActive() {
        return this.isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }

    public int getLength() {
        return this.length;
    }
    //conta quante lettere
    public void setLength(int length) {
        this.length = length;
    }

    public int getTyped() {
        return this.typed;
    }

    public void setTyped(int typed) {
        this.typed = typed;
    }

    public Pair<Integer, Integer> getPosition() {
        return this.position;
    }

    public void setPosition(final Pair<Integer, Integer> position) {
        this.position = position;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }


    //metodi
    private int changeActive(int combo) {
        int point;
        if (this.length == this.typed) {
          combo++;
          personaggio.changeAim();
          point = points.setPoints(this.typed, combo);
          wordSet.remove(this.word);
        }
        if (this.length > this.typed) {
            combo = 1;
            this.length = this.length - this.typed;
            this.typed = 0;
            this.isActive = false;
            point = points.setPoints(this.typed, combo);
        }
        return point;
    }

    private void isHit() {
        if (this.isActive) {
            this.typed++;
            changeActive(combo);
            personaggio.setAimming(false);
        } else {
            //meglio illegalArgumentException?!?
            System.out.println("non è una lettera di questa parola");
        }
    }
}
