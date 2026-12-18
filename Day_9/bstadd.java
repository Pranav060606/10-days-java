package Day_9;
public class bstadd {
    static class Node{
        int data;
        Node left,right;
        Node(int data){
            this.data = data;
        }
    }
    static void walk(Node n){
        if(n == null){
            return;
        }
        walk(n.left);
        System.out.print(n.data + " ");
        walk(n.right);
    }
    static void BSTadd(Node root,int val){
        if(root!=null){
            if(root.left == null){
                if(val<root.data){
                    root.left = new Node(val);
                }
            }
            if(root.right==null){
                if(val>root.data){
                    root.right = new Node(val);
                }
            }
        }
    }
    boolean search(Node root,int target){
        if(root!=null){
            if (target == root.data) {
                return true;
            }
            if(target<root.data){
                return search(root.left, target);
            }
            else if(target>root.data){
                return search(root.right, target);
            }else{
                return false;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Node root = new Node(10);
        BSTadd(root,5);
        BSTadd(root, 15);
        BSTadd(root.right, 17);
        BSTadd(root.right, 13);
        BSTadd(root.left, 8);
        walk(root);
    }
}