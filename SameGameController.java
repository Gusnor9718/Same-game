import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

public class SameGameController extends JDialog {

    private SameGameModel sameGameModel;
    private SameGameView sameGameView;
    
    
    public void printPlayingField() {
        for (int row = 0; row < sameGameModel.getSize(); row++) {
            for (int col = 0; col < sameGameModel.getSize(); col++) {
                Color cell = sameGameModel.getCell(row, col);
                if (cell == null) {
                    System.out.print(" . ");
                } else if (cell.equals(Color.RED)) {
                    System.out.print(" R ");
                } else if (cell.equals(Color.BLUE)) {
                    System.out.print(" B ");
                } else if (cell.equals(Color.GREEN)) {
                    System.out.print(" G ");
                } else if (cell.equals(Color.YELLOW)) {
                    System.out.print(" Y ");
                } else if (cell.equals(Color.MAGENTA)) {
                    System.out.print(" M ");
                } else {
                    System.out.print(" ? "); // Unknown color
                }
            }
            System.out.println();
        }
    }

   
    

    public SameGameController() {
        sameGameModel = new SameGameModel();
        sameGameView = new SameGameView(sameGameModel);
        //for debugging
        System.out.println("Initial playing field");
        printPlayingField();
        sameGameView.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
                int row = y / sameGameModel.getBOX_SIZE();
                int col = x / sameGameModel.getBOX_SIZE();
                

                if (sameGameModel.isRemovable(row, col)) {
                    System.out.println("Group at (" + row + ", " + col + ") is removable.");
                    sameGameModel.removeGroup(row,col);
                    sameGameView.repaint();
                    // For debugging
                    System.out.println("Field after current move");
                    printPlayingField();
                    System.out.println(sameGameModel.emptyColumn());
                    
                } else {
                    System.out.println("Cell at (" + row + ", " + col + ") is not removable.");
                }
            }
        });


        add(sameGameView);
        pack();
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new SameGameController();
    }
}
