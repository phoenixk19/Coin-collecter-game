import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MenuPanel extends JPanel {

    public MenuPanel(GameFrame frame) {
        setPreferredSize(new Dimension(800, 600));
        setLayout(new GridBagLayout()); // Better for centering

        // Title
        JLabel title = new JLabel("Coin Catcher", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 48));
        title.setForeground(new Color(255, 215, 0)); // gold color

        // Buttons
        JButton startBtn = createStyledButton("Start");
        startBtn.addActionListener(e -> frame.startGame());

        JButton muteBtn = createStyledButton(SoundManager.isMuted ? "Unmute" : "Mute");
        muteBtn.addActionListener((ActionEvent e) -> {
            SoundManager.toggleMute();
            muteBtn.setText(SoundManager.isMuted ? "Unmute" : "Mute");
        });

        JButton exitBtn = createStyledButton("Exit");
        exitBtn.addActionListener(e -> System.exit(0));

        // Layout
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 0, 15, 0);
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.CENTER;

        gbc.gridy = 0;
        add(title, gbc);

        gbc.gridy = 1;
        add(startBtn, gbc);

        gbc.gridy = 2;
        add(muteBtn, gbc);

        gbc.gridy = 3;
        add(exitBtn, gbc);
    }

    // Custom button styling
    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Button background color
                GradientPaint gp = new GradientPaint(0, 0, new Color(255, 140, 0),
                        0, getHeight(), new Color(255, 69, 0));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

                super.paintComponent(g);
                g2.dispose();
            }
        };

        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setPreferredSize(new Dimension(180, 45));

        // Hover effect
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setForeground(Color.YELLOW);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setForeground(Color.WHITE);
            }
        });

        return btn;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Background gradient
        Graphics2D g2 = (Graphics2D) g;
        GradientPaint gp = new GradientPaint(0, 0, new Color(30, 30, 60),
                0, getHeight(), new Color(60, 60, 120));
        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());
    }
}
