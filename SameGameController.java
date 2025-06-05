import java.awt.*;
import java.util.concurrent.atomic.AtomicInteger;
import javax.swing.*;

/**
 * The SameGameController class is the main controller for the SameGame application.
 * It sets up the user interface, initializes the model and view, handles user interaction,
 * and manages game observers and input strategies.
 */
public class SameGameController extends JFrame {
    private SameGameModel sameGameModel;
    private SameGameView sameGameView;
    private SameGameHighScore sameGameHighScore;
    private AtomicInteger points;
    private JLabel scoreLabel;
    private GameInputStrategy inputStrategy;

    /**
     * Constructs a SameGameController and initializes the game GUI, model, view, and observers.
     */
    public SameGameController() {
        sameGameModel = new SameGameModel();
        sameGameModel.addObserver(new SoundObserver());                          // Add sound observer
        sameGameModel.addObserver(new SameGamePrintObserver(sameGameModel));    // Add console print observer

        sameGameView = new SameGameView(sameGameModel);
        points = new AtomicInteger(0);
        scoreLabel = new JLabel("Points: " + points.get());

        SameGameHighScore test = SameGameHighScore.load(); // Presumably for persistence or test purposes

        setInputStrategy(new MouseInputStrategy()); // Default input strategy

        setLayout(new BorderLayout());

        // Top panel with controls and score
        JPanel topPanel = new JPanel(new FlowLayout());
        JButton easyMode = new JButton("Easy");
        JButton mediumMode = new JButton("Medium");
        JButton hardMode = new JButton("Hard");
        JButton expertMode = new JButton("Expert");
        JButton hint = new JButton("Hint");

        JTextField highScore = new JTextField("High Score: " + sameGameModel.getHighScore().getScore(), 12);
        highScore.setEditable(false);
        highScore.setBorder(null); // Optional: makes it look like a label

        topPanel.add(easyMode);
        topPanel.add(mediumMode);
        topPanel.add(hardMode);
        topPanel.add(expertMode);
        topPanel.add(hint);
        topPanel.add(scoreLabel);
        topPanel.add(highScore);

        add(topPanel, BorderLayout.NORTH);
        add(sameGameView, BorderLayout.CENTER);

        // Difficulty buttons logic
        easyMode.addActionListener(e -> {
            sameGameModel.setDifficulty(2);
            points.set(0);
            scoreLabel.setText("Points: 0");
            sameGameView.repaint();
        });

        mediumMode.addActionListener(e -> {
            sameGameModel.setDifficulty(3);
            points.set(0);
            scoreLabel.setText("Points: 0");
            sameGameView.repaint();
        });

        hardMode.addActionListener(e -> {
            sameGameModel.setDifficulty(4);
            points.set(0);
            scoreLabel.setText("Points: 0");
            sameGameView.repaint();
        });

        expertMode.addActionListener(e -> {
            sameGameModel.setDifficulty(5);
            points.set(0);
            scoreLabel.setText("Points: 0");
            sameGameView.repaint();
        });

        // Hint button logic
        hint.addActionListener(e -> {
            sameGameModel.findLargestConnectedComponent();
            sameGameView.repaint();
        });

        pack(); // Sizes the frame to fit the preferred size of its components
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    /**
     * Launches the SameGame application.
     *
     * @param args Command-line arguments (unused).
     */
    public static void main(String[] args) {
        new SameGameController();
    }

    // Getter and setter methods

    public SameGameModel getSameGameModel() {
        return sameGameModel;
    }

    public void setSameGameModel(SameGameModel sameGameModel) {
        this.sameGameModel = sameGameModel;
    }

    public SameGameView getSameGameView() {
        return sameGameView;
    }

    public void setSameGameView(SameGameView sameGameView) {
        this.sameGameView = sameGameView;
    }

    public AtomicInteger getPoints() {
        return points;
    }

    public void setPoints(AtomicInteger points) {
        this.points = points;
    }

    public JLabel getScoreLabel() {
        return scoreLabel;
    }

    public void setScoreLabel(JLabel scoreLabel) {
        this.scoreLabel = scoreLabel;
    }

    /**
     * Sets a new input strategy and re-registers input listeners accordingly.
     *
     * @param newStrategy The new GameInputStrategy to use.
     */
    public void setInputStrategy(GameInputStrategy newStrategy) {
        if (inputStrategy != null) {
            inputStrategy.unregister(this, sameGameModel, sameGameView);
        }
        inputStrategy = newStrategy;
        if (inputStrategy != null) {
            inputStrategy.register(this, sameGameModel, sameGameView);
        }
    }
}
