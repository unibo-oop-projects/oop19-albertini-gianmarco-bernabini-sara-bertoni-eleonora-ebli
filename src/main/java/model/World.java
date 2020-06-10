package model;

import java.util.Set;

import word.Word;

public interface World {

    Set<Word> getWordSet();
    Word currentActiveWord();
    void addWords();
    GameState getGameState();
    void setGameState(GameState gameState);
    Character getUnicorn();
    void changeActive();
    void damaged(Set<String> setWord);
    void resetSet();

}
