import java.awt.*;
import java.util.concurrent.atomic.AtomicInteger;
import javax.swing.*;

public class SameGameController extends JFrame {
    private SameGameModel sameGameModel;
    private SameGameView sameGameView;
    private SameGameHighScore sameGameHighScore;
    private AtomicInteger points;
    private JLabel scoreLabel;
    private GameInputStrategy inputStrategy;

    public SameGameController() {
        /**
         * Initialize the game model
         * Attach observers to respond to model changes for sound and log printing
         * Create the view component for board
         * initionilys the start score of 0
         * 
         */
        sameGameModel = new SameGameModel();
        sameGameModel.addObserver(new SoundObserver());
        sameGameModel.addObserver(new SameGamePrintObserver(sameGameModel));
        sameGameView = new SameGameView(sameGameModel);
        points = new AtomicInteger(0);
        scoreLabel = new JLabel("Points: " + points.get());
        SameGameHighScore test = SameGameHighScore.load();

        setInputStrategy(new MouseInputStrategy());

        setLayout(new BorderLayout());

        /**
         * Create the top panel with FlowLayout to hold control buttons and score display 
         * Creating difficulty selection buttons
         * Create a hint for gameplay assistance
         */
        JPanel topPanel = new JPanel(new FlowLayout());
        JButton easyMode = new JButton("Easy");
        JButton mediumMode = new JButton("Medium");
        JButton hardMode = new JButton("Hard");
        JButton expertMode = new JButton("Expert");
        JButton hint = new JButton("Hint");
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
        topPanel.add(easyMode);
        topPanel.add(mediumMode);
        topPanel.add(hardMode);
        topPanel.add(expertMode);
        topPanel.add(hint);
        topPanel.add(scoreLabel);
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
        /**
         * 
         */
        hint.addActionListener(e -> {

            sameGameModel.findLargestConnectedComponent();
            sameGameView.repaint();

        });
      
          /* 
        sameGameView.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
                int row = y / sameGameModel.getBOX_SIZE();
                int col = x / sameGameModel.getBOX_SIZE();
                

                if (sameGameModel.isRemovable(row, col)) {
                    int score = sameGameModel.calculateScore(row, col);

                    sameGameModel.removeGroup(row, col);
                    points.addAndGet(score);
                    scoreLabel.setText("Points: " + points.get());
                  
                    sameGameView.repaint();

                    System.out.println("Field after move:");
                    

                    //System.out.println(sameGameModel.emptyColumn());
                } else {
                    System.out.println("Cell at (" + row + ", " + col + ") is not removable.");
                }

                if (sameGameModel.isGameOver()) {
                   
                    System.out.println("Game is over, better luck next time!");
                }
                if(sameGameModel.isGameWon()){
                    int b = points.get();
                    sameGameModel.uppdateHighScore(b);
                    
                    System.out.println("Winner");
                }


            }
        });
*/
        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new SameGameController();
    }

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
