package Day_4;
import java.util.*;
public class string {
    public static void main(String[] args) {
        String s1 = new String("Java");
        StringBuffer s2 = new StringBuffer("Python");
        StringBuilder s3 = new StringBuilder("SQL");
        System.out.println("S1 : "+s1);
        System.out.println("S2 : "+s2);
        System.out.println("S3 : "+s3);

        s1 = s1.concat(" Program");
        System.out.println(s1);

        // using delimiter
        String a = String.join("^", "HI", "HI", "HI");
        System.out.println(a);

        //using valueOf
        int num = 123;
        String b = String.valueOf(num);
        System.out.println(b);

        //using repeat
        String c = "meow";
        System.out.println(c.repeat(10));

        //using toCharArray
        c.toCharArray();
        System.out.println(c.charAt(2));

        //using isBlank
        String d ="";
        System.out.println(c.isBlank());
        System.out.println(d.isBlank());

        //using isempty
        System.out.println(" ".isEmpty());

        //using split
        String s = "Hello good morning we are ready to take off";
        String[] str = s.split(" ");
        char[] ch = s.toCharArray();
        System.out.println(Arrays.toString(str));
        System.out.println(Arrays.toString(ch));

        //using replaceall
        String e = "a1k2a3s4h5";
        System.out.println(e.replaceAll("[0-9]", " "));

        //using replace
        String f = "Hello";
        System.out.println(f.replace("l", "r"));

        //using strip
        String g = " Patapim ";
        System.out.println(g.strip());

        //using trim
        String h = "                 Tralalelo              ";
        System.out.println(h.trim());
        
        //ignorecase
        String i = "HELLO";
        String j = "hello";
        System.out.println(i.equalsIgnoreCase(j));

        // substring
        String sub = i.substring(0,2);
        System.out.println(sub);

        //compareto
        System.out.println(i.compareTo(j));

        //starts and ends with
        System.out.println(i.startsWith("Y"));
        System.out.println(i.endsWith("O"));
    }
    
}
