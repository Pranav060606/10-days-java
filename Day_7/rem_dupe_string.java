package Day_7;
import java.util.*;
public class rem_dupe_string {
    static String removeDuplicateString(String text){
        Stack<Character> s = new Stack<>();
        for(char c : text.toCharArray()){
            if(!s.isEmpty() && s.peek() ==c){
                s.pop();
            }else{
                s.push(c);
            }
            System.out.println("s= "+s);
            System.out.println("s=" +c);
            System.out.println("----------");
        }
        StringBuilder str = new StringBuilder();
        for(char ch : s){
            str.append(ch);
        }
        return str.toString();
    }
    public static void main(String[] args) {
        System.out.println(removeDuplicateString("aabbccab"));
    }
    
}
