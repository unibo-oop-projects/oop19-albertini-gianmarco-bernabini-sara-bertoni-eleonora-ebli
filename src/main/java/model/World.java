package model;

import java.util.Optional;
import java.util.Set;

import javafx.scene.control.Label;
import view.GameBoard;
import word.Word;

public interface World {

    boolean isOver();
    Set<Word> getWordSet();
    Optional<Word> currentActiveWord();
    SoundManager getMusic();
    void setMusic(SoundManager music);
    SoundManager getSound();
    void setSound(SoundManager sound);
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
