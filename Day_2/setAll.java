package Day_2;
import java.util.*;
public class setAll {
    public static void main(String[] args) {
        int[] arr = new int[5];
        Arrays.setAll(arr, i -> (i + 5) * 20);
        System.out.println(Arrays.toString(arr));
    }
    
}
