
package ArraysAndAlgorithm;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class VowelsInNames {

    public static void main(String[] args) {
        File file = new File("names.txt");
        int count;
        String currentName;
        
        try {
            Scanner input = new Scanner(file);
            System.out.println(file + " found & loaded.");
            
            //read file
            while(input.hasNext()){
                currentName = input.next();
                count = countVowels(currentName);
                System.out.println(currentName + " contains " + count + " vowels.");
            }   
            input.close(); //close the file 
            
        } catch (FileNotFoundException fnfe) {
            System.out.println(file + " not found.");
        }
        
    }
    
    public static int countVowels (String name){
        int vowelCount = 0;
        char [] vowels = "aeiouy".toCharArray(); //vowels converted to a char to read single characters
        
        //loop through each name
        for (int i = 0; i < name.length(); i++) {
            //itterate through each vowel
            for (int j = 0; j < vowels.length; j++) {
                //compare the current letter to each vowel
                if (name.charAt(i) == vowels[j]) {
                    vowelCount++;
                    break; //stop checking as soon as a vowel is recognized 
                }
            }
        }
        
        return vowelCount;
    }
    
}
