import java.util.Scanner;

public class Phonebook {

    static Scanner input = new Scanner(System.in);

    static String[] usernames = {
            "ada",
            "chidi"
    };

    static String[] passwords = {
            "ada123",
            "chidi123"
    };

    static String[][] names = {
            {"Mama", "David"},
            {"Dad", "Tunde"}
    };

    static String[][] phone = {
            {"08011112222", "08033334444"},
            {"08055556666", "08077778888"}
    };

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            System.out.println("""
                    
                    ================================
                       PHONEBOOK SYSTEM
                    ================================
                    """);

            System.out.print("Username: ");
            String username = input.next();

            System.out.print("Password: ");
            String password = input.next();

            int currentUser = login(username, password);

            if (currentUser == -1) {
                System.out.println("Invalid username or password.");
                break;
            }

            System.out.println("Login successful!");

            boolean loggedIn = true;

            while (loggedIn) {

                System.out.println("""
                        
                        ===== MY PHONEBOOK =====
                        1. View Contacts
                        2. View Contact Details
                        3. Logout
                        0. Exit Application
                        """);

                System.out.print("Choose an option: ");
                int choice = input.nextInt();

                switch (choice) {

                    case 1:
                        showContacts(currentUser);
                        break;

                    case 2:
                        showContactDetails(currentUser);
                        break;

                    case 3:
                        System.out.println("You have logged out successfully.");
                        loggedIn = false;
                        break;

                    case 0:
                        System.out.println("Exiting Phonebook System...");
                        loggedIn = false;
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid option.");
                }
            }
        }
    }

    public static int login(String username, String password) {

        for (int index = 0; index < usernames.length; index++) {

            if (usernames[index].equals(username) &&
                    passwords[index].equals(password)) {

                return index;
            }
        }

        return -1;
    }

    public static void showContacts(int currentUser) {

        System.out.println("\n===== " + usernames[currentUser].toUpperCase() + "'S CONTACTS =====");

        for (int index = 0; index < names[currentUser].length; index++) {
            System.out.println((index + 1) + ". " + names[currentUser][index]);
        }
    }

    public static void showContactDetails(int currentUser) {

        showContacts(currentUser);

        System.out.print("\nEnter contact position: ");
        int choice = input.nextInt();

        if (choice < 1 || choice > names[currentUser].length) {
            System.out.println("Invalid contact position.");
        } else {

            int selected = choice - 1;

            System.out.println("""
                    
                    ===== CONTACT DETAILS =====
                    """);

            System.out.println("Name: " + names[currentUser][selected]);
            System.out.println("Phone: " + phone[currentUser][selected]);
        }
    }
}
