import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
/**
 * Class representing the high score functionality for the SameGame.
 * Implements Serializable for saving/loading score to/from file.
 * 
 */

public class SameGameHighScore implements Serializable {
    // Serialization version UID to ensure class consistency during deserialization
    private static final long serialHighScore = 1L;

    private static final String FILE_NAME = "HighScore.ser";

    private int score = 0;
 /**
     * Constructs a new SameGameHighScore object with the given score.
     *
     * @param score the initial score value
     */

    public SameGameHighScore(int score){
        this.score = score;
    }
/**
     * Returns the current high score.
     *
     * @return the score
     */
    public int getScore(){
        return score;
    }
  /**
     * Sets a new high score.
     *
     * @param score the new score to set
     */
    public void setScore(int score){
        this.score = score;
    }
/**
     * Saves the current high score object to a file.
     * The object is serialized to "HighScore.ser".
     */
    public void save(){
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))){
            oos.writeObject(this);
        }catch(IOException e){
            e.printStackTrace();
        }
    }
/**
     * Loads the high score from a file.
     * If loading fails (file not found, class mismatch, etc.), returns a new high score with 0.
     *
     * @return the loaded SameGameHighScore object, or a default one with score 0 if loading fails
     */
    public static SameGameHighScore load(){
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))){
            return (SameGameHighScore) ois.readObject();
        }catch(IOException | ClassNotFoundException e){
            return new SameGameHighScore(0);
        }
    }
}
