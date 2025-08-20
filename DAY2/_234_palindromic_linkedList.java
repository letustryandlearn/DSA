package DAY2;

public class _234_palindromic_linkedList {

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
        ListNode n4 = new ListNode(1);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = null;

        ListNode head=n1;

        ListNode slow=head;
        ListNode fast=head;



        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

        }

        ListNode revList = reverse(slow);


        while (head != null && revList != null) {

            if (head.val != revList.val) {
                System.out.println("not a palindrom");
                break;
            }
            head = head.next;
            revList = revList.next;

        }
        System.out.println("palindrom");
     
    }

    static ListNode reverse(ListNode head) {

        ListNode prev = null;
        ListNode curNode = head;
        while (curNode != null) {
            ListNode nextNode = curNode.next;
            curNode.next = prev;
            prev = curNode;
            curNode = nextNode;
        }
        return prev;
    }

}
