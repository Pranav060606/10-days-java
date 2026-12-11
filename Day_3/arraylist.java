package Day_3;
import java.util.*;
public class arraylist {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(10);
        a.add(30);
        System.out.println(a.add(20));
        System.out.println(a);
        
        a.add(2, 40);
        System.out.println(a);
        
        System.out.println(a.get(2));
        a.set(3, 50);
        System.out.println(a);
        
        a.remove(Integer.valueOf(10));
        System.out.println(a);
        
        a.retainAll(Arrays.asList(40,30));
        System.out.println(a);
        
        System.out.println(a.contains(30));
        
        a.clear();
        System.out.println(a);
        
        a.add(10);
        a.add(30);
        System.out.println(a);
        a.removeAll(a);
        
        a.add(10);
        a.add(30);
        a.add(40);
        a.add(900);
        System.out.println(a);
        ArrayList<Integer> b = new ArrayList<>();
        b.addAll(0,a);
        System.out.println(b);

        a.addAll(b);
        System.out.println(a);

    }
    
}
