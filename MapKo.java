import java.awt.*;
import javax.swing.ImageIcon;

public class MapKo {
    private Image background;

    public MapKo() {
        background = new ImageIcon("C:\\Users\\ricop\\OneDrive\\Documents\\Desktop\\Gamedev project\\Map\\map1ikodane.png").getImage();
    }

    public void draw(Graphics g, int cameraX, int cameraY) {
        g.drawImage(background, -cameraX, -cameraY, null);
    }

    public int getWidth() { return background.getWidth(null); }
    public int getHeight() { return background.getHeight(null); }

    public boolean checkCollision(Rectangle playerRect) { return false; }
}
