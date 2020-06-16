package model;

import java.util.Optional;
import java.util.Set;
import word.Word;

public interface World {

    boolean isOver();
    Set<Word> getWordSet();
    Optional<Word> currentActiveWord();
    //Word currentActiveWord();
    void addWords();
    GameTimer getTimer();
    Score getScore();
    GameState getGameState();
    void setGameState(GameState gameState);
    Character getUnicorn();
    void changeActive();
    void damageActiveWord();
    void resetSet();
    void update();

}
