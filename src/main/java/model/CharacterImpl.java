package model;

import javafx.util.Pair;

public class CharacterImpl implements Character {
    private Pair<Integer, Integer> location;
    private boolean aiming;
    
    public CharacterImpl(Pair<Integer, Integer> pos) {
        this.location = pos;
        this.aiming = false;
    }
    
    public Pair<Integer, Integer> getLocation() {
        return this.location;
    }
    
    public void setLocation(Pair<Integer, Integer> newPos) {
        this.location = newPos;
    }
    
    public boolean isAiming() {
        return this.aiming;
    }
    
    public void changeAiming(boolean aiming) {
        this.aiming = aiming;
    }
    
    public void hit(String letter) {
        if(this.isAiming()) {
            if(this.isCorrect(letter)) {
                //parolaAttiva.isHit();
            }
            else {
                ScoreImpl.getScore().resetCombo();
            }
        }
        else {
            /*
            if(Metodo Check) {
                this.setLocation(parolaCorretta.getLocation);
                parolaCorretta.setActive(true);
                this.aiming = true;
                this.hit(letter);   
            }
            else {
                ScoreImpl.getScore().resetCombo();
            }
            */
        }
    }
    
    private boolean isCorrect(String letter) {
        //return letter == getNextLetter(parolaAttiva);
        return true; //WATCH HERE!
    }

}
