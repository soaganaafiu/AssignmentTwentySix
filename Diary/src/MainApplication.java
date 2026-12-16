import java.util.Scanner;

public class MainApplication {
    public static void main(String[] args) {
        Diaries diaries = new Diaries();
        Scanner input = new Scanner(System.in);

        String dairyApp = """
        =============================================
                Welcome to Diary Application
        =============================================

                1. Create Diary
                2. Login to Diary
                3. Find Diary
                4. Delete Diary
                5. Exit
        ==============================================
        """;

        int userChoice = 0;

        while (userChoice != 5) {
            System.out.println(dairyApp);
            System.out.print("Enter your choice: ");
            userChoice = input.nextInt();
            input.nextLine();

            switch (userChoice) {

                case 1 -> {
                    System.out.println("\nCreate Diary");

                    System.out.print("Enter username: ");
                    String username = input.nextLine();

                    System.out.print("Enter password: ");
                    String password = input.nextLine();

                    diaries.add(username, password);

                    System.out.println("Diary created successfully.");
                }

                case 2 -> {
                    System.out.println("\nLogin to Diary");

                    System.out.print("Enter username: ");
                    String username = input.nextLine();

                    Diary diary = diaries.findByUsername(username);

                    if (diary != null) {

                        System.out.print("Enter password: ");
                        String password = input.nextLine();

                        diary.lockDiary();
                        diary.unlockDiary(password);

                        if (!diary.isLocked()) {
                            System.out.println("Login successful.");
                        } else {
                            System.out.println("Incorrect password.");
                        }

                    } else {
                        System.out.println("Diary not found.");
                    }
                }

                case 3 -> {
                    System.out.println("\nFind Diary");

                    System.out.print("Enter username: ");
                    String username = input.nextLine();

                    Diary diary = diaries.findByUsername(username);

                    if (diary != null) {
                        System.out.println("Diary found.");
                        System.out.println("Username: " + diary.getUsername());
                    } else {
                        System.out.println("Diary not found.");
                    }
                }

                case 4 -> {
                    System.out.println("\nDelete Diary");

                    System.out.print("Enter username: ");
                    String username = input.nextLine();

                    System.out.print("Enter password: ");
                    String password = input.nextLine();

                    int previousNumber = diaries.getNumberOfDiaries();

                    diaries.delete(username, password);

                    if (diaries.getNumberOfDiaries() < previousNumber) {
                        System.out.println("Diary deleted successfully.");
                    } else {
                        System.out.println("Unable to delete diary. Check your username and password.");
                    }
                }

                case 5 -> System.out.println("Thank you for using Diary Application.");

                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}