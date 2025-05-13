import java.awt.*;
import java.awt.event.*;
import java.util.concurrent.atomic.AtomicInteger;
import javax.swing.*;

public class SameGameController extends JFrame {
    private SameGameModel sameGameModel;
    private SameGameView sameGameView;
    private AtomicInteger points;
    private JLabel scoreLabel;
    //sameGameModel.addObserver(new SoundObserver());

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
                    System.out.print(" ? ");
                }
            }
            System.out.println();
        }
    }

    public SameGameController() {
    
        sameGameModel = new SameGameModel();
        sameGameView = new SameGameView(sameGameModel);
        points = new AtomicInteger(0);
        scoreLabel = new JLabel("Points: " + points.get());

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout());
        JButton easyMode = new JButton("Easy");
        JButton mediumMode = new JButton("Medium");
        JButton hardMode = new JButton("Hard");
<<<<<<< HEAD
=======
        JButton expertMode = new JButton("Expert");
>>>>>>> 1d9a0036c6b1043f0d9066c6ac2d22789aa485a8
        JButton hint = new JButton("Hint");

        topPanel.add(easyMode);
        topPanel.add(mediumMode);
        topPanel.add(hardMode);
<<<<<<< HEAD
=======
        topPanel.add(expertMode);
>>>>>>> 1d9a0036c6b1043f0d9066c6ac2d22789aa485a8
        topPanel.add(hint);
        topPanel.add(scoreLabel);
        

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

<<<<<<< HEAD
        hint.addActionListener(e -> {
            int x = sameGameModel.findMaxConnected();
            System.out.println(x);
            //countConnected
        });
=======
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
      
        
      
    

>>>>>>> 1d9a0036c6b1043f0d9066c6ac2d22789aa485a8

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
                    printPlayingField();
                    System.out.println(sameGameModel.emptyColumn());
                } else {
                    System.out.println("Cell at (" + row + ", " + col + ") is not removable.");
                }

                if (sameGameModel.isGameOver()) {
                   
                    System.out.println("Game is over, better luck next time!");
                }
                if(sameGameModel.isGameWon()){
                    System.out.println("Winner");
                }


            }
        });

        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        /*SameGameController hej =*/ new SameGameController();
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
}
