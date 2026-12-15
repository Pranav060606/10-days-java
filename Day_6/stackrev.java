package Day_6;
import java.util.*;
public class stackrev {
    public static void main(String[] args) {
        int[] num = {1,2,3,4,5};
        Deque<Integer> stack = new ArrayDeque<>();
        for(int nums : num){
            stack.push(nums);
        }
        StringBuilder s = new StringBuilder();
        while(!stack.isEmpty()){
            s.append(stack.pop());
            if(!stack.isEmpty()){
                s.append(" ");
            }
        }
        System.out.println(s.toString());
    }
}
