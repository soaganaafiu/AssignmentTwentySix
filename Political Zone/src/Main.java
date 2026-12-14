
import java.util.Scanner;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ZoneFinder finder = new ZoneFinder();
        System.out.print("Enter a Nigerian state: ");
        String state = input.nextLine();
        Zone result = finder.findZone(state);
        if (result != null) {
            System.out.println("Geopolitical Zone: " + String.valueOf(result));
        } else {
            System.out.println("State not found.");
        }

        input.close();
    }
}
