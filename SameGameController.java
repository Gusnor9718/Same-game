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

<<<<<<< HEAD
    /**
     * Constructs a SameGameController and initializes the game GUI, model, view, and observers.
     */
    public SameGameController() {
=======
    public SameGameController() {
        /**
         * Initialize the game model
         * Attach observers to respond to model changes for sound and log printing
         * Create the view component for board
         * initionilys the start score of 0
         * 
         */
>>>>>>> eb294fa7a3896c86a1b383ede1bd8b1e161f98e5
        sameGameModel = new SameGameModel();
        sameGameModel.addObserver(new SoundObserver());                          // Add sound observer
        sameGameModel.addObserver(new SameGamePrintObserver(sameGameModel));    // Add console print observer

        sameGameView = new SameGameView(sameGameModel);
        points = new AtomicInteger(0);
        scoreLabel = new JLabel("Points: " + points.get());

        SameGameHighScore test = SameGameHighScore.load(); // Presumably for persistence or test purposes

        setInputStrategy(new MouseInputStrategy()); // Default input strategy

        setLayout(new BorderLayout());

<<<<<<< HEAD
        // Top panel with controls and score
=======
        /**
         * Create the top panel with FlowLayout to hold control buttons and score display 
         * Creating difficulty selection buttons
         * Create a hint for gameplay assistance
         */
>>>>>>> eb294fa7a3896c86a1b383ede1bd8b1e161f98e5
        JPanel topPanel = new JPanel(new FlowLayout());
        JButton easyMode = new JButton("Easy");
        JButton mediumMode = new JButton("Medium");
        JButton hardMode = new JButton("Hard");
        JButton expertMode = new JButton("Expert");
        JButton hint = new JButton("Hint");
<<<<<<< HEAD

        JTextField highScore = new JTextField("High Score: " + sameGameModel.getHighScore().getScore(), 12);
        highScore.setEditable(false);
        highScore.setBorder(null); // Optional: makes it look like a label

=======
        /**
         * Display the high score using a non-editable text field
         * removes the border for cleaner UI
         */
        JTextField highScore = new JTextField("High Score: " + sameGameModel.getHighScore().getScore(), 12);
        highScore.setEditable(false);
        highScore.setBorder(null); // optional
        
        /**
        * Add all created buttons and labels to the top panel
        * - Difficulty buttons allow the user to select game level
        * - Hint button provides gameplay hints
        * - Score and high score displays show the current and best scores
        */
>>>>>>> eb294fa7a3896c86a1b383ede1bd8b1e161f98e5
        topPanel.add(easyMode);
        topPanel.add(mediumMode);
        topPanel.add(hardMode);
        topPanel.add(expertMode);
        topPanel.add(hint);
        topPanel.add(scoreLabel);
<<<<<<< HEAD
        topPanel.add(highScore);

        add(topPanel, BorderLayout.NORTH);
        add(sameGameView, BorderLayout.CENTER);

        // Difficulty buttons logic
=======
        topPanel.add(highScore);       

        add(topPanel, BorderLayout.NORTH);
        add(sameGameView, BorderLayout.CENTER);
        /**
         * adds actionListeners to prementiond buttons with argument of @param e
         * sets difficulty (number of colors) depending on mode(easy = 2, medium = 3, hard = 4, expert = 5)
         * @param points is set to 0 for new game
         * @param scoreLable is set to show (Points: 0)
         * repaints @param sameGameView to corespond with current difficulty
         */
>>>>>>> eb294fa7a3896c86a1b383ede1bd8b1e161f98e5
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
<<<<<<< HEAD
=======
        /**
         * 
         */
        hint.addActionListener(e -> {
>>>>>>> eb294fa7a3896c86a1b383ede1bd8b1e161f98e5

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
