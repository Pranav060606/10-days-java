package Day_8;
// import java.util.Scanner;
public class fibo {
    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int first = sc.nextInt();
    //     int second = sc.nextInt();
    //     int range = sc.nextInt();
    //     System.out.print(first+ " ");
    //     for(int i = 0; i<range;i++){
    //         int temp = first + second;
    //         System.out.print(temp+ " ");
    //         first = second;
    //         second = temp;
    //     }
    // }

    //fibanacci using recursion
    static int first = 0;
    static int second = 1;
    static void fibon(int n,int i){
        int temp;
        temp = first+second;
        if(i<=n){
            System.out.print(temp+" ");
            first = second;
            second = temp;
            fibon(n, ++i);
        }
    }
    public static void main(String[] args) {
        System.out.print(first +" " + second+ " ");
        fibon(10,1);
    }
    
}
