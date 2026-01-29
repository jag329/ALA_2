/**
 * InvalidSeatException class inherits Exception for handling exceptions with
 * invalid seat number formats.
 */
public class InvalidSeatException extends Exception {
    /**
     * Default constructor (calls Exception's constructor)
     */
    public InvalidSeatException() {
        super();
    }

    /**
     * 1 parameter constructor for InvalidSeatException
     * 
     * @param message custom message to be printed when the exception occurs
     */
    public InvalidSeatException(String message) {
        super(message);
    }
}
