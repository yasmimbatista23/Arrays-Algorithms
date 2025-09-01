
package ArraysAndAlgorithm;

import java.util.Calendar;

public class PseudoRandom2 {


    public static void main(String[] args) {
       Calendar cal = Calendar.getInstance();
       int seed = cal.get(Calendar.MILLISECOND);
       notSoRandom(seed);
    }
    
    public static void notSoRandom(long seed){
        long seedSquared = seed * seed;
        System.out.println("Seed = " + seed + " and Seed^2 = " + seedSquared);
        
        String strSeed = String.valueOf(seedSquared);
        int length = strSeed.length();
        String middleDigits = "";
        middleDigits += strSeed.charAt(length / 2);
        System.out.println(middleDigits);
        
    }
    
}
