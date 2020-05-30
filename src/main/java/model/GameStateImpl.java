package model;


import model.difficulty.AbstractDifficultyImpl;
import model.difficulty.Difficulty;
import model.difficulty.SimpleIncreasingDifficulty;
import word.WordImpl;
//import model.unicorn;
//import model.World;

public class GameStateImpl implements GameState {
    //se usi thread vedi su funzia il garbage oppure uccidili tu con interrupt
    private World setWord;
    private Score score = Score.getScore();
    private GameTimer timer = GameTimer.getGameTimer();
    private final Thread timerThread = new Thread(timer);
    private Difficulty diff = new SimpleIncreasingDifficulty();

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
        return word.getPosition().getValue().equals(0);
        //N.B PER ORA LASCIO 0.0 PERCHE' NON SO QUANTO SIA IL MASSIMO VALORE ASSUNTO DA Y
    }
    
    /**
     * reset everything.
     */
    @Override
    public void gameOverState() {
        //aggiungi unicorno e lo resetto alla posizione 0
        score.reset();
        timer.reset();
        timerThread.interrupt();
        setWord.resetSet();
        stopThread(); //forse non ci va
       //diff.re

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
        //riattivo tutto quello che ho stoppato con pauseState!!notifyAll delle parole
        timerThread.notify();
        //unicorn.restart()
    }

}
