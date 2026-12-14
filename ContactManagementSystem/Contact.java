
import java.util.Scanner;

public class Contact {

    static Scanner input = new Scanner(System.in);

    static String[] names = {
            "Ada Okafor",
            "Chidi Eze",
            "Amaka Bello"
    };

    static String[] phone = {
            "08031234567",
            "08059876543",
            "08123456789"
    };

    static String[] email = {
            "ada@example.com",
            "chidi@example.com",
            "amaka@example.com"
    };

    public static void main(String[] args) {

        System.out.println("""
                
                ================================
                      CONTACT MANAGEMENT
                ================================
                """);

        System.out.println("CONTACT LIST");

        for (int index = 0; index < names.length; index++) {

            System.out.println((index + 1) + ". " + names[index]);

        }

        System.out.print("\nChoose a contact: ");
        int choice = input.nextInt();

        if (choice < 1 || choice > names.length) {

            System.out.println("Invalid contact selection.");

        } else {

            int selected = choice - 1;

            System.out.println("""
                    
                    ================================
                       CONTACT DETAILS
                    ================================
                    """);

            System.out.println("Name: " + names[selected]);
            System.out.println("Phone: " + phone[selected]);
            System.out.println("Email: " + email[selected]);

        }
    }
}
