
/**
 * Write a description of class canete9 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class canete9
{
      public static void main (String [] args) {
        
        Scanner jc = new Scanner(System.in);
        int sum = 0;
        int number;
        
        do {
            System.out.print("Enter a number (0 to stop): ");
            number = jc.nextInt();
            sum += number;
        } while (number != 0);
        
        System.out.println("The total sum is: " + sum);
        jc.close();
    }

}