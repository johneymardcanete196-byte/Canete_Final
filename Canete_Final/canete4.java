
/**
 * Write a description of class canete4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class canete4
{
        public static void main (String [] args) {
        
        int [] nums = {5, 12, 3, 9, 25};
        
        int smallest = nums[0];
        int largest = nums[0];
        
        for (int jc = 1; jc < nums.length; jc++)
        {
            if (nums[jc] < smallest) {
                smallest = nums[jc];
            }
            if(nums[jc] > largest) {
                largest = nums[jc];
            }
        }
        System.out.println("Smallest number: " + smallest);
        
        System.out.println("Largest number: " + largest);
    }

}