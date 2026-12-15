package Day_6;
import java.util.*;
public class stack {
    public static void main(String[] args) {
        // next greater element using stack application
        int[] arr = {4,5,2,25};
        int n = arr.length;
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        for(int i = n-1; i>=0;i--){
            while(!stack.isEmpty() && stack.peek()<= arr[i]){
                stack.pop();
            }
            result[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(arr[i]);
        }
            System.out.print(Arrays.toString(result));
        
    }
}
