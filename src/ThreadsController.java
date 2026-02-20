import java.util.ArrayList;

/**
 * Controls the entire game logic (main game loop).
 * Responsibilities:
 *  - Maintain snake body positions
 *  - Move snake based on direction
 *  - Detect collisions (self-bite) and food eating
 *  - Update the grid UI (snake/food/empty cells)
 */
public class ThreadsController extends Thread {

    // Grid (UI + cell state)
    ArrayList<ArrayList<DataOfSquare>> Squares = new ArrayList<>();

    // Snake state
    Tuple headSnakePos;
    int sizeSnake = 3;

    // Delay between each move (milliseconds). Higher value => slower snake.
    long speed = 140;

    // Direction codes: 1=RIGHT, 2=LEFT, 3=UP, 4=DOWN
    public static int directionSnake;

    // Snake positions (tail at index 0, head at last index)
    ArrayList<Tuple> positions = new ArrayList<>();

    // Food position
    Tuple foodPosition;

    // Allows stopping the thread safely
    private volatile boolean running = true;

    // Constructor: initialize game state
    ThreadsController(Tuple startPos) {

        // Grid is created in Window and shared here
        Squares = Window.Grid;

        // Initial head position
        headSnakePos = new Tuple(startPos.x, startPos.y);

        // Start moving RIGHT by default
        directionSnake = 1;

        // Add initial head position to the snake body
        positions.add(new Tuple(headSnakePos.x, headSnakePos.y));

        // Spawn initial food at a free cell
        foodPosition = getRandomFreeCell();
        spawnFood(foodPosition);

        // Draw initial state
        redrawBoard();
        trimTail();
    }

    @Override
    public void run() {
        while (running) {
            moveInternal(directionSnake);
            checkCollision();
            redrawBoard();
            trimTail();
            pauseTick();
        }
        System.out.println("Game stopped.");
    }

    /**
     * Change speed during runtime.
     * delta negative => faster, delta positive => slower
     * Speed is clamped to avoid being too slow/too fast.
     */
    public synchronized void changeSpeed(long delta) {
        speed = Math.max(60, Math.min(250, speed + delta));
    }

    // Sleep between moves (controls speed)
    private void pauseTick() {
        try {
            sleep(speed);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Checks:
     * 1) If snake bites itself -> stop game
     * 2) If snake eats food -> grow snake and respawn food
     */
    private void checkCollision() {
        Tuple head = positions.get(positions.size() - 1);

        // Self-collision check (head against body)
        for (int i = 0; i < positions.size() - 1; i++) {
            Tuple body = positions.get(i);
            if (head.x == body.x && head.y == body.y) {
                stopTheGame();
                return;
            }
        }

        // Food collision check
        if (head.x == foodPosition.x && head.y == foodPosition.y) {
            sizeSnake++;
            foodPosition = getRandomFreeCell();
            spawnFood(foodPosition);
        }
    }

    // Stop the game loop safely
    private void stopTheGame() {
        System.out.println("GAME OVER: Collision detected!");
        running = false;
    }

    /**
     * Paint food at given position.
     * In DataOfSquare palette:
     *  1 = FOOD
     */
    private void spawnFood(Tuple foodPos) {
        Squares.get(foodPos.x).get(foodPos.y).lightMeUp(1);
    }

    /**
     * Picks a random cell that is not currently occupied by the snake.
     */
    private Tuple getRandomFreeCell() {
        int maxX = Window.width;
        int maxY = Window.height;

        while (true) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);

            boolean inSnake = false;
            for (Tuple p : positions) {
                if (p.x == x && p.y == y) {
                    inSnake = true;
                    break;
                }
            }

            if (!inSnake) return new Tuple(x, y);
        }
    }

    /**
     * Moves snake head internally and appends the new head position into positions list.
     * Uses wrap-around at edges (snake appears on opposite side).
     */
    private void moveInternal(int dir) {
        int maxX = Window.width;
        int maxY = Window.height;

        switch (dir) {
            case 4: // DOWN
                headSnakePos.ChangeData(headSnakePos.x, (headSnakePos.y + 1) % maxY);
                break;

            case 3: // UP
                headSnakePos.ChangeData(headSnakePos.x, (headSnakePos.y - 1 + maxY) % maxY);
                break;

            case 2: // LEFT
                headSnakePos.ChangeData((headSnakePos.x - 1 + maxX) % maxX, headSnakePos.y);
                break;

            case 1: // RIGHT
            default:
                headSnakePos.ChangeData((headSnakePos.x + 1) % maxX, headSnakePos.y);
                break;
        }

        // Add new head position to snake body
        positions.add(new Tuple(headSnakePos.x, headSnakePos.y));
    }

    /**
     * Redraws the entire board:
     * - Clears all cells to EMPTY
     * - Draws snake cells as SNAKE
     * - Draws food cell as FOOD
     *
     * This approach is simple and avoids flicker/incorrect painting.
     */
    private void redrawBoard() {
        // 0 = EMPTY
        for (int i = 0; i < Window.width; i++) {
            for (int j = 0; j < Window.height; j++) {
                Squares.get(i).get(j).lightMeUp(0);
            }
        }

        // 2 = SNAKE
        for (Tuple t : positions) {
            Squares.get(t.x).get(t.y).lightMeUp(2);
        }

        // 1 = FOOD (paint again to ensure it's visible)
        spawnFood(foodPosition);
    }

    /**
     * Ensures snake length is exactly sizeSnake:
     * - Removes extra positions from the front (tail)
     * - Clears the removed tail cell to EMPTY
     */
    private void trimTail() {
        while (positions.size() > sizeSnake) {
            Tuple tail = positions.remove(0);
            Squares.get(tail.x).get(tail.y).lightMeUp(0); // EMPTY
        }
    }
}