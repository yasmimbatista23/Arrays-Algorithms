
package ArraysAndAlgorithm;

import java.util.Scanner;


public class RowsAndColumns {

    
    public static void main(String[] args) throws InterruptedException {
        Scanner scan = new Scanner(System.in);
        int rows, cols;
        
        System.out.print("Enter rows --> ");
        rows = scan.nextInt();
        
        System.out.print("Enter columns --> ");
        cols = scan.nextInt();
        
        //outer loop
        for (int r = 0; r < rows; r++) {
            //inner loop
            for (int c = 0; c < cols; c++) {
                Thread.sleep(1000);
                System.out.print("*");
            }
            System.out.println("");
        }
    }
    
}
