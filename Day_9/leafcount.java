package Day_9;
public class leafcount {
    static class Node{
        int data,count = 0;
        Node left,right;
        Node(int data){
            this.data = data;
        }
    }
    static int countleaf(Node root){
        if(root==null){
            return 0;
        }
        if(root.left == null || root.right == null){
            return 1;
        }
        return countleaf(root.left)+countleaf(root.right);
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        System.out.println(countleaf(root));
    }
}
