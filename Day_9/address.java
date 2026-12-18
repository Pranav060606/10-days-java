package Day_9;
public class address {
    void xyz(){
        System.out.println("Address of the object is "+this);
    }
    public static void main(String[] args) {
        address a1 = new address();
        a1.xyz();
        address a2 = new address();
        a2.xyz();
        address a3 = new address();
        a3.xyz();
    }
    
}
