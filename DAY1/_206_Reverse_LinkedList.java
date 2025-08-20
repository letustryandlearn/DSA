package DAY1;
public class _206_Reverse_LinkedList {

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
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = null;

        ListNode head = n1;
        
        ListNode preNode = null;
        ListNode currNode = head;

        while (currNode != null) {
            ListNode nextNode = currNode.next;
            currNode.next = preNode;
            preNode = currNode;
            currNode = nextNode;
        }
        head = preNode;
        while (head != null) {
            System.out.println(head.val);
            head = head.next;
        }
    }
    
}
