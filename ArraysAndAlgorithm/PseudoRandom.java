
package ArraysAndAlgorithm;

public class PseudoRandom {


    public static void main(String[] args) {
        
       notSoRandom(11);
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
