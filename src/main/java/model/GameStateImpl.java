package model;

import word.WordImpl;
//import model.unicorn;

public class GameStateImpl implements GameState {

    private Score score = Score.getScore();
    private GameTimer timer = GameTimer.getGameTimer();

    /**
     * 
     * @param word
     * @return true se una parola ha toccato il fondo, false altrimenti
     */
    public boolean isGameOver(final WordImpl word) {
        return word.getPosition().getValue().equals(0.0); //N.B PER ORA LASCIO 0.0 PERCHE' NON SO QUANTO SIA IL MASSIMO VALORE ASSUNTO DA Y
    }
    /**
     * 
     */
    @Override
    public void gameOverState() {
        //uccidi i thread delle paroleeeee! INTERRUPT
        //aggiungi unicorno e lo resetto alla posizione 0
        score.reset();
        timer.reset();
        //CHIAMO RESET DIFFICOLTA' ELEONORA

    }
    /**
     * 
     */
    @Override
    public void pauseState() {
        //wait sulle parole!! 
        timer.pause();
        //unicorn.pause();
        //se blocco il tempo le parole non hanno la cadenza per scendere
        //se blocco il tempo i punti non sacalano.
    }
    
    /**
     * 
     */
    @Override
    public void continueState() {
        //riattivo tutto quello che ho stoppato con pauseState
        timer.restart();
        //unicorn.restart()
        //notifyAll delle parole
    }
}
