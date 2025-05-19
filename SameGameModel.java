import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SameGameModel {
    private final int BOX_SIZE = 60;
    private int size;
    private Color[][] cells;
    private boolean[][] largestGroup;
    private int maxConnectedCount;
    private SameGameHighScore highScore;
    private List<SameGameObserver> observers = new ArrayList<>();
    

    public void addObserver(SameGameObserver observer){
        observers.add(observer);
    }
    public void notifyObservers(String soundType){
        for(SameGameObserver o : observers){
            o.onEvent(soundType);
        }
    }
   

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

        
    private void fillRandomColors() {
        Color[] palette = {Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, Color.MAGENTA};
        Random rand = new Random();

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                cells[row][col] = palette[rand.nextInt(palette.length)];
            }
        }
    }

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

    public int getBOX_SIZE() {
        return BOX_SIZE;
    }

    public int getSize() {
        return size;
    }

    public Color getCell(int row, int col) {
        if (row >= 0 && col >= 0 && row < size && col < size) {
            return cells[row][col];
        }
        return null;
    }

    public boolean isRemovable(int x, int y) {
        Color targetColor = cells[x][y];
        if (targetColor == null) {
            
            return false;}
        boolean[][] visited = new boolean[size][size];
        return countConnected(x, y, targetColor, visited) >= 2;
    }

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

    public String emptyColumn() {
        for (int col = size-1; col >= 0; col--) {
            if (cells[size - 1][col] == null) {
                shiftColumnsLeftFrom(col);
                //return "Shifted left from empty column at " + col;
            }
        }
        return "No empty columns in the last row";
    }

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

    public boolean isMarked(int row, int col) {

        return largestGroup[row][col];
    }
    public void clearMarked() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                largestGroup[i][j] = false;
            }
        }
    }
    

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

    

    public int calculateScore(int x, int y) {
        Color targetColor = cells[x][y];
        if (targetColor == null) return 0;

        boolean[][] visited = new boolean[size][size];
        int connected = countConnected(x, y, targetColor, visited);

        if (connected < 2) return 0;
        return (int)Math.pow(connected - 1, 2);
    }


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
    public boolean isGameWon(){
      if(cells[size-1][0] == null){
        return true;
      }
      return false;
    }
    
    public SameGameHighScore getHighScore(){
        return highScore;
    }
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


