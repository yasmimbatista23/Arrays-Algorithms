
package ArraysAndAlgorithm;

import java.util.Scanner;

public class TicTacToe3 {

    public static void main(String[] args) {
        String[][] board = {
            {null, null, null},
            {null, null, null},
            {null, null, null}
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
        turnCount++; //move to new turn
        } while(turnCount <= 9);
        System.out.println("Game ends in a draw.");
    }
    
    public static void printBoard(String [][] board){
        //rows
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                //print each cell (if empty)
                if (board[r][c] == null) {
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
        if (board[row][col] == null) {
            board[row][col] = "[" + player + "]";
        } else {
            System.out.println("Someone was already placed there. You forfeit the game.");
            System.exit(0);
        }
        return board;
    }
    
}
