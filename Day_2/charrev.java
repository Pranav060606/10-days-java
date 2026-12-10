package Day_2;
public class charrev {
    public static void main(String[] args){
    char[] ch = "hello".toCharArray();
    int l = 0;
    int r = ch.length -1;
    while(l < r){
        char temp = ch[l];
        ch[l++] = ch[r];
        ch[r--] = temp;
    }
    System.out.println(new String(ch));
}
}
