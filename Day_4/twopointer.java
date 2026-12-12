package Day_4;

import java.util.Arrays;

public class twopointer {
    public static void main(String[] args) {
        String s = "hello";
        char[] ch = s.toCharArray();
        int i = 0, j=s.length() -1;
            while(i<j){
                char temp = ch[j];
                ch[j] = ch[i];
                ch[i] = temp;
                i++;
                j--;
            }
            System.out.println(Arrays.toString(ch));
            System.out.println(String.valueOf(ch));
            }
        }
