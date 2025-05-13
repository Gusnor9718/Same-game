import java.awt.Color;
public class SameGamePrintGame implements SameGameObserver {

    @Override
    public void updateObserver(SameGameModel sameGameModel) {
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
                    System.out.print(" ? ");
                }
            }
            System.out.println();
        }
    }
}