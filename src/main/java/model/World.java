package model;

import java.util.Optional;
import java.util.Set;

import javafx.scene.control.Label;
import model.components.GameTimerImpl;
import model.components.Score;
import view.GameBoard;
import word.Word;

public interface World {

    boolean isOver();
    Set<Word> getWordSet();
    Optional<Word> currentActiveWord();
    SoundManager getBackgroundMusic();
    
    SoundManager getWrongHitSound();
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
