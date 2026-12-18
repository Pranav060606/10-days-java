package Day_9;
public class nodecount {
    static class Node{
        int data,height;
        Node left,right;
        Node(int data){
            this.data = data;
        }
    }
    static int Height(Node root){
        if(root==null){
            return 0;
        }
        return 1 + Math.max(Height(root.left),Height(root.right));
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        System.out.println(Height(root));
    }   
}