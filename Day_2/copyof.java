package Day_2;
import java.util.*;
public class copyof{
    public static void main(String[] args){
    int[] a = {10,20,30,40};
    int[] b = Arrays.copyOf(a, 5);
    int[] c = Arrays.copyOfRange(b, 0, 2);
    System.out.println(Arrays.toString(b));
    System.out.println(Arrays.toString(c));
    }    
}
