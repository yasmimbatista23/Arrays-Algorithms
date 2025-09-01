
package ArraysAndAlgorithm;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class ReadTextDefaultLocation {

    
    public static void main(String[] args) {
        File file = new File("example.txt");
        
        try {
            Scanner input = new Scanner(file);
            
            while (input.hasNext()){ // check if there's something in the file
                System.out.println(input.nextLine()); // read the content in the file
            }
            input.close();
                        
            System.out.println(file + " found and opened.");
        } catch (FileNotFoundException fnfe){
            System.out.println(file + " not found.");
        }
    }
    
}
