package Day_8;
public class tree {
    static class node{
        int data;
        node left,right;
        int height;
        node(int data){
            this.data = data;
        }
    }

    // inorder tree
    // static void inorder(node head){
    //     if(head == null){
    //         return;
    //     }
    //     inorder(head.left);
    //     System.out.print(head.data+ " ");
    //     inorder(head.right);
    // }
    // public static void main(String[] args) {
    //     node root = new node(1);
    //     root.left = new node(2);
    //     root.right = new node(3);
    //     root.left.left = new node(4);
    //     root.left.right = new node(5);
    //     root.right.left = new node(6);
    //     root.right.right = new node(7);
    //     inorder(root);

    // preorder tree
    // static void preorder(node head){
    //     if(head == null){
    //         return;
    //     }
    //     System.out.print(head.data+ " ");
    //     preorder(head.left);
    //     preorder(head.right);
    // }
    // public static void main(String[] args) {
    //     node root = new node(1);
    //     root.left = new node(2);
    //     root.right = new node(3);
    //     root.left.left = new node(4);
    //     root.left.right = new node(5);
    //     root.right.left = new node(6);
    //     root.right.right = new node(7);
    //     preorder(root);
    // }
    
    //postorder tree
    static void postorder(node head){
        if(head == null){
            return;
        }
        postorder(head.left);
        postorder(head.right);
        System.out.print(head.data+ " ");
    }
    static void levelorder(node root){
        if(root!=null){
            root.height++;
            if(root.left!=null || root.right!=null){
                root.height++;
            }
        }
    }
    public static void main(String[] args) {
        node root = new node(1);
        root.left = new node(2);
        root.right = new node(3);
        root.left.left = new node(4);
        root.left.right = new node(5);
        root.right.left = new node(6);
        root.right.right = new node(7);
        postorder(root);
        levelorder(root);
    } 
}