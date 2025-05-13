import javax.sound.sampled.*;
import java.io.*;
public class SoundObserver implements SameGameObserver{
    @Override
    public void onEvent(String soundType) {
        if (soundType.equals("group_removed")) {
            // play sound for removing a group
            playSound("remove.wav");
            System.out.println(" Playing group removed sound...");
        } else if (soundType.equals("game_won")) {
            // play victory sound
            System.out.println(" Playing victory sound...");
        }
    }
    public static void playSound(String file){
        
        try{
            AudioInputStream audioSound = AudioSystem.getAudioInputStream(new File(file));
            Clip clip = AudioSystem.getClip();
            clip.open(audioSound);
            clip.start();
        }
        catch(Exception e) {
            System.out.println("sound not work");
        }
        
    }

}
