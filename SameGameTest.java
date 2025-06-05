import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.awt.Color;

public class SameGameTest {

    private SameGameModel model;

    @BeforeEach
    public void setUp() {
        model = new SameGameModel();
    }

    @Test
    public void testSize() {
        assertTrue(model.getSize() > 0, "Size should be greater than 0");
    }


    @Test
    public void testBoardInitialization() {
        SameGameModel model = new SameGameModel();
        assertEquals(10, model.getSize(), "Size should be 10");
        
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                Color cellColor = model.getCell(i, j);
                assertNotNull(cellColor, "Cell at (" + i + ", " + j + ") should not be null");
                 assertTrue(
                    cellColor.equals(Color.RED) || 
                    cellColor.equals(Color.BLUE) || 
                    cellColor.equals(Color.GREEN) || 
                    cellColor.equals(Color.YELLOW) || 
                    cellColor.equals(Color.MAGENTA), 
                    "Cell at (" + i + ", " + j + ") has an invalid color"
                );
            }
        }
    }
    @Test
    public void testGameNotOverAtStart() {
        SameGameModel model = new SameGameModel();
        assertFalse(model.isGameOver(), "Game should not be over at the start");
    }

@Test
public void testRemoveGroupAndScore() {
    SameGameModel model = new SameGameModel();
    model.setDifficulty(2);
    Color[][] board = model.getBoard();

    // Set known group
    board[0][0] = new Color(0, 0, 0);
    board[0][1] = new Color(0, 0, 0);
    board[0][0] = Color.RED;
    board[0][1] = Color.RED;

    System.out.println("Before remove:");
    System.out.println("Cell(0,0): " + board[0][0]);
    System.out.println("Cell(0,1): " + board[0][1]);

    model.removeGroup(0, 1);

    System.out.println("After remove:");
    System.out.println("Cell(0,0): " + model.getCell(0, 0));
    System.out.println("Cell(0,1): " + model.getCell(0, 1));

    assertNull(model.getCell(0, 0), "Cell (0,0) should be null after removal.");
    assertNull(model.getCell(0, 1), "Cell (0,1) should be null after removal.");
}
    @Test
    public void gameWon(){
        SameGameModel model = new SameGameModel();
        model.addObserver(new SameGamePrintObserver(model));
        
        for(int i = 0; i < model.getSize(); i++){
            for(int j = 0; j < model.getSize(); j++){
                model.setCell(i,j,Color.red);
            }
            

        }
        
        model.removeGroup(0, 1);
        assertTrue(model.isGameWon());
    }

        @Test
    public void gameOver(){
        SameGameModel model = new SameGameModel();
        model.addObserver(new SameGamePrintObserver(model));
        
        for(int i = 0; i < model.getSize(); i++){
            for(int j = 0; j < model.getSize(); j++){
                if(j == (model.getSize()-1) && i == (model.getSize()-1)){
                    model.setCell(i, j, Color.green);
                }
                else{
                    model.setCell(i,j,Color.red);
                }
                    
            }
            

        }
        
        model.removeGroup(0, 1);
        assertTrue(model.isGameOver());
    }

}
