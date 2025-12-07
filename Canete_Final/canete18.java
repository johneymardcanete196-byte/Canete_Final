
/**
 * Write a description of class canete18 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class canete18
{
      public static void main (String [] args) {
        
        int[] cne = {10, 20, 30, 10, 50}; 
        
        boolean hasDuplicate = false; 

        for (int jc = 0; jc < cne.length; jc++) {
            for (int c = jc + 1; c< cne.length; c++) {
                if (cne[jc] == cne[c]) {
                    hasDuplicate = true;
                    break; 
                }
            }
            if (hasDuplicate) {
                break; 
            }
        }

        if (hasDuplicate) {
            System.out.println("The array contains duplicated values.");
        } else {
            System.out.println("No duplicates found in the array.");
        }
    }
}