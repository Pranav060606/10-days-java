package Day_7;
import java.util.*;
public class calpoint {
    static int point(String[] ops){
        Stack<Integer> s = new Stack<>();
        for(String op : ops){
            if(op.equals("C")){
                s.pop();
            }
            else if(op.equals("D")){
                s.push(2 * s.peek());
            }
            else if(op.equals("+")){
                int last = s.pop();
                int sum = last + s.peek();
                s.push(last);
                s.push(sum);
            }
            else{
                s.push(Integer.parseInt(op));
            }
        }
        int total = 0;
        for(int score : s){
            total+=score;
        }
        return total;
    }
    public static void main(String[] args) {
        String[] ops = {"5","3","C","D","+"};
        System.out.println(point(ops));
    }
    
}
