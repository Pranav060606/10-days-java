package Day_3;
import java.util.*;
public class stack {
    public static void main(String[] args) {
        Stack<Integer> a = new Stack<>();
        
        a.push(20);
        a.push(33);
        a.push(99);
        System.out.println(a);
        
        a.pop();
        System.out.println(a);
        
        System.out.println(a.peek());

        a.push(21);
        a.push(32);
        a.push(98);
        System.out.println(a);

        System.out.println(a.search(32));

        System.out.println(a.isEmpty());

        System.out.println(a.size());

        System.out.println(a.contains(99));

        a.clear();
        System.out.println(a);
    }
    
}