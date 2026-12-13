package Day_4;
import java.util.*;
public class merge {
    public static void main(String[] args) {
        int[] arr1 = {9,11,2};
        int[] arr2 = {3,17,6,5,0,0};
        int n =0;
        int m = 0;
        for(int num : arr1)
        if(num != 0){
            n++;
        }
        for(int num : arr2 )
        if(num != 0){
            m++;
        }
        int i = 0;
        int j = 0;
        int k = 0;
        int[] result = new int[n+m]; 
        while(i<n && j<m){
            if(arr1[i]<arr2[j]){
                result[k++] = arr1[i++];
            }else{
                result[k++] = arr2[j++];
            }
        }
        while(i<n){
            result[k++] = arr1[i++];
        }
        while(j<m){
            result[k++] = arr2[j++];
        }
        Arrays.sort(result);
        for(int x = 0; x < result.length; x++){
            System.out.print(result[x]+ " ");
        }
    }
}