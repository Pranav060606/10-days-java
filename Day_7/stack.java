//stack implementation using linkedlist  
package Day_7;
public class stack {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
        }
    }
        static Node top = null;
        static int count = 0;
        
        static void push(int x){
            Node n = new Node(x);
            n.next = top;
            top = n;
            count++;
        }
        static void pop(){
            if(top == null){
                System.out.println("Stack Empty");
                return;
            }
            System.out.println("Popped " + top.data);
            top = top.next;
            count--;
        }
        static void peek(){
            if(top == null){
                System.out.println("Stack Empty");
            }else{
                System.out.println("Top: "+top.data);
            }
        }
        static boolean isEmpty(){
            return top == null;
        }
        static int size(){
            return count;
        }
        static void display(){
            Node temp = top;
            while(temp!=null){
                System.out.println(temp.data);
                temp = temp.next;
            }
        }
        public static void main(String[] args) {
            push(10);
            push(20);
            push(30);
            display();
            pop();
            size();
            peek();
            display();
        }
}