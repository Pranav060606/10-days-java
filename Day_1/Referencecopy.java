package Day_1;
import java.util.Arrays;    
public class Referencecopy {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        int [] b = a; // Reference copy
        a[0] = 10; // Modifying the first element of array a
        System.out.println("Array a: " + Arrays.toString(a)); // Output: [10, 2, 3, 4, 5]
        System.out.println("Array b: " + Arrays.toString(b)); // Output: [10, 2, 3, 4, 5] because b is a reference to the same array as a
        }
    }