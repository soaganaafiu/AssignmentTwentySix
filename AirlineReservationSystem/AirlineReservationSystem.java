```java
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AirlineReservationSystem{

    static void boardPrint(char[][] seats){

        System.out.println("""
                
                AIRCRAFT FRONT
                       A   B       C   D
                """);

        for(int index = 0; index < seats.length; index++){

            System.out.print("index " + (index + 1) + "   ");

            for(int count = 0; count < seats[index].length; count++){

                System.out.print(seats[index][count] + "   ");

                if(count == 1){

                    System.out.print("    ");

                }

            }

            System.out.println();

        }

        System.out.println("AIRCRAFT REAR");

    }


    static String seatInput(Scanner input){

        while(true){

            System.out.print("Enter seat (e.g. 3B): ");
            String seat = input.nextLine().toUpperCase();

            if(seat.length() == 2){

                if(seat.charAt(0) >= '1' && seat.charAt(0) <= '6'
                        && seat.charAt(1) >= 'A' && seat.charAt(1) <= 'D'){

                    return seat;

                }

            }

            System.out.println("Invalid seat. Enter a seat between 1A and 6D.");

        }

    }


    static int getindex(String seat){

        return (seat.charAt(0) - '1');

    }


    static int getcount(String seat){

        return seat.charAt(1) - 'A';

    }


    static int getNumber(Scanner input, String message){

        while(true){

            System.out.print(message);

            String value = input.nextLine();

            try{

                int number = Integer.parseInt(value);

                return number;

            }

            catch(NumberFormatException e){

                System.out.println("Please enter a valid number.");

            }

        }

    }


    static void reserveSeat(Scanner input, char[][] seats,
                            String[][] passengerNames,
                            String[][] reservationNumbers,
                            String[][] reservationDates,
                            String[][] reservationTimes,
                            int[] reservationCount){

        System.out.print("Enter passenger's full name: ");
        String name = input.nextLine();

        if(name.trim().isEmpty()){

            System.out.println("Passenger name cannot be empty.");
            return;

        }

        String seat = seatInput(input);

        int index = getindex(seat);
        int count = getcount(seat);

        if(seats[index][count] == 'X'){

            System.out.println("Sorry, seat " + seat + " is already reserved.");
            return;

        }


        seats[index][count] = 'X';

        passengerNames[index][count] = name;

        reservationCount[0]++;

        String reservationNumber = String.format("AR-%04d", reservationCount[0]);

        reservationNumbers[index][count] = reservationNumber;


        LocalDateTime dateTime = LocalDateTime.now();

        DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd MMMM yyyy");

        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("hh:mm a");

        reservationDates[index][count] = dateTime.format(dateFormat);

        reservationTimes[index][count] = dateTime.format(timeFormat);


        System.out.println("""
                
                Reservation successful!
                ========================================
                AIRLINE RESERVATION
                ========================================
                """ + "Reservation No: " + reservationNumber + """
                
                Passenger Name: """ + name + """
                Seat Number: """ + seat + """
                Class: Economy
                Date Reserved: """ + reservationDates[index][count] + """
                
                Time Reserved: """ + reservationTimes[index][count] + """
                Status: CONFIRMED
                ========================================
                Thank you for booking with us!
                ========================================
                """);

    }


    static void checkindex(Scanner input, char[][] seats){

        int index = getNumber(input, "Enter index number: ");

        if(index < 1 || index > 6){

            System.out.println("Invalid index number.");
            return;

        }

        int available = 0;
        int reserved = 0;

        System.out.println("\nSeats in index " + index + ": A B C D");

        for(int count = 0; count < seats[index - 1].length; count++){

            System.out.print(seats[index - 1][count] + " ");

            if(seats[index - 1][count] == 'O'){

                available++;

            }

            else{

                reserved++;

            }

        }

        System.out.println("\nAvailable seats: " + available + "\nReserved seats: " + reserved);

    }


    static void checkcount(Scanner input, char[][] seats){

        System.out.print("Enter seat letter: ");

        String letter = input.nextLine().toUpperCase();

        if(letter.length() != 1 || letter.charAt(0) < 'A' || letter.charAt(0) > 'D'){

            System.out.println("Invalid seat letter.");
            return;

        }

        int count = letter.charAt(0) - 'A';

        int available = 0;
        int reserved = 0;

        System.out.println("\nAvailability of Seat " + letter + ":");

        for(int index = 0; index < seats.length; index++){

            System.out.println("index " + (index + 1) + ": " + seats[index][count]);

            if(seats[index][count] == 'O'){

                available++;

            }

            else{

                reserved++;

            }

        }

        System.out.println("Available: " + available + "\nReserved: " + reserved);

    }


    static void availableSeats(char[][] seats){

        System.out.println("\nAvailable Seats:");

        boolean found = false;

        for(int index = 0; index < seats.length; index++){

            for(int count = 0; count < seats[index].length; count++){

                if(seats[index][count] == 'O'){

                    System.out.print((index + 1) + "" + (char)('A' + count) + " ");

                    found = true;

                }

            }

        }

        if(found == false){

            System.out.println("No available seats.");

        }

        System.out.println();

    }


    static void seatStatistics(char[][] seats){

        int available = 0;
        int reserved = 0;

        for(int index = 0; index < seats.length; index++){

            for(int count = 0; count < seats[index].length; count++){

                if(seats[index][count] == 'O'){

                    available++;

                }

                else{

                    reserved++;

                }

            }

        }

        System.out.println("""
                
                Total Seats: """ + (available + reserved) + """
                
                Reserved Seats: """ + reserved + """
                Available Seats: """ + available);

    }


    static void cancelReservation(Scanner input, char[][] seats,
                                  String[][] passengerNames,
                                  String[][] reservationNumbers,
                                  String[][] reservationDates,
                                  String[][] reservationTimes){

        String seat = seatInput(input);

        int index = getindex(seat);
        int count = getcount(seat);

        if(seats[index][count] == 'O'){

            System.out.println("Seat " + seat + " is not reserved.");
            return;

        }

        seats[index][count] = 'O';

        passengerNames[index][count] = null;
        reservationNumbers[index][count] = null;
        reservationDates[index][count] = null;
        reservationTimes[index][count] = null;

        System.out.println("Reservation for seat " + seat + " has been cancelled.");

    }


    static void availabilityByindex(char[][] seats){

        for(int index = 0; index < seats.length; index++){

            int available = 0;

            for(int count = 0; count < seats[index].length; count++){

                if(seats[index][count] == 'O'){

                    available++;

                }

            }

            System.out.println("index " + (index + 1) + ": " + available + " available");

        }

    }


    static void retrieveReservation(Scanner input, char[][] seats,
                                    String[][] passengerNames,
                                    String[][] reservationNumbers,
                                    String[][] reservationDates,
                                    String[][] reservationTimes){

        System.out.print("Enter reservation number: ");

        String number = input.nextLine().toUpperCase();

        boolean found = false;

        for(int index = 0; index < seats.length; index++){

            for(int count = 0; count < seats[index].length; count++){

                if(number.equals(reservationNumbers[index][count])){

                    System.out.println("""
                            
                            ========================================
                            AIRLINE RESERVATION
                            ========================================
                            """ + "Reservation No: " + reservationNumbers[index][count] + """
                            
                            Passenger Name: """ + passengerNames[index][count] + """
                            Seat
