package Day_5;
public class constructor {
    String name;
    int age;
    String branch;
    constructor(String NAME, int Age, String BRANCH){
        name=NAME;
        age = Age;
        branch = BRANCH;
        System.out.print(name+"\n"+age+"\n"+branch);
    }
    public static void main(String[] args) {
        constructor c1 = new constructor("KD", 20, "CS"); 
    }
    
}
