import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Map + Character Test");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            KeyHandler keyHandler = new KeyHandler();
            GamePanel panel = new GamePanel(keyHandler);

            frame.add(panel);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
