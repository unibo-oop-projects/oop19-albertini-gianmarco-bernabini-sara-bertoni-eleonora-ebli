package model;

import java.util.Optional;
import java.util.Set;

import model.components.GameTimerImpl;
import model.components.Score;
import word.Word;

public interface World {

    boolean isOver();
    Set<Word> getWordSet();
    void setWordSet(Set<Word> set);
    Optional<Word> currentActiveWord();
    SoundManager getBackgroundMusic();
    SoundManager getWrongHitSound();
    SoundManager getCorrectHitSound();
    void addWords();
    GameTimerImpl getTimer();
    Score getScore();
    GameState getGameState();
    void setGameState(GameState gameState);
    Character getUnicorn();
    void changeActive();
    void damageActiveWord();
    void resetSet();
    void update();
}
