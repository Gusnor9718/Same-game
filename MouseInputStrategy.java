import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MouseInputStrategy implements GameInputStrategy {
    private MouseAdapter mouseListener;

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
                    controller.getPoints().addAndGet(score);
                    controller.getScoreLabel().setText("Points: " + controller.getPoints().get());
                    view.repaint();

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

    @Override
    public void unregister(SameGameController controller, SameGameModel model, SameGameView view) {
        view.removeMouseListener(mouseListener);
    }
}
