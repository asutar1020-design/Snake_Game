import java.awt.Color;
import java.util.ArrayList;

/**
 * Represents one cell in the grid.
 * Each cell has:
 * - a state (EMPTY / FOOD / SNAKE)
 * - a SquarePanel (UI component)
 */
public class DataOfSquare {

    // Color palette for each state
    // 0 = EMPTY, 1 = FOOD, 2 = SNAKE
    private final ArrayList<Color> palette = new ArrayList<>();

    int colorState;
    SquarePanel square;

    public DataOfSquare(int initialState) {

        // UI theme colors (modern dark style)
        palette.add(new Color(15, 18, 35));    // 0 = EMPTY (dark background)
        palette.add(new Color(255, 80, 120));  // 1 = FOOD  (pink/red)
        palette.add(new Color(0, 220, 140));   // 2 = SNAKE (green)

        colorState = initialState;
        square = new SquarePanel(palette.get(colorState));
    }

    /**
     * Updates this cell's color state and repaints the UI.
     */
    public void lightMeUp(int state) {
        colorState = state;
        square.ChangeColor(palette.get(state));
    }
}