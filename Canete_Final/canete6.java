
/**
 * Write a description of class canete6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class canete6
{
    public static void main (String [] args) {
        
        int salz[] = {10, 13, 5, 22, 7, 30, 9};
        
        int sum = 0;
        int count = 0;
        
        for (int jc = 0; jc < salz.length; jc++) {
            
            if (salz[jc] % 2 !=0) {
                sum += salz[jc];
                count++;
            }
        }
        
        if (count > 0) {
            double average = (double) sum / count;
            System.out.println("Average for odd numbers = " + average);
        } else {
            System.out.println("No odd numbers found! ");
        }
    }
}