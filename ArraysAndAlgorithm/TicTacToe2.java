
package ArraysAndAlgorithm;


public class TicTacToe2 {

    public static void main(String[] args) {
        String[][] board = {
            {null, null, null},
            {null, null, null},
            {null, null, null}
        };
        
        printBoard(board);
        board = updateBoard(board, 'X', 1, 2);
        printBoard(board);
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
        }
        return board;
    }
    
}
