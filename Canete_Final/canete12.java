
/**
 * Write a description of class canete12 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class canete12
{
    public static void main (String [] args) {
        
        int[] cne = {5, 1, 5, 3, 5, 5, 6};
        int target = 5; 
        int count = 0;

        for (int jc = 0; jc < cne.length; jc++) {
            if (cne[jc] == target) {
                count++;
            }
        }
        
        if (count >= 3) {
            System.out.println(target + " appears at least 3 times.");
        } else {
            System.out.println(target + " does NOT appear 3 times. There are only " + count + " number 5.");
        }
    }
}