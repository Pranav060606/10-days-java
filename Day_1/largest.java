package Day_1;
public class largest {
    public static void main(String[] args) {
    int[] nums = {-1,-10,1,2,-21};
    int largest = nums[0];
    int smallest = nums[0];
    for(int i = 1; i<nums.length; i++){
        if(nums[i] > largest){
            largest = nums[i];
        }
        if(nums[i] < smallest){
            smallest = nums[i];
        }
    }
    System.out.println("Largest number in the array is: " + largest);
    System.out.println("Smallest number in the array is: " + smallest);
}
}