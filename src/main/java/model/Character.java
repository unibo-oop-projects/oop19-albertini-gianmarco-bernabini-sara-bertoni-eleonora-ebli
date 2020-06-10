package model;

import java.util.Set;

import javafx.util.Pair;
import word.Word;

public interface Character {
    public Pair<Integer, Integer> getLocation(); //Getter for the location of the character
    public void setLocation(Pair<Integer, Integer> newPos); //Setter for the location of the character
    public boolean isAiming(); //Getter for the state of the character
    public void changeAiming(boolean aiming); //Setter for the state of the character
    public void hit(char letter, Set<Word> setWord); //Checks and manages the pressing of a letter during the game
}
