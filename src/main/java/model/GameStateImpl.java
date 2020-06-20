package model;

import java.util.Set;

import word.Word;

public class GameStateImpl implements GameState {
    // se usi thread vedi su funzia il garbage oppure uccidili tu con interrupt
    private Set<Word> wordSet;
    private Score score;
    private GameTimer timer;
    private Character unicorn;
    //private final Thread timerThread;
    private boolean pause = false;
    private boolean wake = false;
    private boolean over = false;

    // se dovesse servire fatti passare quella del world!
    // private Difficulty diff = inizializzata nel costruttore, ma la faccio passare
    // dal world;

    public GameStateImpl(final Set<Word> wordSet, final Character unicorn) {

        this.wordSet = wordSet;
        this.score = ScoreImpl.getScore();
        this.timer = GameTimerImpl.getGameTimer();
        this.unicorn = unicorn;
    }


    /**
     * 
     * @return true if the word get the maximum position, that's equal to the
     *         unicorn position.
     */
    public boolean isGameOver() {
        for (var i : wordSet) {
            if (i.getPosition().getValue() >= unicorn.getLocation().getValue()) {
                //System.out.println(i.getPosition().getValue().toString());
                return true;
            }
        }
        return false;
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
     * 
     * @return true if the game is actually in a state of pause.
     */
    public boolean isPauseState() {
        return pause;
    }

    /**
     * 
     * @param pause
     */
    public void setPause(final boolean pause) {
        this.pause = pause;
    }

    /**
     * 
     * @param bool
     */
    public void setWakeUp(final boolean bool) {
        wake = bool;
    }

    /**
     * 
     * @return if true the game continue;
     */
    public boolean isWake() {
        return wake;
    }
    


//  /**
//  * 
//  * @return timerThread
//  */
// public Thread getTimerThread() {
//     return timerThread;
// }

// /**
//  * 
//  */
// public void startThread() {
//     System.out.println("start thread");
//     timerThread.start();
// }

// /**
//  * 
//  */
// public void stopThread() {
//     timerThread.interrupt();
// }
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



//    /**
//     * freeze everything, waiting for what the player choose. !?!?
//     */
//    @Override
//    public void pauseState() {
//        pause = true;
//        while (pause) {
//            try {
//                timerThread.wait();
//            } catch (InterruptedException e) {
//            }
//        }
//    }
//
//
//
//    /**
//     * the game restart from was interrupted before the pause.
//     */
//    @Override
//    public void continueState() {
//        timerThread.notify();
//    }

}
