import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * NOTE:
 * This listener is NOT used if you are using Key Bindings in Window.java.
 * Keeping it here only as an alternative approach.
 */
public class KeyboardListener extends KeyAdapter {

    // Direction constants
    private static final int RIGHT = 1;
    private static final int LEFT  = 2;
    private static final int UP    = 3;
    private static final int DOWN  = 4;

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {

            case KeyEvent.VK_RIGHT:
                if (ThreadsController.directionSnake != LEFT) {
                    ThreadsController.directionSnake = RIGHT;
                }
                break;

            case KeyEvent.VK_LEFT:
                if (ThreadsController.directionSnake != RIGHT) {
                    ThreadsController.directionSnake = LEFT;
                }
                break;

            case KeyEvent.VK_UP:
                if (ThreadsController.directionSnake != DOWN) {
                    ThreadsController.directionSnake = UP;
                }
                break;

            case KeyEvent.VK_DOWN:
                if (ThreadsController.directionSnake != UP) {
                    ThreadsController.directionSnake = DOWN;
                }
                break;

            default:
                break;
        }
    }
}