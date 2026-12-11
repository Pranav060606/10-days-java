package Day_3;
import java.util.*;
public class hashset {
    public static void main(String[] args) {
        HashSet<Integer> a = new HashSet<>();
        HashSet<Integer> b = new HashSet<>();
        a.add(10);
        a.add(12);
        a.add(11);
        a.add(13);
        a.add(14);
        b.add(10);
        b.add(18);
        b.add(17);
        b.add(16);
        b.add(15);
        System.out.println(a);
        System.out.println(b);
        a.addAll(b);
        System.out.println(a);
        
    }

    
    
}
