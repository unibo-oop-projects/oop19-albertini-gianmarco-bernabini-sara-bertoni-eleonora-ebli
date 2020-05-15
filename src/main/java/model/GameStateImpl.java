package model;

import word.WordImpl;

public class GameState {

    //N.B PER ORA LASCIO 0.0 PERCHE' NON SO QUANTO SIA IL MASSIMO VALORE ASSUNTO DA Y
    /**
     * 
     * @param word
     * @return true se una parola ha toccato il fondo, false altrimenti
     */
    public boolean isGameOver(final WordImpl word) {
        return (word.getPosition().getValue().equals(0.0));
    }
}
