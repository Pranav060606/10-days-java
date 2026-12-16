package Day_7;
public class recur {
    static int count = 0;
    //void recursion
    static void printnum(int n){
        if(count < n){
            count++;
            System.out.println(count);
            printnum(n);
        }
    }
    public static void main(String[] args) {
        recur.printnum(10);
    }
    
}
