import java.util.Arrays;

/**
 * CS 361 HW 1
 *
 * Class describes an implementation of in place insertion sort using a key to
 * iterate through each value
 * The resulting array will be sorted in descending order.
 *
 * @author Kiana Tarter
 */
public class Main {
    public static void main(String[] args) {
        int[] unsortedA = {4,7,8,2,1};
        int n = 5;
        int[] A = insert(unsortedA,n);
        System.out.println(Arrays.toString(A));

        }

    public static int[] insert(int[] A, int n){
        for (int i = 0; i < n; i++){
            int key = A[i];
            int j = i - 1;

            while (j >= 0 && A[j] < key){
                A[j+1] = A[j];
                j--;
            }
            A[j+1] = key;
        }
        return A;
    }
}
