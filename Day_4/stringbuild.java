package Day_4;
public class stringbuild {
    public static void main(String[] args) {
        StringBuilder a = new StringBuilder("DrDoom");
        a.append(" i am goober");
        a.insert(0, "me is ");
        System.out.println(a);

        System.out.println(a.delete(0, 5));
        System.out.println(a.deleteCharAt(9));
        System.out.println(a.replace(0, 3, "meow"));
        System.out.println(a.capacity());
        System.out.println(a.toString());
        System.out.println(a.length());


        
    }
    
}
