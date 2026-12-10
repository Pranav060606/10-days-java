package Day_1;
import java.util.Arrays;
public class shallowcopy {
    public static void main(String[] args) {
        int[][] a = {{1, 2}, {3, 4}};
        int[][] b = a.clone(); // Shallow copy of the 2D array
        a[0][0] = 10; // Modifying the first element of the first row of array a
        System.out.println("Array a: " + Arrays.deepToString(a)); // Output: [[10, 2], [3, 4]]
        System.out.println("Array b: " + Arrays.deepToString(b)); // Output: [[10, 2], [3, 4]] because b is a shallow copy and shares the same inner arrays as a
    }
}
