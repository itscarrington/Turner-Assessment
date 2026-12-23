//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
import Game.tictactoe;

void main() {
    /*
    Build a Tic Tac Toe game where a human plays against the computer.
    The computer opponent should be unbeatable: the best a human can do is draw.
    Use any language you like.
    No GUI is needed. Playable in the command line is perfectly fine

    How to set up:
    1) set up a regular tic tac toe game:
    Setting up the game board (via Game.tictactoe class):

    2)take in user input
        1. Ask if user wants to play
        2. If yes
            1. For now, the computer will be X and user will be O
            2. when it is user's turn, they choose the key value on the board that is available
            3. When it is a computer's turn, it will analyze the remaining options and choose the best key value for its game
               1. How can a computer analyze its options?
                    1. Utilize the key values
        3. If no, stop the game
    */
    tictactoe game = new tictactoe();
    Boolean isPlaying = true;
    int round = 0;
    String replay;
    int position;

    Scanner question = new Scanner(System.in);
    System.out.println("Do you want to play? Type yes or no: ");

    String ans = question.nextLine();
    if (ans.equals("yes") || ans.equals("Yes")){
        System.out.println("Great, lets play!!");
        System.out.println("Game Rules:");
        System.out.println("Computer is X, you are O. Computer will start");
        System.out.println("To submit your answer, enter a 2 digit number:");
        System.out.println("The first digit is the row and the second is the column");
        System.out.println("Ex: 22 - 2nd row 2nd column");

        while(isPlaying){
            round++;
            position = game.computerTurn();
            game.updateBoard("computer",position);
            game.visual();
            if(game.computerWon()){
                System.out.println("Computer Won! You loose...");
                System.out.println("Do you want to play again? Enter yes or no: ");
                replay = question.nextLine();
                if(replay.equals("No") || replay.equals("no")){
                    game.resetBoard();
                    isPlaying = false;
                } else{
                    game.resetBoard();
                    round = 0;
                }
            }
            System.out.println("Your turn");
            System.out.println("Enter your choice: ");
            String userAns = question.nextLine();
            position = Integer.parseInt(userAns);
            game.updateBoard("user", position);
            game.visual();
            if(game.userWon()){
                System.out.println("You won, Hoorayy!!!");
                System.out.println("Do you want to play again? Enter yes or no: ");
                replay = question.nextLine();
                if(replay.equals("No") || replay.equals("no")){
                    game.resetBoard();
                    isPlaying = false;
                } else{
                    game.resetBoard();
                    round = 0;
                }
            }
            if(round == 9){
                System.out.println("Its a Draw!");
                System.out.println("Do you want to play again? Enter Yes or No: ");
                replay = question.nextLine();
                if(replay.equals("No") || replay.equals("no")){
                    game.resetBoard();
                    isPlaying = false;
                } else{
                    game.resetBoard();
                    round = 0;
                }
            }
        }

    } else{
        System.out.println("Your loss");
    }


}

