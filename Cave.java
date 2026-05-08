/*
 * Alexander Morey
 * 2217 Java Software Dev 2
 * Midterm Project - Cave Diver
 * March 15, 2026
 */

/**
 * Represents the cave.
 */
public class Cave 
{

    public static final int SIZE = 10;  //constant
    public static final int START_AIR = 20;  //constant

    private CaveCell[][] grid;

    /**
     * Constructor for the Cave class.
     */
    public Cave() 
    {
        newCave();
    }

    /**
     * @param row the row
     * @param col the column
     * @return the cave cell
     */
    public CaveCell getCell(int row, int col)
    {
        return grid[row][col];
    }

    /**
     * Clears the path.
     */
    public void clearPath()
    {
        for (int i = 0; i < SIZE; i++) 
        {
            for (int j = 0; j < SIZE; j++) 
            {
                grid[i][j].setPartOfPath(false);
            }
        }
    }

    /**
     * Generates a new cave.
     */
    public void newCave()
    {
        grid = new CaveCell[SIZE][SIZE];

        for (int r = 0; r < SIZE; r++)
        {
            for (int c = 0; c < SIZE; c++)
            {
                grid[r][c] = new CaveCell(r, c);
            }
        }
    }

    /**
     * Attempts to find an escape route from the cave.
     * @param row the current row
     * @param col the current column
     * @param diverDepth the diver's depth rating
     * @param airRemaining the remaining air supply
     * @return true if an escape route is found, false otherwise
     */
    private boolean escape(int row, int col, int diverDepth, int airRemaining)
    {
        if (row >= SIZE || col >= SIZE)
        {
            return false;
        }

        if (grid[row][col].getDepth() > diverDepth)
        {
            return false;
        }

        if (row == SIZE - 1 && col == SIZE - 1)
        {
            grid[row][col].setPartOfPath(true);
            return true;
        }

        if (airRemaining > 0 && escape(row, col + 1, diverDepth, airRemaining - 1))
        {
            grid[row][col].setPartOfPath(true);
            return true;
        }

        if (airRemaining > 0 && escape(row + 1, col, diverDepth, airRemaining - 1))
        {
            grid[row][col].setPartOfPath(true);
            return true;
        }

        return false;
    }

    /**
     * Finds an escape route from the cave.
     * @param diverDepth the diver's depth rating
     * @return true if an escape route is found, false otherwise
     */
    public boolean findEscapeRoute(int diverDepth)
    {
        clearPath();
        return escape(0, 0, diverDepth, START_AIR);
    }
}
