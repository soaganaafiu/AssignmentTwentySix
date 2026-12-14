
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

        for (int i = 0; i < seats.length; i++) {

            for (int row = 0; row < seats[i].length; row++) {

                for (int col = 0; col < seats[i][row].length; col++) {

                    seats[i][row][col] = 'O';

                }
            }
        }

        System.out.println("""
                
                ====================================
                  AIRLINE RESERVATION SYSTEM
                ====================================
                
                Flights from Lagos
                """);

        for (int i = 0; i < flight.length; i++) {

            System.out.println((i + 1) + ". " + destination[i] + " " + flight[i]);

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
            int col = input.nextInt();

            row--;
            col--;

            if (row < 0 || row >= seats[selected].length ||
                    col < 0 || col >= seats[selected][row].length) {

                System.out.println("Invalid seat position.");

            } else if (seats[selected][row][col] == 'X') {

                System.out.println("This seat is already reserved.");

            } else {

                seats[selected][row][col] = 'X';

                System.out.println("Seat reserved successfully!");

                showSeats(selected);

            }
        }
    }

    public static void showSeats(int selected) {

        System.out.println();

        System.out.print("     ");

        for (int col = 0; col < seats[selected][0].length; col++) {

            System.out.print((col + 1) + " ");

        }

        System.out.println();

        for (int row = 0; row < seats[selected].length; row++) {

            System.out.print("Row " + (row + 1) + " ");

            for (int col = 0; col < seats[selected][row].length; col++) {

                System.out.print(seats[selected][row][col] + " ");

            }

            System.out.println();

        }
    }
}
