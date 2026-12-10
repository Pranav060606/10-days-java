package Day_1;
public class square {
    public static void main(String[] args) {
    int[] arr = {2,5,3,8,6,9};
    for(int i=0; i<arr.length; i++){
        arr[i] = arr[i] * arr[i];
    }
    System.out.println("Squared array:");
    for(int i=0; i<arr.length; i++){
        System.out.print(arr[i] + " ");
    }
    }
}
