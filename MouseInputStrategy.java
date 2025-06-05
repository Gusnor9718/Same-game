import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * The MouseInputStrategy class defines a concrete input strategy that handles
 * mouse clicks to interact with the SameGame board.
 * 
 * It translates click positions into board coordinates, checks if a group of
 * blocks can be removed, updates the score, and triggers game state changes.
 */
public class MouseInputStrategy implements GameInputStrategy {

    private MouseAdapter mouseListener;

    /**
     * Registers the mouse input strategy by attaching a MouseAdapter
     * to the game view. Handles user clicks for selecting and removing groups.
     *
     * @param controller The SameGameController instance managing score and view.
     * @param model      The SameGameModel instance representing game state.
     * @param view       The SameGameView component displaying the game.
     */
    @Override
    public void register(SameGameController controller, SameGameModel model, SameGameView view) {
        mouseListener = new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
                int row = y / model.getBOX_SIZE();
                int col = x / model.getBOX_SIZE();

                if (model.isRemovable(row, col)) {
                    int score = model.calculateScore(row, col);
                    model.removeGroup(row, col);

                    // Update score and UI
                    controller.getPoints().addAndGet(score);
                    controller.getScoreLabel().setText("Points: " + controller.getPoints().get());
                    view.repaint();

                    // Check game state
                    if (model.isGameOver()) {
                        System.out.println("Game is over.");
                    }
                    if (model.isGameWon()) {
                        model.uppdateHighScore(controller.getPoints().get());
                        System.out.println("You won!");
                    }
                }
            }
        };

        view.addMouseListener(mouseListener);
    }

    /**
     * Unregisters the input strategy by removing the mouse listener from the view.
     *
     * @param controller The SameGameController instance (not used here directly).
     * @param model      The SameGameModel instance (not used here directly).
     * @param view       The SameGameView to remove the listener from.
     */
    @Override
    public void unregister(SameGameController controller, SameGameModel model, SameGameView view) {
        view.removeMouseListener(mouseListener);
    }
}
