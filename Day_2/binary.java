package Day_2;
import java.util.*;
public class binary {
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50 };
        int index = Arrays.binarySearch(arr, 40);
        System.out.println("Element found at index: " + index);
    }
    
}
