package Day_3;
import java.util.*;
public class linked {
    public static void main(String[] args){
    LinkedList<Integer> a = new LinkedList<>();
    a.add(20);
    a.add(20);
    a.add(20);
    System.out.println(a);
    a.add(1, 30);
    System.out.println(a);

    System.out.println(a.get(1));

    System.out.println(a.lastIndexOf(20));

    a.addFirst(33);
    System.out.println(a);
    
    a.addLast(22);
    System.out.println(a);

    a.replaceAll(e -> (++e *2));
    System.out.println(a);

    LinkedList<Integer> b = new LinkedList<>();
    b.retainAll(a);
    System.out.println(b);

}
}