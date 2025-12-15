    import java.awt.*;
    import javax.swing.*;

    public class GamePanel extends JPanel {
        private MapKo map;
        private Character player;
        private KeyHandler keyHandler;
        private int cameraX=0, cameraY=0;

        public static final int WIDTH=800, HEIGHT=600;

        public GamePanel(KeyHandler keyHandler) {
            this.keyHandler = keyHandler;
            this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
            this.setDoubleBuffered(true);

            map = new MapKo();
            player = new Character(keyHandler, map);

            setFocusable(true);
            requestFocusInWindow();
            addKeyListener(keyHandler);

            Timer timer = new Timer(16, e -> { update(); repaint(); });
            timer.start();
        }

        public void update() {
            player.update();
            cameraX = player.getX() - WIDTH/2 + 60;
            cameraY = player.getY() - HEIGHT/2 + 60;

            cameraX = Math.max(0, Math.min(cameraX, map.getWidth()-WIDTH));
            cameraY = Math.max(0, Math.min(cameraY, map.getHeight()-HEIGHT));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            map.draw(g, cameraX, cameraY);
            player.draw(g, cameraX, cameraY);
        }
    }
