import java.awt.*;
import javax.swing.ImageIcon;

public class Character {
    private KeyHandler keyHandler;
    private MapKo map;

    private Image currentGIF;
    private Image walkLeft, walkRight, walkUp, walkDown;
    private Image idleLeft, idleRight, idleUp, idleDown;
    private String lastDirection = "down";

    private int x = 100, y = 100;  // initial pos sa map
    private int normalSpeed = 2, runSpeed = 5;
    private int width = 60, height = 80;

    public Character(KeyHandler keyHandler, MapKo map) {
        this.keyHandler = keyHandler;
        this.map = map;

        // Set idle images (update paths sa actual images mo)
        idleLeft = new ImageIcon("C:\\Users\\ricop\\OneDrive\\Documents\\Desktop\\Gamedev project\\Character\\LeftCharacter-1.png.png").getImage();
        idleRight = new ImageIcon("C:\\Users\\ricop\\OneDrive\\Documents\\Desktop\\Gamedev project\\Character\\RightCharacter-1.png.png").getImage();
        idleUp = new ImageIcon("C:\\Users\\ricop\\OneDrive\\Documents\\Desktop\\Gamedev project\\Character\\BackCharacter-1.png.png").getImage();
        idleDown = new ImageIcon("C:\\Users\\ricop\\OneDrive\\Documents\\Desktop\\Gamedev project\\Character\\frontview-1.png.png").getImage();

        // For simplicity, walk = idle for now
        walkLeft = idleLeft;
        walkRight = idleRight;
        walkUp = idleUp;
        walkDown = idleDown;

        currentGIF = idleDown;
    }

    public void update() {
        int speed = keyHandler.shiftPressed() ? runSpeed : normalSpeed;
        boolean moving = false;

        int nextX = x, nextY = y;

        if(keyHandler.isLeftPressed()) { nextX -= speed; currentGIF = walkLeft; lastDirection="left"; moving=true; }
        if(keyHandler.isRightPressed()){ nextX += speed; currentGIF = walkRight; lastDirection="right"; moving=true; }
        if(keyHandler.isUpPressed())   { nextY -= speed; currentGIF = walkUp; lastDirection="up"; moving=true; }
        if(keyHandler.isDownPressed()) { nextY += speed; currentGIF = walkDown; lastDirection="down"; moving=true; }

        Rectangle nextRect = new Rectangle(nextX, nextY, width, height);
        if(!map.checkCollision(nextRect)) { x = nextX; y = nextY; }

        if(!moving) {  // reset to idle when not moving
            switch(lastDirection) {
                case "left": currentGIF=idleLeft; break;
                case "right": currentGIF=idleRight; break;
                case "up": currentGIF=idleUp; break;
                case "down": currentGIF=idleDown; break;
            }
        }
    }

    public void draw(Graphics g, int cameraX, int cameraY){
        g.drawImage(currentGIF, x - cameraX, y - cameraY, 120, 120, null);
    }

    public int getX(){ return x; }
    public int getY(){ return y; }
}
