import java.awt.*;
import javax.swing.*;

/**
 * The visual representation of the SameGame board.
 * 
 * This class extends JPanel and draws the current state of the game
 * based on the data provided by the SameGameModel.
 * 
 * It displays each non-null cell as a colored oval. If a cell is marked 
 * (e.g., part of the largest connected group), it is outlined to highlight it.
 */
public class SameGameView extends JPanel {

    private SameGameModel sameGameModel;

    /**
     * Constructs a SameGameView with a reference to the game model.
     * Sets the preferred size of the panel based on the size of the board and cell dimensions.
     *
     * @param sameGameModel the model representing the game state
     */
    public SameGameView(SameGameModel sameGameModel) {
        this.sameGameModel = sameGameModel;
        int size = sameGameModel.getSize() * sameGameModel.getBOX_SIZE();
        setPreferredSize(new Dimension(size, size));
    }

    /**
     * Paints the game board.
     * 
     * Each cell is drawn as a filled oval using its color. If the cell is marked,
     * a black outline is drawn around it to distinguish it as part of the largest group.
     * 
     * After painting, all marks are cleared from the model.
     *
     * @param g the Graphics object used for drawing
     */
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
                        g.setColor(Color.BLACK);
                        g.drawOval(col * boxSize, row * boxSize, boxSize, boxSize);
                        g.drawOval(col * boxSize + 1, row * boxSize + 1, boxSize - 2, boxSize - 2); 
                    }
                }
            }
        }

        
        sameGameModel.clearMarked();
        if (sameGameModel.isGameWon()) {
            g.setColor(Color.BLACK);
            g.setFont(new Font("SansSerif", Font.BOLD, 48));
            FontMetrics fm = g.getFontMetrics();
            String message = "Winner!";
            int x = (getWidth() - fm.stringWidth(message)) / 2;
            int y = getHeight() / 2;
            g.drawString(message, x, y);
        }
        if(sameGameModel.isGameOver()){
            g.setColor(Color.BLACK);
            g.setFont(new Font("SansSerif", Font.BOLD, 48));
            FontMetrics fm = g.getFontMetrics();
            String message = "You lost!";
            int x = (getWidth() - fm.stringWidth(message)) / 2;
            int y = getHeight() / 2;
            g.drawString(message, x, y);

        }
    }
}
