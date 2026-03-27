package dev.gwgs.BuildHelper.Helpers;

import dev.gwgs.BuildHelper.Exceptions.InvalidRowColConfiguration;

/**

 A helper class to ease the implementation of row/column logic

 * @version 2

 * @since Build Helper V2

 * @author Mark Kupa

 **/


public class RowColHelper {

    public final int rowSize;
    public final int cols;

    public RowColHelper(int rowSize, int cols) {
        if (cols <= 0 || rowSize <= 0) {
            throw new InvalidRowColConfiguration("Invalid RowCol Configuration! Config: ROW SIZE - " + rowSize + " COLS - " + cols);
        }
        this.cols = cols;
        this.rowSize = rowSize;
    }

    public int getCol(int index) {
        if (index > rowSize*cols) {
            throw new ArrayIndexOutOfBoundsException("RowCol is not as big as " + index + "! ROWCOL SIZE - " + rowSize*cols);
        }
        return index/rowSize;
    }

    public int getSize() {
        return rowSize*cols;
    }

}
