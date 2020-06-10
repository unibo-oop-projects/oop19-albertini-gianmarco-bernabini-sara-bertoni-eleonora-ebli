package word;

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
    Pair<Integer, Integer> getPosition();
    void setPosition(Pair<Integer, Integer> pos);
    int getSpeed();
    void setSpeed(int speed);
    //void addWordToSet(Set<Word> setWord);
    char getNextLetter(String word);
    char getCharAt(int index);
    int wordGetY();
}
