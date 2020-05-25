package word;

import java.util.Set;

import javafx.util.Pair;


public interface Word {

    void addWordToSet(Set<String> setWord, String word);
    char getNextLetter(String word);
    char getFirstLetter();
    String getWord();
    boolean isActive();
    int getLength();
    int getTyped();
    Pair<Integer, Integer> getPosition();
    int getSpeed();
}
