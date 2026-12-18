package Day_9;
public class maxval {
     static class Node{
        int data,height;
        Node left,right;
        Node(int data){
            this.data = data;
        }
    }
    static int temp = 0;
    static int maxvalue(Node root){
        if(root == null){
            return 0;
        }
        if(root.data > temp){
            temp = root.data;
        }
            if(maxvalue(root.left) > temp){
                temp = maxvalue(root.left);
            }
            if(maxvalue(root.right) > temp){
                temp = maxvalue(root.right);
        }
        return temp;
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(10);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(9);
        System.out.println(maxvalue(root));
    }   
}
