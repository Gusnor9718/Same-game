import java.awt.Color;

public class SameGamePrintObserver implements SameGameObserver {
    private SameGameModel model;

    public SameGamePrintObserver(SameGameModel model) {
        this.model = model;
    }

    @Override
    public void onEvent(String eventType) {
        if (eventType.equals("print")) {
            printPlayingField();
        }
    }

    private void printPlayingField() {  
        Color board[][] = model.getBoard();
        for (int y = 0; y < model.getSize(); y++) {
            for (int x = 0; x < model.getSize(); x++) {
                Color cell = board[y][x];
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
