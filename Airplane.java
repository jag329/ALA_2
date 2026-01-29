import java.io.*;
import java.util.*;

/**
 * Class Airplane for modelling a 9x8 grid of seats that are either empty or
 * taken.
 */
public class Airplane {
    private char[][] seatMap;

    /**
     * Default constructor for Airplane objects. Generates a 9x8 grid of empty
     * seats.
     */
    public Airplane() {
        seatMap = new char[9][8];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 8; j++) {
                seatMap[i][j] = '.';
            }
        }
    }

    /**
     * 1 parameter constructor for Airplane objects.
     * 
     * @param filename name of the file to import for the map.
     */
    public Airplane(String filename) {
        seatMap = new char[9][8];
        readMap(filename);
    }

    /**
     * Method that converts a file input into the 2D character array format of the
     * Airplane's seat map.
     * 
     * @param filename name of the file to import for the map.
     */
    private void readMap(String filename) {
        File file = new File(filename);
        Scanner readFile = null;

        try {
            readFile = new Scanner(file);
            System.out.println("File " + filename + " sucessfully found.");
            System.out.println("Can be found at " + file.getAbsolutePath()); // shows the path for the file

            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 8; j++) {
                    char nextChar = readFile.next().charAt(0); // gets the next character surrounded by whitespace
                    if (nextChar != '.' || nextChar != 'X') {
                        throw new NoSuchElementException("A symbol other than '.' or 'X' was found in " + filename);
                    } 
                    seatMap[i][j] = nextChar;
                }
            }
        } catch (FileNotFoundException e) {
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 8; j++) {
                    seatMap[i][j] = '.'; // Set to empty characters
                }
            }
        } catch (NoSuchElementException e) {
            // for now, if the data has some sort of error in format or input (if it was
            // incorrectly modified by another program), just clear the file and start anew.
            // We also inform the user of the issue.
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 8; j++) {
                    seatMap[i][j] = '.'; // Set to empty characters
                }
            }
            System.err.println(e.getMessage() + "\nThe file has some sort of error in format or input. " + filename
                    + "'s data will be cleared - you will receive a blank grid of seats.");
        } finally {
            if (readFile != null) { // Ensure that the Scanner object was created
                readFile.close();
                System.out.println("File " + filename + " sucessfully closed.");
            }
        }
    }

    /**
     * Method saveMap to save the current seatMap to a file
     * 
     * @param filename name of the file to be written to.
     */
    public void saveMap(String filename) {
        File file = new File(filename);
        PrintWriter writeFile = null;
        try {
            writeFile = new PrintWriter(file); // clears the text file.
            System.out.println("File " + filename + " sucessfully found or created.");
            System.out.println("Can be found at " + file.getAbsolutePath()); // shows the path for the file

            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 8; j++) {
                    writeFile.print(seatMap[i][j] + " "); // using space delimiter
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println(e.getMessage());
            System.err.println("Error in writing to file");
        } finally {
            if (writeFile != null) {
                writeFile.close();
                System.out.println("File " + filename + " sucessfully closed.");
            }
        }
    }

    /**
     * Method checkSeatNumber checks a String to see if it follows the seat number's
     * format [1-9] followed by [A-H].
     * 
     * @param seatNumber - String containing the seatNumber
     * @return true if the seatNumber follows the format expressed in the regular
     *         expression.
     * @throws InvalidSeatException thrown if the seatNumber does not follow the
     *                              regex format.
     */
    private boolean checkSeatNumber(String seatNumber) throws InvalidSeatException {
        if (!seatNumber.matches("[1-9][A-H]")) {
            throw new InvalidSeatException("Invalid Seat Number"); // Throw the new exception using catch-declare rule
        }
        return true;
    }

    /**
     * Method reserveSeat attempts to reserve a seat on the seatMap as long as the
     * space is empty and the seat number provided is valid.
     * 
     * @param seatNumber string encoding the seat on the seatMap
     * @return a boolean denoting whether the reservation was successful or not
     * @throws InvalidSeatException in the case of an incorrect seat number format
     *                              (not following the regex)
     */
    public boolean reserveSeat(String seatNumber) throws InvalidSeatException {
        checkSeatNumber(seatNumber);

        // using character arithmetic to set '1' or 'A' as the new 0.
        int row = seatNumber.charAt(0) - '1';
        int col = seatNumber.charAt(1) - 'A';

        if (seatMap[row][col] == '.') {
            seatMap[row][col] = 'X';
            return true;
        }
        return false;
    }

    /*
     * NOTE: The methods reserveSeat and freeSeat are so similar they could possibly
     * be
     * lumped into one method, just with more parameters (two chars to swap,
     * perhaps?) For this assignment though, I'll just copy and paste and switch it.
     */

    /**
     * Method freeSeat attempts to free a seat on the seatMap as long as the
     * space is full and the seat number provided is valid.
     * 
     * @param seatNumber string encoding the seat on the seatMap
     * @return a boolean denoting whether the freeing was successful or not
     * @throws InvalidSeatException in the case of an incorrect seat number format
     *                              (not following the regex)
     */
    public boolean freeSeat(String seatNumber) throws InvalidSeatException {
        checkSeatNumber(seatNumber);

        // using character arithmetic to set '1' or 'A' as the new 0.
        int row = seatNumber.charAt(0) - '1';
        int col = seatNumber.charAt(1) - 'A';

        if (seatMap[row][col] == 'X') {
            seatMap[row][col] = '.';
            return true;
        }
        return false;
    }

    /**
     * Method toString() prints the entire grid of seats on the airplane in a nice
     * way so the user can visualize the grid.
     * 
     * @return formatted string with all the information
     */
    public String toString() {
        String str = "";
        for (int i = 0; i < 8; i++) { // for the top column of characters
            str += "\t" + (char) ('A' + i); // More usage of character arithmetic! A -> B by adding 1 to the index. Make
                                            // sure to cast to char.
        }

        str += "\n";

        for (int r = 0; r < 9; r++) {
            str += r + 1; // add row number
            for (int c = 0; c < 8; c++) {
                str += "\t" + seatMap[r][c]; // tab over and add each character
            }
            str += "\n"; // move onto next row
        }
        return str;
    }

}