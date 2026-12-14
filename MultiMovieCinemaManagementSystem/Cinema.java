import java.util.Scanner;

public class Cinema {

    static Scanner input = new Scanner(System.in);

    static String[] movies = {
            "The Lion Adventure",
            "Space Explorers",
            "Mystery at Midnight"
    };

    static char[][][] seats = new char[3][][];

    public static void main(String[] args) {

        seats[0] = new char[4][5];
        seats[1] = new char[5][6];
        seats[2] = new char[6][4];

        for (int index = 0; index < seats.length; index++) {

            for (int row = 0; row < seats[index].length; row++) {

                for (int col = 0; col < seats[index][row].length; col++) {

                    seats[index][row][col] = 'O';

                }
            }
        }

        System.out.println("""
                
                ================================
                  CINEMA MANAGEMENT SYSTEM
                ================================
                """);

        showMovies();

        System.out.print("Choose a movie: ");
        int choice = input.nextInt();

        if (choice < 1 || choice > movies.length) {

            System.out.println("Invalid movie choice.");

        } else {

            int movie = choice - 1;

            System.out.println("\nMovie: " + movies[movie]);

            showSeats(movie);

            System.out.print("\nEnter row number: ");
            int row = input.nextInt();

            System.out.print("Enter seat number: ");
            int col = input.nextInt();

            row--;
            col--;

            if (row < 0 || row >= seats[movie].length ||
                    col < 0 || col >= seats[movie][row].length) {

                System.out.println("Invalid seat position.");

            } else if (seats[movie][row][col] == 'X') {

                System.out.println("This seat is already reserved.");

            } else {

                seats[movie][row][col] = 'X';

                System.out.println("Seat reserved successfully!");

                showSeats(movie);

            }
        }
    }

    public static void showMovies() {

        System.out.println("Available Movies");

        for (int index = 0; index < movies.length; index++) {

            System.out.println((index + 1) + ". " + movies[index]);

        }
    }

    public static void showSeats(int movie) {

        for (int row = 0; row < seats[movie].length; row++) {

            System.out.print("Row " + (row + 1) + "  ");

            for (int col = 0; col < seats[movie][row].length; col++) {

                System.out.print(seats[movie][row][col] + " ");

            }

            System.out.println();
        }
    }
}
