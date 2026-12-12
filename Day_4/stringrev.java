package Day_4;
public class stringrev {
    public static void main(String[] args) {
        String s = "hello";
        String res = "";
        for(int i = s.length() - 1; i>=0; i--){
            res += s.charAt(i);
        }
        System.out.println(res);
    }
    
}
