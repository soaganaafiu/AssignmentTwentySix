import java.util.Scanner;

public class SevenSegment{

    static void boardPrint(char[][] display){

        for(int index = 0; index < display.length; index++){

            for(int count = 0; count < display[index].length; count++){

                System.out.print(display[index][count]);

            }

            System.out.println();

        }

    }

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        while(true){

            System.out.print("Enter an 8-bit binary value (or exit): ");
            String binary = input.nextLine();

            if(binary.equals("exit")){

                break;

            }


            if(binary.length() != 8){

                System.out.println("Invalid input. Enter exactly 8 binary digits.");
                continue;

            }


            boolean valid = true;

            for(int index = 0; index < binary.length(); index++){

                if(binary.charAt(index) != '0' && binary.charAt(index) != '1'){

                    valid = false;
                    break;

                }

            }


            if(valid == false){

                System.out.println("Invalid input. Only 0 and 1 are allowed.");
                continue;

            }


            char[][] display = new char[5][4];


            for(int index = 0; index < display.length; index++){

                for(int count = 0; count < display[index].length; count++){

                    display[index][count] = ' ';

                }

            }


            if(binary.charAt(7) == '1'){

                for(int count = 0; count < 4; count++){

                    display[0][count] = '#';

                }

            }


            if(binary.charAt(6) == '1'){

                display[1][3] = '#';

            }


            if(binary.charAt(5) == '1'){

                display[3][3] = '#';

            }


            if(binary.charAt(4) == '1'){

                for(int count = 0; count < 4; count++){

                    display[4][count] = '#';

                }

            }


            if(binary.charAt(3) == '1'){

                display[3][0] = '#';

            }


            if(binary.charAt(2) == '1'){

                display[1][0] = '#';

            }


            if(binary.charAt(1) == '1'){

                for(int count = 0; count < 4; count++){

                    display[2][count] = '#';

                }

            }


            boardPrint(display);

        }

    }

}
