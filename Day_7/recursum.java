package Day_7;
public class recursum {
    static int count = 1;
    static int sum = 0;
    static int sum(int n){
        sum+=count;
        count++;
        if(count > n){
            return sum;
        }
        return sum(n);
    }
    public static void main(String[] args) {
        System.out.println(sum(10));
    }
}
