package Day_2;
import java.util.*;
public class compare {
    public static void main(String[] args){
    int[] a ={1,2};
    int[] b = {2,3};
    int[] c = {2,3};
    int[] d = {2,1};
    System.out.println(Arrays.compare(a,b));
    System.out.println(Arrays.compare(b,c));
    System.out.println(Arrays.compare(c,d));

    //Mismatch in arrays
    int[] arr1 = {10,20,30};
    int[] arr2 = {10,20,30};
    System.out.println(Arrays.mismatch(arr1, arr2));
    // if mismatch found prints 1, if not found prints -1
    }
}
