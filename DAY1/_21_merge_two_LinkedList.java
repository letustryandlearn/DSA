package DAY1;

public class _21_merge_two_LinkedList {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {

            this.val = val;
            this.next = null;
        }
    }

    public static void main(String[] args) {

        ListNode n1 = new ListNode(1);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(3);
        ListNode n4 = new ListNode(4);
        ListNode n7 = new ListNode(7);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n7;
        n7.next = null;

        ListNode n5 = new ListNode(5);
        ListNode n6 = new ListNode(6);

        n5.next = n6;
        n6.next = null;

        ListNode head1 = n1;
        ListNode head2 = n5;

        ListNode l1 = head1;
        ListNode l2 = head2;

        ListNode newList = new ListNode(0);

        ListNode resultHead = newList;

        while (l1 != null && l2 != null) {

            if (l1.val <= l2.val) {
                newList.next = l1;
                l1 = l1.next;

            } else {
                newList.next = l2;
                l2 = l2.next;
            }
            newList = newList.next;

        }

        if (l1 != null) {
            newList.next = l1;
        } else if (l2 != null) {
            newList.next = l2;
        }

        ListNode head = resultHead.next;

        while (head != null) {
            System.out.println(head.val);
            head = head.next;
        }

    }

}
