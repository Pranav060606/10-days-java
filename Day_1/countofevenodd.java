package Day_1;
public class countofevenodd {
    public static void main(String[] args) {
        int[] nums = {-1,-9,0,-5,2};
        int evenCount = 0;
        int oddCount = 0;
        for(int i = 0; i<nums.length; i++){
            if(nums[i] % 2 == 0){
                evenCount++;
            }else{
                oddCount++;
            }
        }
        System.out.println("Number of even numbers: " + evenCount);
        System.out.println("Number of odd numbers: " + oddCount);
    }     
}
