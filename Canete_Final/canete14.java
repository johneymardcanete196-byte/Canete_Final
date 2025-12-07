
/**
 * Write a description of class canete14 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class canete14
{
     public static void main (String [] args) {
        
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.print("Original array: ");
        for (int jc = 0; jc < numbers.length; jc++) {
            System.out.print(numbers[jc] + " ");
        }

        System.out.println();

        System.out.print("\nReversed array: ");
        for (int jc = numbers.length - 1; jc >= 0; jc--) {
            System.out.print(numbers[jc] + " ");
        }
    }
}