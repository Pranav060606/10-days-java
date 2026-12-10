package Day_2;
import java.util.*;
public class fill {
    public static void main(String[] args) {
        int[] arr = new int[5];
        Arrays.fill(arr, 10);
        System.out.println(Arrays.toString(arr));

        int[] ar = {1, 2, 3, 4, 5};
        Arrays.fill(ar, 1, 3, 20);
        System.out.println(Arrays.toString(ar));
    }
    
}
