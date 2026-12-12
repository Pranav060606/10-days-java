package Day_4;

public class ascii {
    public static void main(String[] args) {
        for(int i = 0; i<26;i++){
            System.out.print((char)(i+65) + " ");
        }
        System.out.println();
        for(int i = 0; i<26;i++){
            System.out.print((char)(i+97) + " ");
        }
        System.out.println();
        for(int i = 25; i>=0;i--){
            System.out.print((char)(i+97) + " ");
        }
        System.out.println();
        for(int i = 25; i>=0;i--){
            System.out.print((char)(i+65) + " ");
        }
    }
    
}
