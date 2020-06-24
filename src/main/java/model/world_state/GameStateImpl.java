package model.world_state;

import java.util.Set;

import model.Character;
import model.components.GameTimer;
import model.components.GameTimerImpl;
import model.components.Score;
import model.components.ScoreImpl;
import model.word.Word;

public class GameStateImpl implements GameState {

    private final Set<Word> wordSet;
    private final Character unicorn;
    private boolean pause = false;

    public GameStateImpl(final Set<Word> wordSet, final Character unicorn) {

        this.wordSet = wordSet;
        this.unicorn = unicorn;
    }

    /**
     * 
     * @return true if the value of the word position is equal to the unicorn one
     * 
     */
    @Override
    public boolean isGameOver() {
        for (var i : wordSet) {
            if (i.getPosition().getValue() >= unicorn.getLocation().getValue()) {
                return true;
            }
        }
        return false;
    }

    /**
     * 
     * @return true if the game is actually in a state of pause.
     */
    @Override
    public boolean isPauseState() {
        return pause;
    }

    /**
     * 
     * @param pause
     * 
     */
    @Override
    public void setPause(final boolean pause) {
        this.pause = pause;
    }

}
