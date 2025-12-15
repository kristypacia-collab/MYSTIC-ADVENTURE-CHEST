import javax.swing.*;

public class MapWindow extends JFrame {

    public MapWindow() {
        setTitle("Lose Below - Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        KeyHandler keyHandler = new KeyHandler();
        GamePanel gamePanel = new GamePanel(keyHandler);

        add(gamePanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MapWindow());
    }
}
