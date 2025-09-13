package Main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class movementHandler implements KeyListener {

    public boolean left_pressed;
    public boolean right_pressed;
    public boolean reset;




    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_D) {
            right_pressed = true;
        }
        if (code == KeyEvent.VK_A) {
            left_pressed = true;
        }
        if (code == KeyEvent.VK_R) {
            reset = true;
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_D) {
            right_pressed = false;
        }
        if (code == KeyEvent.VK_A) {
            left_pressed = false;
        }
        if (code == KeyEvent.VK_R) {
            reset = false;
        }
    }
}
