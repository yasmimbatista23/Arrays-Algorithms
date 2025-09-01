
package ArraysAndAlgorithm;

import java.util.Scanner;

public class TicTacToe4 {

    public static void main(String[] args) {
        String[][] board = {
            {"", "", ""},
            {"", "", ""},
            {"", "", ""}
        };
        
        printBoard(board);
                
        //add user input
        Scanner scan = new Scanner(System.in);
        int row, col;
        char[] players = {'X', 'O'};
        char player;
        int turnCount = 1;
        
        do {
            System.out.println("Turn " + turnCount);    
            
        //prompt player
        System.out.print("Enter your desired ROW (0-2): ");
        row = scan.nextInt();
        
        System.out.print("Enter your desired COLUMN (0-2): ");
        col = scan.nextInt();
        
        //determine whose turn it is
        if (turnCount %2 == 1) {
            player = 'X';
        } else {
            player = 'O';
        }
        
        board = updateBoard(board, player, row, col);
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
        //rows
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                //print each cell (if empty)
                if (board[r][c].equals("")) {
                    System.out.print("[ ]");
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
            board[row][col] = "[" + player + "]";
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
    
    public static boolean isVictory(String[][] board, char player){ //check if someone win
        String p = "[" + player + "]";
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
