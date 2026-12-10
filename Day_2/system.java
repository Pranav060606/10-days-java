package Day_2;
import java.util.*;
public class system {
    public static void main(String[] args){
    int[] a = {1,2,3,4,5};
    int[] b = {0,0,0,0,0};
    System.arraycopy(a, 0, b, 0, 5);
    System.out.println(Arrays.toString(b));
    System.out.println(Arrays.equals(a,b));
}
}
