package Day_9;
public class add {
    static class Node{
        int data;
        Node left,right;
        Node(int data){
            this.data = data;
        }
    }
    void walk(Node n){
        if(n == null){
            return;
        }
        walk(n.left);
        System.out.print(n.data + " ");
        walk(n.right);
    }
    void adds(Node root,int val){
        if (root == null) {
            return;
        }
        if (root.left == null) {
            root.left = new Node(val);
        } else if (root.right == null) {
            root.right = new Node(val);
        } else {
            adds(root.left, val);
        }
    }
    public static void main(String[] args) {
        add a = new add();
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        a.adds(root, 2);
        a.adds(root.left, 21);
        a.walk(root);

    }
}
