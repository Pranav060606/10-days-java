package Day_7;
import java.util.*;
public class valid {
    static boolean isValid(String text){
        Deque<Character> s = new ArrayDeque<>();
        for(char c : text.toCharArray()){
            if(c == '(' || c == '[' || c=='{'){
                s.push(c);
            }
            else{
                if(s.isEmpty()){
                    return false;
                }
                char open = s.pop();
                if(c==')' && open != '('){
                    return false;
                }
                if(c==']' && open != '['){
                    return false;
                }
                if(c=='}' && open != '{'){
                    return false;
                }
            }
        }
        return s.isEmpty();
    }
    public static void main(String[] args) {
        System.out.println(isValid("{([])}"));
        System.out.println(isValid("{([)]}"));
    }
}