package Day_4;
import java.util.ArrayList;
import java.util.Arrays;
public class firstlast {
    public static void main(String[] args) {
        int target = 3;
        Integer[] arr ={1,2,3,4,3,6};
        ArrayList<Integer> h = new ArrayList<>();
        h.addAll(Arrays.asList(arr));
        System.out.println(h.indexOf(target));
        System.out.println(h.lastIndexOf(target));
    }
    
}
