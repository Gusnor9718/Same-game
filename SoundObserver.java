import java.io.*;
import javax.sound.sampled.*;

/**
 * The SoundObserver class implements the SameGameObserver interface
 * and responds to game events by playing corresponding sound effects.
 */
public class SoundObserver implements SameGameObserver {

    /**
     * Handles game events and triggers appropriate sound effects.
     *
     * @param soundType A string representing the type of event ("group_removed", "game_won", etc.).
     */
    @Override
    public void onEvent(String soundType) {
        if (soundType.equals("group_removed")) {
            // Play sound for removing a group
            playSound("plopp.wav");
            System.out.println(" Playing group removed sound...");
        } else if (soundType.equals("game_won")) {
            // Play victory sound (not implemented yet)
            System.out.println(" Playing victory sound...");
        }
    }

    /**
     * Plays a sound from the given audio file.
     *
     * @param file The name of the sound file to play (e.g., "plopp.wav").
     */
    public static void playSound(String file) {
        try {
            AudioInputStream audioSound = AudioSystem.getAudioInputStream(new File(file));
            Clip clip = AudioSystem.getClip();
            clip.open(audioSound);
            clip.start();
        } catch (Exception e) {
            System.out.println("sound not work");
        }
    }
}
