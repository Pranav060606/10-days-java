package Day_8;
public class example {
    // even numbers in a range from 1 to n
    // static int start = 1;
    // static void evenrange(int n){
    // if(start<=n){
    // if(start%2 == 0){
    // System.out.print(start + " ");
    // }
    // start++;
    // evenrange(n);
    // }
    // }
    // public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter the even range: ");
    // int num = sc.nextInt();
    // evenrange(num);
    // }

    // odd numbers in a range from 1 to n
    // static int start = 1;
    // static void oddrange(int n){
    // if(start<=n){
    // if(start%2 != 0){
    // System.out.print(start + " ");
    // }
    // start++;
    // oddrange(n);
    // }
    // }
    // public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter the odd range: ");
    // int num = sc.nextInt();
    // oddrange(num);
    // }

    // odd range from n to 1
    // static int start = 1;
    // static void oddrange(int n){
    // if(n>=1){
    // if(n%2 != 0){
    // System.out.print(n + " ");
    // }
    // n--;
    // oddrange(n);
    // }
    // }
    // public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter the odd range: ");
    // int num = sc.nextInt();
    // oddrange(num);
    // }

    // even range from n to 1
    // static int start = 1;
    // static void evenrange(int n){
    // if(n>=start){
    // if(n%2 == 0){
    // System.out.print(n + " ");
    // }
    // n--;
    // evenrange(n);
    // }
    // }
    // public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter the odd range: ");
    // int num = sc.nextInt();
    // evenrange(num);
    // }

    // multiplication table of n
    // static int start = 1;
    // static void multi(int n, int x){
    // if(start<=x){
    // System.out.println(n + " x " + start + " = "+(n*start));
    // start++;
    // multi(n,x);
    // }
    // }
    // public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter the Number: ");
    // int num = sc.nextInt();
    // int nums = sc.nextInt();
    // multi(num,nums);
    // sc.close();

    // }

    // reverse multiplication table
    // static int start = 1;
    // static void multi(int n, int x){
    // if(x>=start){
    // System.out.println(n + " x " + x + " = "+(n*x));
    // x--;
    // multi(n,x);
    // }
    // }
    // public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter the Number: ");
    // int num = sc.nextInt();
    // int nums = sc.nextInt();
    // multi(num,nums);
    // sc.close();
    // }

    // reverse using recursion
    // static void print(int[] a,int i){
    // if(i<0){
    // return;
    // }
    // System.out.print(a[i]+ " ");
    // print(a,i-1);
    // }
    // public static void main(String[] args) {
    // int[] a = {4,3,7,9};
    // print(a, a.length -1);
    // }

    // linear search using recursion
    static int start = 0;
    static int linear(int[] a, int limit, int target) {
        if (start > limit) {
            return -1;
        }
        if (a[start] == target) {
            return start;
        }
        start++;
        return linear(a, limit, target);
    }
    public static void main(String[] args) {
        int[] a = { 9, 2, 7, 3 };
        int b = 2;
        System.out.println(linear(a, a.length-1, b));
    }
}