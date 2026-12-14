import java.util.Scanner;

public class CinemaSeatingChart{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        char cinemaSeatArrangement[][] = new char[4][5];

        
        for(int row = 0; row < cinemaSeatArrangement.length; row++) {

            for(int column = 0; column < cinemaSeatArrangement[row].length; column++) {

                cinemaSeatArrangement[row][column] = 'O';

                if(index < 2){

                    System.out.print(" | ");

                }

            }

        }





        System.out.println("Cinema Seating Chart");

        for(int row = 0; row < cinemaSeatArrangement.length; row++) {

            for(int column = 0; column < cinemaSeatArrangement[row].length; column++) {

                System.out.print(cinemaSeatArrangement[row][column] + " ");

            }

            System.out.println();

        }





        System.out.print("Enter your seat row number: ");
        int inputOfRow = input.nextInt();
        
        System.out.print("Enter your seat column number: ");
        int inputOfColumn = input.nextInt();
        
        int indexOfRow = inputOfRow - 1;
        int indexOfColumn = inputOfColumn - 1;
        
        if (indexOfRow >= 0 && indexOfRow < 4 && indexOfColumn >= 0 && indexOfColumn < 5) {
            
            if (cinemaSeatArrangement[indexOfRow][indexOfColumn] == 'O') {

                cinemaSeatArrangement[indexOfRow][indexOfColumn] = 'X';
                
                System.out.println("Updated Seating Chart:");

                for(int row = 0; row < cinemaSeatArrangement.length; row++) {

                    for(int column = 0; column < cinemaSeatArrangement[row].length; column++) {

                        System.out.print(cinemaSeatArrangement[row][column] + " ");

                    }

                    System.out.println();

                }

            } 

                else {

                    System.out.println("Sorry, seat already occupied.");

                }

        } 

            else {

                System.out.println("Invalid row or seat selection!");

            }    
 
    }


}





             
