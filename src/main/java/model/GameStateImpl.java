package model;

import java.util.Set;

import word.WordImpl;
//import model.unicorn;
import model.World;

public class GameStateImpl implements GameState {
    //se usi thread vedi su funzia il garbage oppure uccidili tu con interrupt
    private World setWord;
    private ScoreImpl score = ScoreImpl.getScore();
    private GameTimerImpl timer = GameTimerImpl.getGameTimer();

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
        //uccidi i thread delle paroleeeee! INTERRUPT
        //aggiungi unicorno e lo resetto alla posizione 0
        score.reset();
        timer.reset();
        setWord.resetSet();
        //CHIAMO RESET DIFFICOLTA' ELEONORA

    }
    /**
     * freeze everything, waiting for what the player choose. 
     * !?!?
     */
    @Override
    public void pauseState() {
        //wait sulle parole!! 
        //timer.pause();
        //unicorn.pause();
        //se blocco il tempo le parole non hanno la cadenza per scendere
        //se blocco il tempo i punti non sacalano.
    }

    /**
     * the game restart from was interrupted before the pause.
     */
    @Override
    public void continueState() {
        //riattivo tutto quello che ho stoppato con pauseState!!notifyAll delle parole
        //timer.restart();
        //unicorn.restart()
    }

}
