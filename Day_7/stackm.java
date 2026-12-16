//stack using stack method
package Day_7;
import java.util.Stack;
public class stackm {
    static String reverse(String text){
        Stack<Character> s = new Stack<>();
        for(char c : text.toCharArray()){
            s.push(c);
        }
        StringBuilder res = new StringBuilder();
        while(!s.isEmpty()){
            res.append(s.pop());
        }
        return res.toString();
    }   
    public static void main(String[] args) {
        System.out.println(reverse("Hello"));
    } 
}
