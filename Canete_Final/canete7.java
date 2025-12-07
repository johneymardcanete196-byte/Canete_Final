
/**
 * Write a description of class canete7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class canete7
{
    public static void main(String [] args) {
        
        int [] salz = {-5, 10, -3, 7, -20, 15};
        
        System.out.println("Original values: ");
        
        for (int jc = 0; jc < salz.length; jc++) {
            System.out.print(salz[jc] + " ");
        }
        
        System.out.println("\n\nConverting negative to positive...");
         
        for (int jc = 0; jc < salz.length; jc++) {
            if (salz[jc] < 0) {
                salz[jc] = -salz[jc];
            }
        }
        
        System.out.println("\nNew values: ");
        for (int jc = 0; jc < salz.length; jc++) {
            System.out.print(salz[jc] + " ");
        }
    }
}