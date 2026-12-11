package Day_3;
import java.util.*;
public class vector {
    public static void main(String[] args){
    Vector<Integer> a = new Vector<>();

    a.add(5);
    a.add(10);
    a.add(2,15);
    System.out.println(a);

    System.out.println(a.get(2));

    a.set(1, 12);
    System.out.println(a);

    a.remove(1);
    System.out.println(a);

    System.out.println(a.contains(10));

    System.out.println(a.indexOf(5));

    a.add(5);
    System.out.println(a);
    System.out.println(a.lastIndexOf(5));

    System.out.println(a.capacity());

    a.add(20);
    System.out.println(a);

    }
}
