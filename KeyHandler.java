import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {
    private boolean up, down, left, right, shift;

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyPressed(KeyEvent e) {
        switch(e.getKeyCode()) {
            case KeyEvent.VK_UP: up=true; break;
            case KeyEvent.VK_DOWN: down=true; break;
            case KeyEvent.VK_LEFT: left=true; break;
            case KeyEvent.VK_RIGHT: right=true; break;
            case KeyEvent.VK_SHIFT: shift=true; break;
        }
    }
    @Override public void keyReleased(KeyEvent e) {
        switch(e.getKeyCode()) {
            case KeyEvent.VK_UP: up=false; break;
            case KeyEvent.VK_DOWN: down=false; break;
            case KeyEvent.VK_LEFT: left=false; break;
            case KeyEvent.VK_RIGHT: right=false; break;
            case KeyEvent.VK_SHIFT: shift=false; break;
        }
    }

    public boolean isUpPressed() { return up; }
    public boolean isDownPressed() { return down; }
    public boolean isLeftPressed() { return left; }
    public boolean isRightPressed() { return right; }
    public boolean shiftPressed() { return shift; }
}
