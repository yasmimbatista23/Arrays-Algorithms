
package ArraysAndAlgorithm;

import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TicTacToeFinal {
    
        public static final String RESET = "\u001B[0m";
        public static final String BLACK = "\u001B[30m";
        public static final String RED = "\u001B[31m";
        public static final String GREEN = "\u001B[32m";
        public static final String YELLOW = "\u001B[33m";
        public static final String BLUE = "\u001B[34m";
        public static final String PURPLE = "\u001B[35m";
        public static final String CYAN = "\u001B[36m";
        public static final String WHITE = "\u001B[37m";
        
    public static void main(String[] args) {
        
               
        String[][] board = {
            {"", "", ""},
            {"", "", ""},
            {"", "", ""}
        };
        printBoard(board);
                
        //add user input
        Scanner scan = new Scanner(System.in);
        int row = -1;
        int col = -1;
        char[] players = {'X', 'O'};
        char player;
        int turnCount = 1;
        char choice;
        
        do {
            System.out.println("Turn " + turnCount);    
            
        //determine whose turn it is
        if (turnCount %2 == 1) {
            player = 'X';
         
            //prompt player
            System.out.print("Enter yout move (A - I): ");
            choice = scan.next().toUpperCase().charAt(0);
            
            if(choice == 'A') { row = 0; col = 0;  }
            else if(choice == 'B') { row = 0; col = 1; }
            else if(choice == 'C') { row = 0; col = 2; }
            else if(choice == 'D') { row = 1; col = 0; }
            else if(choice == 'E') { row = 1; col = 1; }
            else if(choice == 'F') { row = 1; col = 2; }
            else if(choice == 'G') { row = 2; col = 0; }
            else if(choice == 'H') { row = 2; col = 1; }
            else if(choice == 'I') { row = 2; col = 2; }
            
            board = updateBoard(board, player, row, col);
        } else {
            player = 'O';
            board = moveAI(board, player);
        }
        
        printBoard(board);
        
        //check if we have a winner
            if (isVictory(board, player)) {
                System.out.println("Player " + player + " wins!");
                System.exit(0);
            }
        
        turnCount++; //move to new turn
        } while(turnCount <= 9);
        System.out.println("Game ends in a draw.");
    }
    
    public static void printBoard(String [][] board){
        //letter grid
        char[][]letters = {
            {'A', 'B', 'C'},
            {'D', 'E', 'F'},
            {'G', 'H', 'I'}
        };
                
        //rows
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                //print each cell (if empty)
                if (board[r][c].equals("")) {
                    System.out.print("[" + letters[r][c] + "]");
                } else {
                    System.out.print(board[r][c]);
                }
            }
            System.out.println(""); //new row
        }
        System.out.println("==========");
    }
    
    public static String[][] updateBoard(String [][] board, char player, int row, int col){
        Scanner scan = new Scanner(System.in);
        if (board[row][col].equals("")) {
            board[row][col] = GREEN + "[" + player + "]" + RESET;
        } else {
            System.out.println("Someone was already placed there. You forfeit the game.");
            System.out.println("Enter a desired ROW (0-2): ");
            row = scan.nextInt();
            System.out.println("Enter a desired COL (0-2): ");
            col = scan.nextInt();
            updateBoard(board, player, row, col);
        }
        return board;
    }
    
    public static String[][] moveAI(String[][] board, char player){
        System.out.println("AI's Move!");
        int row = (int)(Math.random()*3);
        int col = (int) (Math.random()*3);
        
        try {
            //pause for 1 second
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            System.out.println("Error");
        }
        
        if (board[row][col].equals("")) {
            board[row][col] = BLUE + "[" + player + "]" + RESET;
        } else {
            moveAI(board, player);
            System.out.println("Recursion! (Trying again).");
        }
        return board;
    }
    
    public static boolean isVictory(String[][] board, char player){ //check if someone win
        String p;
        if(player == 'X') p = GREEN + "[" + player + "]" + RESET ; // So colors do not effect our winning checks (Weird but i.e. GREEN effects String)
        else p = BLUE + "[" + player + "]" + RESET ; 
        
        //first row
        if (board[0][0].equals(p)&& board[0][1].equals(p) && board[0][2].equals(p)) {
            return true;
        }
         // Second Row
        else if( (board[1][0].equals(p) && board[1][1].equals(p) && board[1][2].equals(p))) {
            return true;
        }
        // Third Row
        else if( (board[2][0].equals(p) && board[2][1].equals(p) && board[2][2].equals(p))) {
            return true;
        }
        // Diag top left down
        else if( (board[0][0].equals(p) && board[1][1].equals(p) && board[2][2].equals(p))) {
            return true;
        }
        // Diag Right
        else if( (board[0][2].equals(p) && board[1][1].equals(p) && board[2][0].equals(p))) {
            return true;
        }
         // First col down
        else if( (board[0][0].equals(p) && board[1][0].equals(p) && board[2][0].equals(p))) {
            return true;
        }
        // Second col down
        else if( (board[0][1].equals(p) && board[1][1].equals(p) && board[2][1].equals(p))) {
            return true;
        }
        // Third col down
        else if( (board[0][2].equals(p) && board[1][2].equals(p) && board[2][2].equals(p))) {
            return true;
        }
        return false;
    }
    
}
