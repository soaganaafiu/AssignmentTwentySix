
import java.util.Scanner;

public class Airline {

    static Scanner input = new Scanner(System.in);

    static String[] flight = {
            "SC101",
            "SC202",
            "SC303"
    };

    static String[] destination = {
            "Abuja",
            "Port Harcourt",
            "Enugu"
    };

    static char[][][] seats = new char[3][][];

    public static void main(String[] args) {

        seats[0] = new char[4][4];
        seats[1] = new char[5][4];
        seats[2] = new char[6][4];

        for (int index = 0; index < seats.length; index++) {

            for (int row = 0; row < seats[index].length; row++) {

                for (int column = 0; column < seats[index][row].length; column++) {

                    seats[index][row][column] = 'O';

                }
            }
        }

        System.out.println("""
                
                ====================================
                  AIRLINE RESERVATION SYSTEM
                ====================================
                
                Flights from Lagos
                """);

        for (int index = 0; index < flight.length; index++) {

            System.out.println((index + 1) + ". " + destination[index] + " " + flight[index]);

        }

        System.out.print("\nChoose your destination: ");
        int choice = input.nextInt();

        if (choice < 1 || choice > flight.length) {

            System.out.println("Invalid destination.");

        } else {

            int selected = choice - 1;

            System.out.println("\nFlight: " + flight[selected]);
            System.out.println("Destination: " + destination[selected]);

            showSeats(selected);

            System.out.print("\nEnter row number: ");
            int row = input.nextInt();

            System.out.print("Enter seat number: ");
            int column = input.nextInt();

            row--;
            column--;

            if (row < 0 || row >= seats[selected].length ||
                    column < 0 || column >= seats[selected][row].length) {

                System.out.println("Invalid seat position.");

            } else if (seats[selected][row][column] == 'X') {

                System.out.println("This seat is already reserved.");

            } else {

                seats[selected][row][column] = 'X';

                System.out.println("Seat reserved successfully!");

                showSeats(selected);

            }
        }
    }

    public static void showSeats(int selected) {

        System.out.println();

        System.out.print("     ");

        for (int column = 0; column < seats[selected][0].length; column++) {

            System.out.print((column + 1) + " ");

        }

        System.out.println();

        for (int row = 0; row < seats[selected].length; row++) {

            System.out.print("Row " + (row + 1) + " ");

            for (int column = 0; column < seats[selected][row].length; column++) {

                System.out.print(seats[selected][row][column] + " ");

            }

            System.out.println();

        }
    }
}
