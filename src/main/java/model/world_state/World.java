package model.world_state;

import java.util.Optional;
import java.util.Set;

import model.Character;
import model.SoundManager;
import model.components.GameTimerImpl;
import model.components.Score;
import model.difficulty.Difficulty;
import model.generator.WordGenerator;
import model.word.Word;

public interface World {

    Set<Word> getWordSet();
    GameTimerImpl getTimer();
    Score getScore();
    GameState getGameState();
    void setGameState(GameState gameState);
    Difficulty getDiff();
    Character getUnicorn();
    SoundManager getBackgroundMusic();
    SoundManager getWrongHitSound();
    SoundManager getCorrectHitSound();
    boolean isSettings();
    void setSettings(boolean settings);
    void addWords();
    boolean isOver();
    Optional<Word> currentActiveWord();
    void changeActive();
    void damageActiveWord();
    void resetSet();
    void update();
    boolean isWordSetPause();
    void setWordSetPause(boolean wordSetPause);

}
