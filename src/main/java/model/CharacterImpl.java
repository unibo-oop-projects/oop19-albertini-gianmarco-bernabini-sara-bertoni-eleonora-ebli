package model;

import java.util.Comparator;
import java.util.Set;
import javafx.util.Pair;
import word.Word;

public class CharacterImpl implements Character {
    private Pair<Integer, Integer> location;
    private boolean aiming;
    
    public CharacterImpl(Pair<Integer, Integer> pos) {
        this.location = pos;
        this.aiming = false;
    }
    
    public Pair<Integer, Integer> getLocation() {
        return this.location;
    }
    
    public void setLocation(Pair<Integer, Integer> newPos) {
        this.location = newPos;
    }
    
    public boolean isAiming() {
        return this.aiming;
    }
    
    public void changeAiming(boolean aiming) {
        this.aiming = aiming;
    }
    
    public void hit(char letter, Set<Word> setWord) {
        if(this.isAiming()) {
            if(this.isCorrect(letter)) {
                //parolaAttiva.damaged();
            }
            else {
                ScoreImpl.getScore().resetCombo();
            }
        }
        else {
            if(this.checkPresence(letter, setWord)) {
                Word correctWord = getCorrectWord(letter, setWord);
                this.setLocation(correctWord.getPosition());
                correctWord.setActive(true);
                this.changeAiming(true);
                this.hit(letter, setWord);   
            }
            else {
                ScoreImpl.getScore().resetCombo();
            }
        }
    }
    
    private boolean isCorrect(char letter) {
        //return letter == getNextLetter(parolaAttiva);
    }
    
    private boolean checkPresence(char letter, Set<Word> wordSet) {
        return wordSet.stream()
                    .anyMatch(i -> i.getFirstLetter() == letter);     
    }
    
    private Word getCorrectWord(char letter, Set<Word> wordSet) {
        return wordSet.stream()
                    .filter(i -> i.getFirstLetter() == letter)
                    .sorted(Comparator.comparingInt(Word::wordGetY))
                    //.reversed()
                    //.sorted((w1,w2) -> w1.getAge() - w2.getAge())
                    .findFirst();
    }
}
