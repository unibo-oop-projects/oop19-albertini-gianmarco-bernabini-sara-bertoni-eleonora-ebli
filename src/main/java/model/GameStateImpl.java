package model;

import common.Timer;
import model.difficulty.Difficulty;
import model.difficulty.SimpleIncreasingDifficulty;
import word.WordImpl;
//import model.World;

public class GameStateImpl implements GameState {
    //se usi thread vedi su funzia il garbage oppure uccidili tu con interrupt
    private World setWord;
    private Score score = ScoreImpl.getScore();
    private Timer timer = GameTimerImpl.getGameTimer();
    private Character unicorn = new CharacterImpl();
    private final Thread timerThread = new Thread();
    private int limit;
    private Difficulty diff = new SimpleIncreasingDifficulty(limit);

    /**
     * 
     */
    public void startThread() {
        timerThread.start();
    }

    /**
     * 
     */
    public void stopThread() {
        timerThread.interrupt();
    }

    /**
     * 
     * @param word
     * @return true if the word get the maximum position with the pair's value.
     */
    public boolean isGameOver(final WordImpl word) {
        return word.getPosition().getValue().equals(unicorn.getLocation().getValue());
    }

    /**
     * reset everything.
     */
    @Override
    public void gameOverState() {
        score.reset();
        timer.reset();
        timerThread.interrupt();
        setWord.resetSet();
        stopThread(); //forse non ci va
        diff.reset();
 //unicorn.setPosition(metti quella di default del mezzo);

    }

    /**
     * freeze everything, waiting for what the player choose. 
     * !?!?
     */
    @Override
    public void pauseState() {
        while (true) {
            try {
             timerThread.wait();
            } catch (InterruptedException e) { } 
        }
//unicorn.pause(); 
    }

    /**
     * the game restart from was interrupted before the pause.
     */
    @Override
    public void continueState() {
        timerThread.notify();
        //unicorn.restart()
    }

}
