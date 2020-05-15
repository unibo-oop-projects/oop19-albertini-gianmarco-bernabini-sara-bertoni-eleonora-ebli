package model;

import word.WordImpl;
import model.GameTimer;
import model.Score;
//import model.unicorn;

public class GameStateImpl implements GameState{
    
    

    
    /**
     * 
     * @param word
     * @return true se una parola ha toccato il fondo, false altrimenti
     */
    public boolean isGameOver(final WordImpl word) {
        return word.getPosition().getValue().equals(0.0);//N.B PER ORA LASCIO 0.0 PERCHE' NON SO QUANTO SIA IL MASSIMO VALORE ASSUNTO DA Y
    }
    /**
     * 
     */
    public void gameOverState() {
        Score score = new Score();
        GameTimer timer = new GameTimer(score);
        //aggiungi unicorno e lo resetto alla posizione 0
//        score.reset();
//        timer.reset();
        //CHIAMO RESET DIFFICOLTA' ELEONORA

    }
    /**
     * 
     */
    public void pauseState() {
        //stoppa tutto tempo, punti parole
    }
    
    /**
     * 
     */
    public void continueState() {
        //riattivo tutto quello che ho stoppato con pauseState
    }
}
