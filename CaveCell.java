/*
 * Alexander Morey
 * 2217 Java Software Dev 2
 * Midterm Project - Cave Diver
 * March 15, 2026
 */

import java.util.Random;

/**
 * Represents a cell in the 10x10 cave.
 */
public class CaveCell 
{
    private int row;
    private int column;
    private int depth;
    private boolean partOfPath;

    /**
     * Constructor for the CaveCell class.
     * @param row the row
     * @param column the column
     */
    public CaveCell(int row, int column) 
    {
        this.row = row;
        this.column = column;
        Random rand = new Random();
        this.depth = rand.nextInt(10) + 1;
        this.partOfPath = false;
    }

    /**
     * Gets the row of the cave cell.
     * @return the row
     */
    public int getRow()
    {
        return row;
    }

    /**
     * Gets the column of the cave cell.
     * @return the column
     */
    public int getColumn()
    {
        return column;
    }

    /**
     * Gets the depth of the cave cell.
     * @return the depth
     */
    public int getDepth()
    {
        return depth;
    }

    /**
     * Checks if the cave cell is part of the path.
     * @return true if the cave cell is part of the path, false otherwise
     */
    public boolean isPartOfPath()
    {
        return partOfPath;
    }

    /**
    * Sets whether the cave cell is part of the path.
    * @param value true if the cave cell is part of the path, false otherwise
    */
    public void setPartOfPath(boolean value)
    {
        partOfPath = value;
    }

}
