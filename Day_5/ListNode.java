package Day_5;
class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }
}

class Solution {
    public ListNode rotateLinkedListLeft(ListNode head, int k) {
        if (head == null || head.next == null || k <= 0) {
            return head;
        }

        java.util.ArrayList<Integer> list = new java.util.ArrayList<>();
        ListNode curr = head;
        while (curr != null) {
            list.add(curr.val);
            curr = curr.next;
        }

        java.util.Collections.rotate(list, -k);

        curr = head;
        for (int val : list) {
            curr.val = val;
            curr = curr.next;
        }

        return head;
    }

    public static void main(String[] args) {
        int[] values = {10, 20, 30, 40, 50};
        int k = 2;

        ListNode head = new ListNode(values[0]);
        ListNode curr = head;
        for (int i = 1; i < values.length; i++) {
            curr.next = new ListNode(values[i]);
            curr = curr.next;
        }

        Solution sol = new Solution();
        head = sol.rotateLinkedListLeft(head, k);

        curr = head;
        while (curr != null) {
            System.out.print(curr.val + " ");
            curr = curr.next;
        }
        System.out.println();
    }
}