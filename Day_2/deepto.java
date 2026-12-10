package Day_2;
import java.util.*;
public class deepto {
    public static void main(String[] args){
    int[][] arr = {{1,2},{3,4},{5,6}};
    System.out.println(Arrays.deepToString(arr));
    int[][] arr2 = {{1,2},{3,4},{5,6}};
    System.out.println(Arrays.deepEquals(arr,arr2));
    // deep is used for 2d array and added as a prefix of the 1d array functions 
    }
}
