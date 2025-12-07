
/**
 * Write a description of class canete5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class canete5
{
    public static void main (String [] args) {
        
        int [] nums = {10, 20, 35, 40, 50};
        
        int search = 36;
        
        for (int jc = 0; jc < nums.length; jc++) {
            if (nums[jc] == search) {
                System.out.println(search + "found at index " + jc);
                break;
            }
        }
    }
}