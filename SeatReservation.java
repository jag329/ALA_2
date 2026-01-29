import java.util.*;

public class SeatReservation {
    static final String filename = "seatmap.txt";

    /**
     * Main method.
     * 
     * @param args - String of arguments for the runtime
     */
    public static void main(String[] args) {
        Airplane plane = new Airplane(filename);

        Scanner input = new Scanner(System.in);

        boolean quit = false;
        while (!quit) {
            // display and aesthetics
            System.out.println("\n" + plane);
            System.out.println(("-").repeat(20)); // this repeats the '-' string 20 times (horizontal line)
            System.out.println(
                    "Type \"1\" to reserve a seat.\nType \"2\" to free a seat.\nType \"3\" to quit the program.");
            System.out.println(("-").repeat(20));

            // get the option from the user
            int option = getOption("Enter your choice (1-3): ", input); // We do not need to close a Scanner that
                                                                        // derives from System.in.

            // go through options
            switch (option) {
                case 1:
                    userReserveSeat(plane, input);
                    break;
                case 2:
                    userFreeSeat(plane, input);
                    break;
                case 3:
                    System.out.println(
                            "Thank you for using SeatReservation.java. \nYour progress is saved to " + filename + ".");
                    quit = true;
                    break;
                default:
                    System.out.println(
                            "Something went terribly wrong and the getOption method doesn't work as intended.");
                    quit = true;
                    break;
            }
        }

        // final after the while loops exits
        plane.saveMap(filename);
    }

    /**
     * Method to get an integer input 1-3 from the user, complete with error
     * checking and recursion.
     * 
     * @param message Message to be printed to the user during each recursive call.
     * @param scanner Scanner object to obtain the user's input.
     * @return option of type Integer from 1 to 3 (inclusive)
     */
    private static int getOption(String message, Scanner scanner) {
        System.out.print(message);
        int option = -1;
        try {
            option = scanner.nextInt();

            // should be in the try-catch so it isn't called again after the catch statement
            if (option < 1 || option > 3) {
                // utilize recursion to keep asking the user until we get a valid input
                option = getOption("Please enter a valid option (1-3): ", scanner);
            }
        } catch (InputMismatchException e) {
            // we must consume the invalid data in the Scanner's buffer before using nextInt
            // again.
            scanner.nextLine();
            // utilize recursion to keep asking the user until we get a valid input
            option = getOption("Please enter a valid option (1-3): ", scanner);
        }

        return option;
    }

    /**
     * Organizational method to get a user's input for a seat reservation.
     * 
     * @param plane Airplane object to modify.
     * @param input Scanner object for user input.
     */
    private static void userReserveSeat(Airplane plane, Scanner input) {
        boolean successful = false;
        try {
            System.out.print("Please print the seat (i.e. 1A) in which you want to reserve: ");
            String userInput = input.next();
            successful = plane.reserveSeat(userInput);

            if (successful) {
                System.out.println("Seat reserved successfully.");
            } else {
                System.out.println("Seat was already reserved. Try another seat.");
            }
        } catch (InvalidSeatException e) {
            System.err.println(e.getMessage() + "\nIncorrect seat notation. Try again.");
        }
    }

    /**
     * Organizational method to get a user's input for freeing a seat.
     * 
     * @param plane Airplane object to modify.
     * @param input Scanner object for user input.
     */
    private static void userFreeSeat(Airplane plane, Scanner input) {
        boolean successful = false;
        try {
            System.out.print("Please print the seat (i.e. 1A) in which you want to free: ");
            String userInput = input.next();
            successful = plane.freeSeat(userInput);

            if (successful) {
                System.out.println("Seat freed successfully.");
            } else {
                System.out.println("Seat was already free. Try another seat.");
            }
        } catch (InvalidSeatException e) {
            System.err.println(e.getMessage() + "\nIncorrect seat notation. Try again.");
        }
    }

}
