
/**
 * Write a description of class canete11 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class canete11
{
    public static void main (String [] args) {
        
        int[] cne = {10, 21, 32, 50, 47};

        System.out.println("Even numbers and their indexes:");

        for (int jc = 0; jc < cne.length; jc++) {
            if (cne[jc] % 2 == 0) {  
                System.out.println(cne[jc] + " is even at index " + jc);
            }
        }
    }
}