import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // Always create Swing UI on the Event Dispatch Thread (EDT) for thread-safety.
        SwingUtilities.invokeLater(() -> {
            Window window = new Window();

            // Basic window configuration.
            window.setTitle("Snake Game");
            window.setSize(420, 460);              // Comfortable size for a 20x20 grid
            window.setResizable(false);            // Prevent grid distortion
            window.setLocationRelativeTo(null);    // Center on screen
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            window.setVisible(true);
            window.requestFocusInWindow();         // Ensure key events are captured
        });
    }
}