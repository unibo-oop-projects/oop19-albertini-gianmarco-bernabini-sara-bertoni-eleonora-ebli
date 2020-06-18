package model;

import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class SoundManagerImpl implements SoundManager {
    /**
     * 
     * @param soundLocation
     *      Location of the source audio file
     */
    @Override
    public void playSound(final String soundLocation) {
        try {
            final File soundPath = new File(soundLocation);
            if (soundPath.exists()) {
                final AudioInputStream audioInput = AudioSystem.getAudioInputStream(soundPath);
                final Clip clip = AudioSystem.getClip();
                clip.open(audioInput);
                clip.start();
            } else {
                System.out.println("Could not find sound file: " + soundLocation);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    /**
     * 
     * @param soundLocation
     *      Location of the source audio file
     */
    @Override
    public void playLoopedMusic(final String soundLocation) {
        try {
            final File soundPath = new File(soundLocation);
            if (soundPath.exists()) {
                final AudioInputStream audioInput = AudioSystem.getAudioInputStream(soundPath);
                final Clip clip = AudioSystem.getClip();
                clip.open(audioInput);
                clip.start();
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            } else {
                System.out.println("Could not find sound file: " + soundLocation);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
