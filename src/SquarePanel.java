import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JPanel;

/**
 * Small UI panel representing one cell in the grid.
 * Uses rounded painting for a cleaner, modern look.
 */
public class SquarePanel extends JPanel {

    private static final long serialVersionUID = 1L;

    public SquarePanel(Color initialColor) {
        setBackground(initialColor);
        setOpaque(true);
    }

    /**
     * Changes the panel background color and requests a repaint.
     */
    public void ChangeColor(Color color) {
        setBackground(color);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        // Custom painting to draw rounded squares
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);

        g2.dispose();
    }
}