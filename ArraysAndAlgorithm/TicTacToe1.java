
package ArraysAndAlgorithm;


public class TicTacToe1 {

    public static void main(String[] args) {
        String[][] board = {
            {null, null, null},
            {null, null, null},
            {null, null, null}
        };
        
        printBoard(board);
    }
    
    public static void printBoard(String [][] board){
        //rows
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                //print each cell (if empty)
                if (board[r][c] == null) {
                    System.out.print("[ ]");
                }
            }
            System.out.println(""); //new row
        }
        
    }
    
}
