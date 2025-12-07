
/**
 * Write a description of class canete2 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class canete2
{
     public static void main (String [] args) {
        int [] numbers = {1, 7, 3, 7, 4, 7, 8, 7, 5, 7,};
        
        int count = 0;
        
        for (int jc = 0; jc < numbers.length; jc++) {
            if (numbers [jc] == 7) {
                count++;
            }
        }
        System.out.println("The number 7 appears " + count + " times.");
    }
}