package Day_2;
import java.util.*;
public class linear_search {
    public static void main(String[] args){
    int[] arr = {8,3,5,3,9,3};
    long count = Arrays.stream(arr).filter(x -> x == 3).count();
    System.out.println(count);

    //first and last occurence
    
    }    
}
