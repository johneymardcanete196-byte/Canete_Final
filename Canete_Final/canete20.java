
/**
 * Write a description of class canete20 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class canete20
{
    public static void main (String [] args) {
        
        int[] cne = {10, 25, 30, 42, 19, 50, 7};

        System.out.print("Even numbers greater than 20: ");
        for (int jc = 0; jc < cne.length; jc++) {
            if (cne[jc] > 20 && cne[jc] % 2 == 0) {
                System.out.print(cne[jc] + " ");
            }
        }
    }
}