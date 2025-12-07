
/**
 * Write a description of class canete8 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class canete8
{
     public static void main(String [] args) {
        
        int[] A = {5, 10, 15, 20, 25};
        int[] B = new int[A.length];  

        
        for (int jc = 0; jc < A.length; jc++) {
            B[jc] = A[jc];
        }

        
        System.out.println("Array A:");
        for (int jc = 0; jc < A.length; jc++) {
            System.out.print(A[jc] + " ");
        }

        
        System.out.println("\n\nArray B (copied values):");
        for (int jc = 0; jc < B.length; jc++) {
            System.out.print(B[jc] + " ");
        }
    }
}