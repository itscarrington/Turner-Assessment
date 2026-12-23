package Game;
import java.util.Random;
public class tictactoe {

    /*
    Each piece is represented by a key value:
            01 | 02 | 03
            10 | 11 | 12
            20 | 21 | 22

     Rules:
     1. Only 2 players
     2. 2 Symbols: 1 player is X the other is O
     3. X goes first (always)
     4. Players take turns placing their symbol in any empty square
     5. A placed symbol cannot be moved or replaced.
     6. The game ends immediately when a player completes a winning line.

     How to win:
     - 3 of the same symbols must be in a straight line
     - Horizontally: across a row
     - Vertically: down a column
     - Diagonally: from corner to corner

     There are eight possible winning lines: three rows, three columns, and two diagonals.

     If all nine squares are filled and neither player has three symbols in a row, the game is a draw
     */

    String[][] test = {{"*", "*", "*"}, {"*", "*", "*"}, {"*", "*", "*"}};

    String computer; //X
    String user; //O


    public tictactoe(){
        //iniate the players
        computer = "X";
        user = "O";
    }

    //show game board method
    public void visual(){
        for(int r = 0; r<test[0].length; r++){
            for(int c = 0; c<test[0].length; c++){
                System.out.print(test[r][c]);
                if(c==2){
                    System.out.println("");
                }
            }
        }
    }

    //edit game board method
    public void updateBoard(String player, int position){
        int row = position/10;
        int col = position % 10;
        if(player.equals("computer")){
            test[row][col] = computer;
        } else{
            test[row][col] = user;
        }
        //return test;
    }

    public void resetBoard(){
        for(int r = 0; r<2; r++){
            for(int c = 0; c<2; c++){
                test[r][c] = "*";
            }
        }
        //return test;
    }

    public Boolean computerWon(){
//        - Horizontally: across a row
//        - Vertically: down a column
//        - Diagonally: from corner to corner
        int r = 0;
        int c = 0;
        if(test[r][c].equals("X")){
            //checks horizontally
            while(r!=2){
                if(test[r][c].equals(test[r][c+1]) && test[r][c+1].equals(test[r][c+2])){
                    return true;
                }
                r++;
            }
            r=0;

            //checks vertically
            while(c!=2){
                if(test[r][c].equals(test[r+1][c]) && test[r+1][c].equals(test[r+2][c])){
                    return true;
                }
                c++;
            }
            c=0;

            //checks diagonally
            if(test[r][c].equals(test[r+1][c+1]) && test[r+1][c+1].equals(test[r+2][c+2])){
                return true;
            } else if(test[r+2][c].equals(test[r+1][c+1]) && test[r+1][c+1].equals(test[r][c+2])){
                return true;
            }
        }

        return false;

    }

    public Boolean userWon(){
        //- Horizontally: across a row
//        - Vertically: down a column
//        - Diagonally: from corner to corner
        int r = 0;
        int c = 0;
        if(test[r][c].equals("O")){
            //checks horizontally
            while(r!=2){
                if(test[r][c].equals(test[r][c+1]) && test[r][c+1].equals(test[r][c+2])){
                    return true;
                }
                r++;
            }
            r=0;

            //checks vertically
            while(c!=2){
                if(test[r][c].equals(test[r+1][c]) && test[r+1][c].equals(test[r+2][c])){
                    return true;
                }
                c++;
            }
            c=0;

            //checks diagonally
            if(test[r][c].equals(test[r+1][c+1]) && test[r+1][c+1].equals(test[r+2][c+2])){
                return true;
            } else if(test[r+2][c].equals(test[r+1][c+1]) && test[r+1][c+1].equals(test[r][c+2])){
                return true;
            }
        }
        return false;
    }


    //computer turn
    public int computerTurn(){
        System.out.println("Computer turn");
        Random ran = new Random();
        int cRow = ran.nextInt(3);
        int cCol = ran.nextInt(3);
        int count = 0;

        //checks if a space is taken and will keep randomizing the option until it finds an empty space or i = 9;
        while(!test[cRow][cCol].equals("*")){
            //System.out.println(count);
            cRow = ran.nextInt(3);
            cCol = ran.nextInt(3);
        }

        String r = Integer.toString(cRow);
        String c = Integer.toString(cCol);
        String pos = r + c;
        return Integer.parseInt(pos);
    }
}
