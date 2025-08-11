import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener {
    private GameFrame frame;
    private Timer timer;
    private Bucket bucket;
    private Image bgImage, bucketImage, coinImage, poopImage;
    private ArrayList<GameObject> objects;
    private Random random;
    private int score;
    private boolean gameOver;

    private JButton restartBtn;
    private JButton menuBtn;
    private JButton muteBtn;

    public GamePanel(GameFrame frame) {
        this.frame = frame;
        setPreferredSize(new Dimension(800, 600));

        // Load and scale images
        bgImage = new ImageIcon("assets/bgimg.png").getImage()
                .getScaledInstance(800, 600, Image.SCALE_SMOOTH);

        bucketImage = new ImageIcon("assets/basket.png").getImage()
                .getScaledInstance(80, 60, Image.SCALE_SMOOTH);

        coinImage = new ImageIcon("assets/coin.png").getImage()
                .getScaledInstance(32, 32, Image.SCALE_SMOOTH);

        poopImage = new ImageIcon("assets/poop.png").getImage()
                .getScaledInstance(32, 32, Image.SCALE_SMOOTH);

        // Key bindings for bucket movement
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("LEFT"), "moveLeft");
        getActionMap().put("moveLeft", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!gameOver) bucket.moveLeft();
            }
        });

        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("RIGHT"), "moveRight");
        getActionMap().put("moveRight", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!gameOver) bucket.moveRight(getWidth());
            }
        });


        // Create bucket
        bucket = new Bucket(350, 500, 15, bucketImage);

        objects = new ArrayList<>();
        random = new Random();

        score = 0;
        gameOver = false;

        // Buttons for Game Over
        restartBtn = new JButton("Restart");
        restartBtn.setBounds(340, 300, 120, 40);
        restartBtn.addActionListener(e -> restartGame());
        restartBtn.setVisible(false);
        add(restartBtn);

        menuBtn = new JButton("Menu");
        menuBtn.setBounds(340, 350, 120, 40);
        menuBtn.addActionListener(e -> frame.showMenu());
        menuBtn.setVisible(false);
        add(menuBtn);

        // Mute Button

        muteBtn = new JButton(SoundManager.isMuted ? "Unmute" : "Mute");
        muteBtn.setBounds(600, 10, 80, 30); // moved a bit left to make room for menu
        muteBtn.addActionListener(e -> {
            SoundManager.toggleMute();
            muteBtn.setText(SoundManager.isMuted ? "Unmute" : "Mute");
            if (!SoundManager.isMuted) {
                SoundManager.playMusic("assets/bgmusic.wav");
            }
        });
        add(muteBtn);

        // Main Menu Button (top-right corner)
        JButton topMenuBtn = new JButton("Menu");
        topMenuBtn.setBounds(690, 10, 80, 30);
        topMenuBtn.addActionListener(e -> frame.showMenu());
        add(topMenuBtn);

        setLayout(null);

        // Start background music
        SoundManager.playMusic("assets/bgmusic.wav");

        // Game loop timer
        timer = new Timer(16, this); // ~60 FPS
        timer.start();

        // Request focus so key listener works
        SwingUtilities.invokeLater(() -> requestFocusInWindow());

    }

    private void restartGame() {
        score = 0;
        objects.clear();
        bucket.x = 350;
        gameOver = false;
        restartBtn.setVisible(false);
        menuBtn.setVisible(false);
        SoundManager.playMusic("assets/bgmusic.wav");
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            // Randomly spawn coins or poop
            if (random.nextInt(30) == 0) {
                objects.add(new Coin(random.nextInt(760), 0, 5 + random.nextInt(3), coinImage));
            }
            if (random.nextInt(50) == 0) {
                objects.add(new Poop(random.nextInt(760), 0, 5 + random.nextInt(3), poopImage));
            }

            // Update positions
            Iterator<GameObject> it = objects.iterator();
            while (it.hasNext()) {
                GameObject obj = it.next();
                obj.update();

                // Remove off-screen objects
                if (obj.y > 600) {
                    it.remove();
                    continue;
                }

                // Check collision
                if (obj.getBounds().intersects(bucket.getBounds())) {
                    if (obj instanceof Coin) {
                        score++;
                        SoundManager.playSound("assets/coin.wav"); // Optional: add coin sound
                        it.remove();
                    } else if (obj instanceof Poop) {
                        gameOver = true;
                        timer.stop();
                        ScoreManager.updateHighScore(score);
                        restartBtn.setVisible(true);
                        menuBtn.setVisible(true);
                        SoundManager.stopMusic();
                        SoundManager.playSound("assets/gameover.wav");
                    }
                }
            }
        }

        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw background
        g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), null);

        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);

        // Draw high score when game over
        if (gameOver) {
            g.setFont(new Font("Arial", Font.BOLD, 28));
            g.drawString("High Score: " + ScoreManager.getHighScore(), 300, 250);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Game Over!", 350, 220);
        }

        // Draw bucket
        bucket.draw(g);

        // Draw coins and poop
        for (GameObject obj : objects) {
            obj.draw(g);
        }
    }



}
