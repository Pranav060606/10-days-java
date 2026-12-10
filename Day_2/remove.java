package Day_2;
import java.util.*;
public class remove {
    public static void main(String[] args){
    int[] a = {1,1,2,2,3,4};
    int write = 0;
    for(int read = 0; read< a.length; read++){
        if(write == 0 || a[read]!=a[write - 1]){
            a[write] = a[read];
            write++;
        }
    }   
    System.out.println("K = "+write);
    System.out.println(Arrays.toString(Arrays.copyOf(a, write)));
}
}