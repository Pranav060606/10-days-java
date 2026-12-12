package Day_4;
import java.util.*;
public class pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // for(int i = 0; i< n;i++){
        //     for(int j = 0; j<n; j++){
        //         System.out.print((char)(j+65) + " ");
        //     }
        //     System.out.println();
        // }
        // for(int i = 0; i< n;i++){
        //     for(int j = 0; j<n; j++){
        //         System.out.print((char)(j+97) + " ");
        //     }
        //     System.out.println();
        // }
        // for(int i = 0; i< n;i++){
        //     for(int j = 0; j<n; j++){
        //         System.out.print((char)(i+97) + " ");
        //     }
        //     System.out.println();
        // }
        // for(int i = 0; i< n;i++){
        //     for(int j = 0; j<n; j++){
        //         System.out.print((char)(i+65) + " ");
        //     }
        //     System.out.println();
        // }
        // for(int i = 1; i<=n;i++){
        //     for(int j = 1; j<=n; j++){
        //         System.out.print(i + " ");
        //     }
        //     System.out.println();
        // }

        // String s = sc.nextLine();
        // char[] ch = s.toCharArray();
        // for(int i = 0;i<ch.length;i++){
        //     for(int j = 0; j<ch.length;j++){
        //         System.out.print(ch[j] + " ");
        //     }
        //     System.out.println();
        // }

        for(int i = n; i>0;i--){
            for(int j = i;j>0;j--){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
