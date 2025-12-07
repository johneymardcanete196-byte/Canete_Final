
/**
 * Write a description of class canete17 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;
public class canete17
{
    public static void main (String [] args) {
        
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];

        System.out.println("Enter 5 numbers:");
        for (int jc = 0; jc < numbers.length; jc++) {
            System.out.print("Number " + (jc + 1) + ": ");
            numbers[jc] = input.nextInt();
        }

        int highest = numbers[0];        
        int secondHighest = 0;           

        for (int jc = 1; jc < numbers.length; jc++) {
            if (numbers[jc] > highest) {
                secondHighest = highest;
                highest = numbers[jc];
            } else if (numbers[jc] > secondHighest && numbers[jc] != highest) {
                secondHighest = numbers[jc];
            }
        }

        System.out.println("Second highest number is: " + secondHighest);
    }
}