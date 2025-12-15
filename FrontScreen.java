import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class FrontScreen extends JFrame {

    private Image bgImage;

    public FrontScreen() {
        setTitle("Lose Below - Main Menu");
        setSize(830, 595);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Load background image
        String imagePath = "C:\\Users\\ricop\\OneDrive\\Documents\\Desktop\\Gamedev project\\Frontview\\BG.png";
        ImageIcon icon = new ImageIcon(imagePath);

        if (icon.getIconWidth() <= 0) {
            System.out.println("IMAGE NOT FOUND at: " + imagePath);
        } else {
            System.out.println("IMAGE LOADED: " + icon.getIconWidth() + "x" + icon.getIconHeight());
            bgImage = icon.getImage();
        }

        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (bgImage != null) {
                    g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
                } else {
                    g.setColor(Color.BLACK);
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };
        panel.setLayout(null);

        Font buttonFont = new Font("Verdana", Font.BOLD, 22);

        // BUTTON COLORS
        Color baseColor = new Color(80, 80, 80);
        Color hoverColor = new Color(120, 120, 120);
        Color textColor = new Color(255, 255, 255);
        Color textGlow = new Color(255, 255, 255, 120);

        JButton startButton = createGamerButton("START GAME", buttonFont, baseColor, hoverColor, textColor, textGlow);
        JButton exitButton = createGamerButton("EXIT", buttonFont, baseColor, hoverColor, textColor, textGlow);

        startButton.setBounds(300, 380, 230, 55);
        exitButton.setBounds(300, 455, 230, 55);

        // START button → open MapWindow
        startButton.addActionListener(e -> buttonClickAnimation(startButton, () -> {
            dispose();
            SwingUtilities.invokeLater(() -> new MapWindow());
        }));

        // EXIT
        exitButton.addActionListener(e -> buttonClickAnimation(exitButton, () -> System.exit(0)));

        panel.add(startButton);
        panel.add(exitButton);

        add(panel);
        setVisible(true);
    }

    // --- NEW BUTTON STYLE HERE ---
    private JButton createGamerButton(String text, Font font, Color baseColor, Color hoverColor, Color textColor, Color textGlow) {
        JButton btn = new JButton(text) {
            private boolean hovered = false;

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Modern gradient
                GradientPaint gp = new GradientPaint(
                        0, 0, hovered ? hoverColor.brighter() : baseColor,
                        0, getHeight(), hovered ? hoverColor.darker() : baseColor.darker()
                );
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

                // Inner soft glow on hover
                if (hovered) {
                    g2.setColor(new Color(255, 255, 255, 60));
                    g2.fillRoundRect(2, 2, getWidth() - 4, getHeight() - 4, 20, 20);
                }

                g2.setFont(font);
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent()) / 2 - 4;

                // Glow text layer
                g2.setColor(textGlow);
                g2.drawString(getText(), x + 2, y + 2);

                // Main text
                g2.setColor(textColor);
                g2.drawString(getText(), x, y);

                g2.dispose();
            }

            @Override
            public void updateUI() {
                super.updateUI();
                setContentAreaFilled(false);
                setFocusPainted(false);
                setBorderPainted(false);
                setCursor(new Cursor(Cursor.HAND_CURSOR));
            }
        };

        // Hover detection
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                try { btn.getClass().getDeclaredField("hovered").setBoolean(btn, true); } catch(Exception ignored){}
                btn.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                try { btn.getClass().getDeclaredField("hovered").setBoolean(btn, false); } catch(Exception ignored){}
                btn.repaint();
            }
        });

        return btn;
    }
    // --- END OF NEW BUTTON STYLE ---

    private void buttonClickAnimation(JButton button, Runnable action) {
        final int originalY = button.getY();
        Timer anim = new Timer(10, null);
        final int[] frame = {0};
        anim.addActionListener(e -> {
            frame[0]++;
            int offset = (int)(Math.sin(frame[0] * 0.4) * 6);
            button.setLocation(button.getX(), originalY + offset);
            if (frame[0] > 15) {
                button.setLocation(button.getX(), originalY);
                ((Timer)e.getSource()).stop();
                action.run();
            }
        });
        anim.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrontScreen());
    }
}
