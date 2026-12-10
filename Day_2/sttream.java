package Day_2;
import java.util.*;
public class sttream {
    public static void main(String[] args){
    int[] a = {1,2,3,4};

    //sum using stream
    int sum = Arrays.stream(a).sum();
    System.out.println(sum);   
    
    
    //to find the minimum and maximum using the stream function
    int min = Arrays.stream(a).min().orElse(0);
    int max = Arrays.stream(a).max().orElse(0);
    System.out.println(min);
    System.out.println(max);


    //to find the average using stream
    double avg = Arrays.stream(a).average().orElse(0);
    System.out.println(avg);

    //filter using stream
    int[] even = Arrays.stream(a).filter(i -> i%2 == 0).toArray();
    System.out.println(Arrays.toString(even));

    // count
    long count = Arrays.stream(a).filter(i -> i%2 != 0).count();
    System.out.println(count);
}
}