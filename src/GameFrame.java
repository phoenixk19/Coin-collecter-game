import javax.swing.*;

public class GameFrame extends JFrame {
    public GameFrame() {
        setTitle("Coin Catcher");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setContentPane(new MenuPanel(this));
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void startGame() {
        setContentPane(new GamePanel(this));
        revalidate();
    }

    public void showMenu() {
        setContentPane(new MenuPanel(this));
        revalidate();
    }
}
