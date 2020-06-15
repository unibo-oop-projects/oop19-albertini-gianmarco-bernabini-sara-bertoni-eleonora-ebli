package model;

public interface SoundManager {
    /**
     * 
     * @param soundLocation
     *      Location of the source audio file
     */
    void playSound(String soundLocation);

    /**
     * 
     * @param soundLocation
     *      Location of the source audio file
     */
    void playLoopedMusic(String soundLocation);
}
