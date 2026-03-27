package dev.gwgs.BuildHelper.Exceptions;

/**

 An exception for invalid RowCol configuration, such as 0 or subzero values

 * @version 1

 * @since Build Helper V2

 * @author Mark Kupa

 **/

public class InvalidRowColConfiguration extends RuntimeException {
    public InvalidRowColConfiguration(String message) {
        super(message);
    }
}
