import java.awt.*;
import javax.swing.*;
public class SameGameView extends JPanel {

    private SameGameModel sameGameModel;

    public SameGameView(SameGameModel sameGameModel) {
        this.sameGameModel = sameGameModel;
        int size = sameGameModel.getSize() * sameGameModel.getBOX_SIZE();
        setPreferredSize(new Dimension(size, size));
    }
    
    
   

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int boxSize = sameGameModel.getBOX_SIZE();
    
        for (int row = 0; row < sameGameModel.getSize(); row++) {
            for (int col = 0; col < sameGameModel.getSize(); col++) {
                Color color = sameGameModel.getCell(row, col);
    
                if (color != null) {
                    g.setColor(color);
                    g.fillOval(col * boxSize, row * boxSize, boxSize, boxSize);
    
                    
                    if (sameGameModel.isMarked(row, col)) {
                        g.setColor(Color.BLACK); // or any contrast color
                        g.drawOval(col * boxSize, row * boxSize, boxSize, boxSize);
                        g.drawOval(col * boxSize + 1, row * boxSize + 1, boxSize - 2, boxSize - 2); 
                    }
                }
            }
        }
        sameGameModel.clearMarked();
    }

    @Override
    protected void paintComponentMax(int x, int y, boolean[][] visited){
        for(int i = 0; i < size; i++){
            for(int j = 0; j < size; j++){
                if(visited[i][j]){
                    
                }
            }
        }

    }
}

