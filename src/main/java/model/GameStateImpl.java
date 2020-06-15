package model;

import java.util.Set;

import word.Word;

public class GameStateImpl implements GameState {
    // se usi thread vedi su funzia il garbage oppure uccidili tu con interrupt
    private Set<Word> wordSet;
    private Score score;
    private GameTimer timer;
    private Character unicorn;
    private final Thread timerThread;
    private boolean pause = false;

    // se dovesse servire fatti passare quella del world!
    // private Difficulty diff = inizializzata nel costruttore, ma la faccio passare
    // dal world;

    public GameStateImpl(final Set<Word> wordSet, final Character unicorn) {

        this.wordSet = wordSet;
        this.score = ScoreImpl.getScore();
        this.timer = GameTimerImpl.getGameTimer();
        this.unicorn = unicorn;

        // quando la gaia gambia il timer, cancella la linea sotto e lascia quello con
        // (timer)
        this.timerThread = new Thread();
        // timerThread= new Thread(timer);
    }

    /**
     * 
     * @return timerThread
     */
    public Thread getTimerThread() {
        return timerThread;
    }

    /**
     * 
     */
    public void startThread() {
        System.out.println("start thread");
        timerThread.start();
    }

    /**
     * 
     */
    public void stopThread() {
        timerThread.interrupt();
    }
    //
    // /**
    // *
    // */
    // public void waitThread() throws InterruptedException{
    // try {
    // timerThread.sleep(1);
    // } catch (InterruptedException e) {
    // e.printStackTrace();
    // }
    // }

    /**
     * 
     * @param wordSet
     * @return true if the word get the maximum position, that's equal to the
     *         unicorn position.
     */
    public boolean isGameOver(final Set<Word> wordSet) {
        for (var i : this.wordSet) {
            if (i.getPosition().getValue().equals(unicorn.getLocation().getValue())) {
                return true;
            }
        }
        return false;
    }

    /**
     * 
     * @return true if the game is actually in a state of pause.
     */
    public boolean isPauseState() {
        return pause;
    }

    /**
     * reset everything.
     */
    @Override
    public void gameOverState() {
        score.reset();
        timer.reset();
        // timerThread.interrupt(); no perchè uccido il gioco?!
        wordSet.clear();
        // diff.reset(); se resta senza toglilo
        // unicorn.setLocation(new Pair<>(0, 0));

    }

    /**
     * freeze everything, waiting for what the player choose. !?!?
     */
    @Override
    public void pauseState() {
        pause = true;
        while (pause) {
            try {
                timerThread.wait();
            } catch (InterruptedException e) {
            }
        }
    }

    /**
     * the game restart from was interrupted before the pause.
     */
    @Override
    public void continueState() {
        timerThread.notify();
    }

}
