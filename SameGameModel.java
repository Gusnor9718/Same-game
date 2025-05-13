import java.awt.Color;
import java.util.Random;

public class SameGameModel {
    private final int BOX_SIZE = 60;
    private int size;
    private Color[][] cells;
    private boolean[][] marked;
    //private int row;
    //private int col;

    public SameGameModel() {
        size = 10;
        cells = new Color[10][10];
        marked = false;
        fillRandomColors();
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
        if (val < 0 || val > 4) {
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
        if (targetColor == null) return false;
        boolean[][] visited = new boolean[size][size];
        return countConnected(x, y, targetColor, visited) >= 2;
    }

    public void removeGroup(int x, int y) {
        Color targetColor = cells[x][y];
        if (targetColor == null) return;
        boolean[][] visited = new boolean[size][size];

        removeConnected(x, y, targetColor, visited);
        updatePosistion();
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
                if (isRemovable(i, j)) {
                    return false;
                }
            }
        }
        return true;
    }

    public void findMaxConnected(){
        int result = 0;
        int x;
        int y;
        boolean[][] visited = new boolean[size][size];
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                if(isRemovable(i, j)){
                    if(calculateScore(i, j)> result){
                        clearMarked(visited);
                        result = calculateScore(i, j);
                        countConnected(i, j, cells[i][j], visited);
                        x = i;
                        y = j;
                    }
                }
            }
        }

        paintComponentMax(x, y, visited);
    }
    public void clearMarked(boolean[][] visited){
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                visited[i][j] = false;
            }
        }
    }
        
}


