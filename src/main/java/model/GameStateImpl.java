package model;

import java.util.Set;

import common.Timer;
import word.Word;
import word.WordImpl;

public class GameStateImpl implements GameState {
    //se usi thread vedi su funzia il garbage oppure uccidili tu con interrupt
    private Set<Word> wordSet;
    private Score score;
    private Timer timer;
    private Character unicorn;
    private final Thread timerThread = new Thread();
 
    //se dovesse servire fatti passare quella del world!
//    private Difficulty diff = inizializzata nel costruttore, ma la faccio passare dal world;

    public GameStateImpl(final Set<Word> wordSet, final Character unicorn) {
        this.wordSet = wordSet;
        this.score = ScoreImpl.getScore();
        this.timer = GameTimerImpl.getGameTimer();
        this.unicorn = unicorn;
    }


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
    public boolean isGameOver(final Word word) {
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
  //wordSet.resetSet();
        stopThread(); //forse non ci va
                    //diff.reset(); se resta senza toglilo
  //unicorn.setLocation(metti quella di default del mezzo);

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
    }

    /**
     * the game restart from was interrupted before the pause.
     */
    @Override
    public void continueState() {
        timerThread.notify();
    }


    /**
     * @param word
     * @return what
     */
    public boolean isGameOver(final WordImpl word) {
        // TODO Auto-generated method stub
        return false;
    }

}
