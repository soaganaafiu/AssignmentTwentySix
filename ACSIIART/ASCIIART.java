public class ASCIIART{

    static void boardPrint(char[][] board){

        for(int index = 0; index < board.length; index++){

            for(int count = 0; count < board[index].length; count++){

                System.out.print(board[index][count]);

            }

            System.out.println();

        }

    }

    public static void main(String[] args){

        char[][] board = new char[7][7];


        for(int index = 0; index < board.length; index++){

            for(int count = 0; count < board[index].length; count++){

                board[index][count] = ' ';

            }

        }


        for(int index = 0; index < board.length; index++){

            for(int count = 0; count < board[index].length; count++){

                if(index <= 3){

                    if(count >= 3 - index && count <= 3 + index){

                        board[index][count] = '*';

                    }

                }

                else{

                    if(count >= index - 3 && count <= 9 - index){

                        board[index][count] = '*';

                    }

                }

            }

        }


        boardPrint(board);

    }

}
