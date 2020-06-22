package model.word;

import javafx.util.Pair;

public interface Word {

    char getFirstLetter();
    void setFirstLetter(char firstLetter);
    String getWord();
    void setWord(String word);
    boolean isActive();
    void setActive(boolean isActive);
    int getLength();
    void setLength(int length);
    int getTyped();
    void setTyped(int typed);
    double getSpeed();
    void setSpeed(double speed);
    Pair<Double, Double> getPosition();
    void setPosition(Pair<Double, Double> pos);
    double wordGetY();
    double wordGetX();
    char getCharAt(int index);
}
