import java.awt.Color;

/**
 * The SameGamePrintObserver class observes changes in the SameGameModel
 * and prints the current state of the game board to the console
 * when the "print" event is triggered.
 */
public class SameGamePrintObserver implements SameGameObserver {

    private SameGameModel model;

    /**
     * Constructs a SameGamePrintObserver with a reference to the game model.
     *
     * @param model The SameGameModel instance to observe.
     */
    public SameGamePrintObserver(SameGameModel model) {
        this.model = model;
    }

    /**
     * Responds to game events. If the event type is "print",
     * the current state of the game board is printed.
     *
     * @param eventType A string representing the type of event (e.g., "print").
     */
    @Override
    public void onEvent(String eventType) {
        if (eventType.equals("print")) {
            printPlayingField();
        }
    }

    /**
     * Prints the current state of the game board to the console.
     * Each color is represented by a specific letter:
     * R = Red, B = Blue, G = Green, Y = Yellow, M = Magenta, . = Empty, and unkown = ?
     */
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
