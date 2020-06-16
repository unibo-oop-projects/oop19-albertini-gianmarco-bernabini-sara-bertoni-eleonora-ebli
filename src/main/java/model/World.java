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
    //Word currentActiveWord();
    void addWords();
    GameTimerImpl getTimer();
    Score getScore();
    GameState getGameState();
    void setGameState(GameState gameState);
    Character getUnicorn();
    void changeActive();
    void damageActiveWord();
    void resetSet();
    void update(Label score, Label timer, GameBoard gameBoard);

}
