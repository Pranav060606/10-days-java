package Day_1;
public class array3 {
    public static void main(String[] args) {
        int sum = 0;    
        int[] nums = {10, 11, 12, 13, 14};

        for(int i : nums){
            System.out.print(i + " ");
            sum+= i;
        }
        System.out.println();
        System.out.println("Sum of the array elements: " + sum);
    }
    
}
