package Day_6;
public class linkedlistsum {
     static class main{
        int val;
        main next;
        main(int val){
            this.val = val;
        }
    }
    public static void main(String[] args) {
        // main head = build(1,2,3,4,5,6,7,8,9,10);
        // main curr = head;
        
        //count is used to get the no of iterations
        // main slow = head;
        // main fast = head;
        // int count = 0;
        // while(fast!= null && fast.next!=null){
        //     slow = slow.next;
        //     fast = fast.next.next;
        //     System.out.println("Middle element in the iteration "+(++count)+" is "+slow.val);
        // }

        //for reversing the linkedlist
        // main prev = null;  
        // while(curr != null){
        //     main next = curr.next;
        //     curr.next = prev;
        //     prev = curr;
        //     curr = next; 
        // }
        // head = prev;
        // display(head);
        // int sum = 0;
        // int even = 0;
        // int odd = 0;
        // int max = 0;
        // int min = curr.val;
        // while(curr!=null){
        //     sum = sum + curr.val;
        //     if(curr.val%2==0){
        //         even = even + curr.val;
        //     }
        //     else{
        //         odd = odd+ curr.val;
        //     }
        //     if(max<curr.val){
        //         max = curr.val;
        //     }
        //     if(min>curr.val){
        //         min = curr.val;
        //     }
        //     curr = curr.next;
        // }
        // System.out.println("Summation of Node elements is : "+sum);
        // System.out.println(even);
        // System.out.println(odd);
        // System.out.println("Max : "+max);
        // System.out.println("Min : "+min);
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