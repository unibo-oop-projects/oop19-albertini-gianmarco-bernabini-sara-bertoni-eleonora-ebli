package model;

public interface SoundManager {
    /**
     * Plays the effect sound at max volume
     */
    void play();
    
    /**
     * Plays the background music at low volume
     */
    void loop();
    
    /**
     * Stops the current clip
     */
    void stop();
}
