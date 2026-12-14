package Day_5;
public class linkedlist {
    static class main{
        int val;
        main next;
        main(int val){
            this.val = val;
        }
    }
    public static void main(String[] args) {
        main head = build(10,20,30);
        display(head);
    }
    static main build(int... values){
        main head = null, tail  = null;
        for(int value : values){
            main node = new main(value);
            if(head == null){
                head = node;
            }
            else{
                tail.next = node;
            }
            tail = node;
        }
        return head;
    }
    static void display(main head){
        if(head == null){
            System.out.println("empty");
            return;
        }
        main cur = head;
        do{
            System.out.print(cur.val+ " ");
            cur = cur.next;
        }while(cur!=null);
        System.out.println();
    }  
}