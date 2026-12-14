package Day_5;
public class Noode {
    public static void main(String[] args) {
        node n1 = new node(10);
        node n2 = new node(50);
        node n3 = new node(30);
        node n4 = new node(20);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        System.out.print(n1.data+"---> "+n2.data+"---> "+n3.data+"---> "+n4.data+"---> "+n4.next);
    }
    
}
