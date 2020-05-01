package word;

import java.util.Set;


public interface WordInter {

    char pickFirstLetter(String word);
    void addWordToSet(Set<String> setWord, String word);
}
