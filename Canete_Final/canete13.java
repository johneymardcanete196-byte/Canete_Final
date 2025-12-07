
/**
 * Write a description of class canete13 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class canete13
{
          public static void main (String [] args) {
        
        int[] grades = {80, 65, 90, 70, 76, 50, 88};

        int passed = 0;
        int failed = 0;

        for (int jc = 0; jc < grades.length; jc++) {
            if (grades[jc] > 75) {
                passed++;
            } else if (grades[jc] < 75) {
                failed++;
            }
        }

        System.out.println("Number of students who passed: " + passed);
        System.out.println("Number of students who failed: " + failed);
    }
}