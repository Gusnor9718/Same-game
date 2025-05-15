import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class SameGameHighScore implements Serializable {
    private static final long serialHighScore = 1L; // final = we cant change = imutable
    private static final String FILE_NAME = "HighScore.ser";

    private int score = 0;

    public SameGameHighScore(int score){
        this.score = score;
    }

    public int getScore(){
        return score;
    }

    public void setScore(int score){
        this.score = score;
    }

    public void save(){
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))){
            oos.writeObject(this);
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public static SameGameHighScore load(){
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))){
            return (SameGameHighScore) ois.readObject();
        }catch(IOException | ClassNotFoundException e){
            return new SameGameHighScore(0);
        }
    }
}
