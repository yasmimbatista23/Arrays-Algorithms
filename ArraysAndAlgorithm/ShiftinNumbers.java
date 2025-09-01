
package ArraysAndAlgorithm;

public class ShiftinNumbers {

    public static void main(String[] args) {
       String myNumber = "356";
       int shift = 3;
       
        System.out.println("Original Number: " + myNumber);
        
        System.out.println("Shifted Number: " + shiftDigits(myNumber, shift));
    }
    
    public static String shiftDigits(String myNumber, int shift){
        char [] numbers = "0123456789".toCharArray();
        String shiftedNumber = "";
        char currentChar;
        int numPos;
        
        for (int i = 0; i < myNumber.length(); i++) {
            //find the iTH character of the original string
            currentChar = myNumber.charAt(i);
            
            //find the index of that currentChar (where is it in the array)
            numPos = String.valueOf(numbers).indexOf(currentChar); //where is the currentChar inside of the array of numbers
            
            //perform the shift
            int sum = numPos + shift;
            shiftedNumber += numbers[sum]; //shiftedNumber here is storing the previous shifted numbers and will add the new one 
        }
        
        return shiftedNumber;
    }
    
}
