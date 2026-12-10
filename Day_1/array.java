package Day_1;
public class array {
    public static void main(String[] args){
        int[] nums = {10,11,12,13,14};
        for(int i = 0; i< nums.length; i++){
            System.out.print(nums[i] + " ");
        }
        nums[2] = 100;
        System.out.println();
        for(int i = nums.length - 1; i>=0 ; i--){
            System.out.print(nums[i] + " ");
        }
    }
}