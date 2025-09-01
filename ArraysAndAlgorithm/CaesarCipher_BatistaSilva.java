
package ArraysAndAlgorithm;

//Student: Yasmim Isabela Batista Silva

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class CaesarCipher_BatistaSilva {

    public static void main(String[] args) {
        
        File file = new File ("passwords.txt");
        String decrypted = "";
       
        try {
            Scanner input = new Scanner(file);
                            
            while (input.hasNext()){ 
            System.out.println(input.nextLine()); 
            }
            input.close();
        } catch (FileNotFoundException fnf) {
            System.out.println(file + " not found");
        }
        
    }
    
    public static String decrypt(String pass, int shift){
        char [] letters = "abcdefghijklmnopqrstuvwxyz".toCharArray();
        
        int letterPos;
        char currentChar;
        int sub;
        
        shift = 5;
        
        for (int i = 0; i < letters.length; i++) {
            currentChar = letters[i];
            letterPos = String.valueOf(letters).indexOf(currentChar);
            sub = letterPos - shift;
            pass += letters[sub];
            
            if (sub < 0) {
                currentChar = letters[25];
            }
        }
        return pass;
    }
    
}
