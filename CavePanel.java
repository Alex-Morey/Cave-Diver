/*
 * Alexander Morey
 * 2217 Java Software Dev 2
 * Midterm Project - Cave Diver
 * March 15, 2026
 */

import javax.swing.JComponent;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Dimension;

/**
 * Panel for displaying the cave.
 */
public class CavePanel extends JComponent 
{

    private static final int CELL_SIZE = 50;
    private Cave cave;

    /**
     * Constructor for the CavePanel class.
     * @param cave the cave to display
     */
    public CavePanel(Cave cave) 
    {
        this.cave = cave;
        setPreferredSize(new Dimension(Cave.SIZE * CELL_SIZE, Cave.SIZE * CELL_SIZE));
    }

    /**
     * Paints the component.
     * @param g the graphics context
     */
    @Override
    protected void paintComponent(Graphics g) 
    {
        super.paintComponent(g);
        drawCave(g);
    }

    /**
     * Draws the cave.
     * @param g the graphics context
     */
    private void drawCave(Graphics g) 
    {
        for (int row = 0; row < Cave.SIZE; row++) 
        {
            for (int col = 0; col < Cave.SIZE; col++) 
            {
                CaveCell cell = cave.getCell(row, col);
                if (cell.isPartOfPath()) 
                {
                    g.setColor(new Color(242, 0, 0));
                } 
                else
                {
                    int depth = cell.getDepth();
                    int depthBlue = 255 - (depth * 20);
                    g.setColor(new Color(0, 0, depthBlue));
                }
                g.fillRect(col * CELL_SIZE, row * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                g.setColor(Color.BLACK);
                g.drawRect(col * CELL_SIZE, row * CELL_SIZE, CELL_SIZE, CELL_SIZE);
            }
        }
    }

    /**
     * Sets the cave to display.
     * @param newCave the new cave
     */
    public void setCave(Cave newCave)
    {
        cave = newCave;
        repaint();
    }
}
