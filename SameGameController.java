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

    

   /*    for (int row = 0; row < sameGameModel.getSize(); row++) {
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
    }*/

    public SameGameController() {
    
        sameGameModel = new SameGameModel();
        sameGameModel.addObserver(new SoundObserver());
        sameGameModel.addObserver(new SameGamePrintObserver(sameGameModel));
        sameGameView = new SameGameView(sameGameModel);
        points = new AtomicInteger(0);
        scoreLabel = new JLabel("Points: " + points.get());
        SameGameHighScore test = SameGameHighScore.load();

        setInputStrategy(new MouseInputStrategy());

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout());
        JButton easyMode = new JButton("Easy");
        JButton mediumMode = new JButton("Medium");
        JButton hardMode = new JButton("Hard");
        JButton expertMode = new JButton("Expert");
        JButton hint = new JButton("Hint");
        JTextField highScore = new JTextField("High Score: " + sameGameModel.getHighScore().getScore(), 12);
        highScore.setEditable(false);
        highScore.setBorder(null); // optional


        

        topPanel.add(easyMode);
        topPanel.add(mediumMode);
        topPanel.add(hardMode);
        topPanel.add(expertMode);
        topPanel.add(hint);
        topPanel.add(scoreLabel);
        topPanel.add(highScore);
        

        add(topPanel, BorderLayout.NORTH);
        add(sameGameView, BorderLayout.CENTER);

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
