import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.KeyStroke;

import java.awt.event.ActionEvent;

class Window extends JFrame {

    private static final long serialVersionUID = -2542001418764869760L;

    // Grid data used by the controller
    public static ArrayList<ArrayList<DataOfSquare>> Grid;

    // Grid size
    public static final int width = 20;
    public static final int height = 20;

    // Controller reference for speed control keys
    public static ThreadsController controller;

    public Window() {

        // Build the grid model (20x20)
        Grid = new ArrayList<>();
        for (int i = 0; i < width; i++) {
            ArrayList<DataOfSquare> row = new ArrayList<>();
            for (int j = 0; j < height; j++) {
                row.add(new DataOfSquare(0)); // 0 = EMPTY
            }
            Grid.add(row);
        }

        // Layout: 20x20 cells
        getContentPane().setLayout(new GridLayout(height, width, 0, 0));

        // Add each cell panel into frame
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                getContentPane().add(Grid.get(i).get(j).square);
            }
        }

        // Start the game thread
        Tuple start = new Tuple(10, 10);
        controller = new ThreadsController(start);
        controller.start();

        // Reliable keyboard handling for Swing games
        setupKeyBindings();

        setFocusable(true);
    }

    /**
     * Key Bindings work reliably even if inner components have focus.
     */
    private void setupKeyBindings() {
        JComponent root = (JComponent) this.getRootPane();

        var im = root.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        var am = root.getActionMap();

        // RIGHT
        im.put(KeyStroke.getKeyStroke("RIGHT"), "moveRight");
        am.put("moveRight", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                if (ThreadsController.directionSnake != 2) { // not LEFT
                    ThreadsController.directionSnake = 1;     // RIGHT
                }
            }
        });

        // LEFT
        im.put(KeyStroke.getKeyStroke("LEFT"), "moveLeft");
        am.put("moveLeft", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                if (ThreadsController.directionSnake != 1) { // not RIGHT
                    ThreadsController.directionSnake = 2;     // LEFT
                }
            }
        });

        // UP
        im.put(KeyStroke.getKeyStroke("UP"), "moveUp");
        am.put("moveUp", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                if (ThreadsController.directionSnake != 4) { // not DOWN
                    ThreadsController.directionSnake = 3;     // UP
                }
            }
        });

        // DOWN
        im.put(KeyStroke.getKeyStroke("DOWN"), "moveDown");
        am.put("moveDown", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                if (ThreadsController.directionSnake != 3) { // not UP
                    ThreadsController.directionSnake = 4;     // DOWN
                }
            }
        });

        // Speed Up (+ or =)
        im.put(KeyStroke.getKeyStroke('+'), "speedUp");
        im.put(KeyStroke.getKeyStroke('='), "speedUp"); // '+' often uses Shift + '='
        am.put("speedUp", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                if (Window.controller != null) Window.controller.changeSpeed(-10);
            }
        });

        // Slow Down (-)
        im.put(KeyStroke.getKeyStroke('-'), "slowDown");
        am.put("slowDown", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) {
                if (Window.controller != null) Window.controller.changeSpeed(+10);
            }
        });
    }
}