import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


/**
 * Represents the game model for the SameGame application.
 * It manages the game board, game logic, scoring, difficulty,
 * and observers for events like sound and printing.
 * 
 * The board is represented as a 2D array of Color objects,
 * and the model supports removing groups of connected cells
 * of the same color, calculating scores, and tracking high scores.
 */
public class SameGameModel {
    private final int BOX_SIZE = 70;
    private int size;
    private Color[][] cells;
    private boolean[][] largestGroup;
    private int maxConnectedCount;
    private SameGameHighScore highScore;
    private List<SameGameObserver> observers = new ArrayList<>();
    
  /**
     * Adds an observer to the model.
     * @param observer the observer to be added
     */
    public void addObserver(SameGameObserver observer){
        observers.add(observer);
    }
    /**
     /**
     * Notifies all registered observers about a game event.
     * @param soundType the type of event to notify observers about
     */
    public void notifyObservers(String soundType){
        for(SameGameObserver o : observers){
            o.onEvent(soundType);
        }
    }
     /**
     * Creates a new SameGameModel instance, initializes the board size to 10x10,
     * fills the board randomly with colors, and loads the high score.
     * 
     */

    public SameGameModel() {
        size = 10;
        cells = new Color[10][10];
        fillRandomColors();
        largestGroup = new boolean[size][size];  // Initialize the largest group tracker
        highScore = SameGameHighScore.load();
        if (highScore == null) {
            highScore = new SameGameHighScore(0);
        }    
    }
    
    /**
     * Fills the board randomly with colors from a fixed palette.
     */    
    private void fillRandomColors() {
        Color[] palette = {Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, Color.MAGENTA};
        Random rand = new Random();

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                cells[row][col] = palette[rand.nextInt(palette.length)];
            }
        }
    }

    public void setCell(int col, int row, Color c){
        cells[row][col] = c;
    }
/**
     * 
     *  @param val sets difficulty 
     * @throws IllegalArgumentException if difficulty is out of bounds
     */
    public void setDifficulty(int val){
       
         if (val < 0 || val > 5) {
            throw new IllegalArgumentException("Difficulty must be between 1 and 4");
        }
        
        
        
        Color[] palette = {Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, Color.MAGENTA};
        Random rand = new Random();

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                cells[row][col] = palette[rand.nextInt(val)];
            }
        }
    }
  /**
     * Returns the fixed size of each cell box.
     * @return the box size in pixels
     */
    public int getBOX_SIZE() {
        return BOX_SIZE;
    }
     /**
     * Returns the size of the board (number of rows and columns).
     * @return the board size
     */
    public int getSize() {
        return size;
    }

  /**
     * Returns the color of the cell at a given position.
     * @param row the row index
     * @param col the column index
     * @return the Color of the cell, or null if out of bounds
     */
    public Color getCell(int row, int col) {
        if (row >= 0 && col >= 0 && row < size && col < size) {
            return cells[row][col];
        }
        return null;
    }

      /**
     * @param row the row index
     * @param col the column index
     * @return true if removable, false otherwise
     * 
     */
    public boolean isRemovable(int x, int y) {
        Color targetColor = cells[x][y];
        if (targetColor == null) {
            
            return false;}
        boolean[][] visited = new boolean[size][size];
        return countConnected(x, y, targetColor, visited) >= 2;
    }

 /**
 * Removes the group of connected cells of the same color starting at (x, y).
 * After removal, the board is updated by collapsing cells down and shifting columns left if empty.
 * Observers are notified of the group removal and a print event.
 * 
 * @param x the row index of the cell to remove group from
 * @param y the column index of the cell to remove group from
 */
    public void removeGroup(int x, int y) {
        Color targetColor = cells[x][y];
        if (targetColor == null) return;
        boolean[][] visited = new boolean[size][size];

        removeConnected(x, y, targetColor, visited);
        updatePosistion();
        emptyColumn();
        notifyObservers("group_removed");
        notifyObservers("print");
    }
/**
 * Updates the board by moving cells downward to fill null spaces.
 * Iterates from bottom to top, for each column moving cells down to replace nulls.
 */
    public void updatePosistion(){
        for (int row = size - 1; row > 0; row--) {
            for(int col = 0; col < size; col++){
                if (cells[row][col] == null) {
                    int above = row - 1;
                    while (above >= 0 && cells[above][col] == null) {
                        above--;
                    }
                    if (above >= 0) {
                        cells[row][col] = cells[above][col];
                        cells[above][col] = null;
                    }
                }
            }
        }
    }

    /**
 * Checks for empty columns at the bottom row and shifts columns left to fill any empty column.
 * 
 * @return a message indicating if any columns were shifted or if no empty columns were found, only for debugging and building the logic can be removed.
 */
    public String emptyColumn() {
        for (int col = size-1; col >= 0; col--) {
            if (cells[size - 1][col] == null) {
                shiftColumnsLeftFrom(col);
                //return "Shifted left from empty column at " + col;
            }
        }
        return "No empty columns in the last row";
    }
/**
 * Shifts all columns to the left starting from the specified empty column index.
 * The last column is filled with nulls after shifting.
 * 
 * @param emptyColIndex the index of the column that is empty and to start shifting from
 */
    public void shiftColumnsLeftFrom(int emptyColIndex) {
        for (int col = emptyColIndex; col < size - 1; col++) {
            for (int row = 0; row < size; row++) {
                cells[row][col] = cells[row][col + 1];
            }
        }
        for (int row = 0; row < size; row++) {
            cells[row][size - 1] = null;
        }
    }

   
/**
 * Recursively removes connected cells of the same color starting from (x, y).
 * Marks visited cells to avoid cycles and sets cells to null to indicate removal.
 * 
 * @param x current row index
 * @param y current column index
 * @param targetColor the color to match for removal
 * @param visited a 2D boolean array tracking visited cells
 */
    private void removeConnected(int x, int y, Color targetColor, boolean[][] visited) {
        if (x < 0 || y < 0 || x >= size || y >= size) return;
        if (visited[x][y]) return;
        if (cells[x][y] == null || !cells[x][y].equals(targetColor)) return;

        visited[x][y] = true;
        cells[x][y] = null;

        removeConnected(x + 1, y, targetColor, visited);
        removeConnected(x - 1, y, targetColor, visited);
        removeConnected(x, y + 1, targetColor, visited);
        removeConnected(x, y - 1, targetColor, visited);
    }

    /**
 * Recursively counts connected cells of the same color starting at (x, y).
 * Marks visited cells to avoid counting duplicates.
 * 
 * @param x current row index
 * @param y current column index
 * @param targetColor the color to match for counting
 * @param visited a 2D boolean array tracking visited cells
 * @return the number of connected cells of the target color
 */
    private int countConnected(int x, int y, Color targetColor, boolean[][] visited) {
        if (x < 0 || y < 0 || x >= size || y >= size) return 0;
        if (visited[x][y]) return 0;
        if (cells[x][y] == null || !cells[x][y].equals(targetColor)) return 0;

        visited[x][y] = true;

        return 1
            + countConnected(x + 1, y, targetColor, visited)
            + countConnected(x - 1, y, targetColor, visited)
            + countConnected(x, y + 1, targetColor, visited)
            + countConnected(x, y - 1, targetColor, visited);
    }

    /**
 * Checks if the specified cell is part of the largest connected group.
 *
 * @param row the row index of the cell
 * @param col the column index of the cell
 * @return true if the cell is part of the largest connected group, false otherwise
 */
    public boolean isMarked(int row, int col) {

        return largestGroup[row][col];
    }
    /**
 * Clears the marking of the largest connected group.
 * Sets all values in largestGroup to false.
 */
    public void clearMarked() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                largestGroup[i][j] = false;
            }
        }
    }
    
/**
 * Identifies and stores the largest connected group of same-colored cells.
 * Also prints the coordinates of the cells in the largest group.
 */
    public void findLargestConnectedComponent() {
        maxConnectedCount = 0;  
        largestGroup = new boolean[size][size];  // Reset the largest group tracker
        boolean[][] visited = new boolean[size][size];  // To keep track of visited cells
    
        // Iterate through every cell
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                // If the cell has not been visited and is not empty (not null)
                if (!visited[row][col] && cells[row][col] != null) {
                    boolean[][] tempVisited = new boolean[size][size];
                    // Get the size of the connected component for the current color
                    int count = countConnected(row, col, cells[row][col], tempVisited);
    
                    // If this connected component is larger, update the max count and largest group
                    if (count > maxConnectedCount) {
                        maxConnectedCount = count;
    
                        // Copy tempVisited to largestGroup to track the largest group
                        for (int i = 0; i < size; i++) {
                            for (int j = 0; j < size; j++) {
                                largestGroup[i][j] = tempVisited[i][j];
                            }
                        }
                    }
    
                    
                    for (int i = 0; i < size; i++) {
                        for (int j = 0; j < size; j++) {
                            if (tempVisited[i][j]) {
                                visited[i][j] = true;

                            }
                        }
                    }
                }
            }
        }
    
        // Print out the size of the largest connected component
        System.out.println("Largest connected group size: ");
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (largestGroup[row][col]) {
                    System.out.println("[" + row + ", " + col + "]");
                }
            }
        }
    }

    
/**
 * Calculates the score based on the size of the connected component
 * starting from cell (x, y). A valid group must have 2 or more cells.
 *
 * @param x the row index of the cell
 * @param y the column index of the cell
 * @return the calculated score; 0 if no valid group,if valid group calculate score by (n-1)^2 
 */
    public int calculateScore(int x, int y) {
        Color targetColor = cells[x][y];
        if (targetColor == null) return 0;

        boolean[][] visited = new boolean[size][size];
        int connected = countConnected(x, y, targetColor, visited);

        if (connected < 2) return 0;
        return (int)Math.pow(connected - 1, 2);
    }

/**
 * Checks if the game is over.
 * The game is not over if there's at least one removable group or the game is won.
 *
 * @return true if the game is over, false otherwise
 */
    public boolean isGameOver() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (isRemovable(i, j) || isGameWon() != false) {
                    return false;
                }
            }
        }
        return true;
    }
    /**
 * Checks if the game is over.
 * The game is not over if there's at least one removable group or the game is won.
 *
 * @return true if the game is over, false otherwise
 */
    public boolean isGameWon(){
      if(cells[size-1][0] == null){
        return true;
      }
      return false;
    }
    /**
 * Gets the current high score object.
 *
 * @return the current high score
 */
    public SameGameHighScore getHighScore(){
        return highScore;
    }

/**
 * Updates the high score if the given score is greater than the current high score.
 *
 * @param Score the score to compare and possibly update
 */
    public void uppdateHighScore(int Score){
        highScore = SameGameHighScore.load();

        if(highScore == null){
            highScore = new SameGameHighScore(0);
        }
        if(Score < highScore.getScore()){
            return;
        }
        else{
            highScore.setScore(Score);
            highScore.save();
        }
    }
/**
 * Returns a copy of the current game board.
 *
 * @return a 2D array copy of the board with Color objects
 */
    public Color[][] getBoard() {
    Color[][] copy = new Color[size][size];
    for (int x = 0; x < size; x++) {
        for (int y = 0; y < size; y++) {
            copy[x][y] = cells[x][y];
        }
    }
    return copy;
}


}


