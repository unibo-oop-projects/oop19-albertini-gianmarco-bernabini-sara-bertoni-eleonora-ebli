package model;

import javafx.util.Pair;

public interface Character {
    public Pair<Integer, Integer> getLocation(); //Getter for the location of the character
    public void setLocation(Pair<Integer, Integer> newPos); //Setter for the location of the character
    public boolean isAiming(); //Getter for the state of the character
    public void changeAiming(boolean aiming); //Setter for the state of the character
    public void hit(String letter); //Checks and manages the pressing of a letter during the game
}
