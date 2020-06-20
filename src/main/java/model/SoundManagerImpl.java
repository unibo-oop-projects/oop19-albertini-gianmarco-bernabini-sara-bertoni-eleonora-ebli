package model;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class SoundManagerImpl implements SoundManager {
    private static final float SOUND_EFFECT_VOLUME = (float) 100.0;
    private static final float MUSIC_VOLUME = (float) 50.0;
    private Clip clip;

    public SoundManagerImpl(final String fileName) {
        try {
            final File file = new File(fileName);
            if (file.exists()) {
                final AudioInputStream sound = AudioSystem.getAudioInputStream(file);
                clip = AudioSystem.getClip();
                clip.open(sound);
            } else {
                throw new IllegalArgumentException("Sound: file not found: " + fileName);
            }
        } catch (MalformedURLException e) {
            e.printStackTrace();
            System.out.println("Sound: Malformed URL: " + e);
        } catch (UnsupportedAudioFileException e) {
            e.printStackTrace();
            System.out.println("Sound: Unsupported Audio File: " + e);
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Sound: Input/Output Error: " + e);
        } catch (LineUnavailableException e) {
            e.printStackTrace();
            System.out.println("Sound: Line Unavailable Exception Error: " + e);
        }
    }

    /**
    * Plays the effect sound at max volume.
    */
    @Override
    public final void play() {
        final FloatControl volume;

        volume = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
        clip.setFramePosition(0);
        volume.setValue(SOUND_EFFECT_VOLUME);
        clip.start();
    }

    /**
     * Plays the background music at low volume.
     */
    @Override
    public final void loop() {
        final FloatControl volume;

        volume = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
        volume.setValue(MUSIC_VOLUME);
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    /**
     * Stops the current clip.
     */
    @Override
    public final void stop() {
        clip.stop();
    }
}
