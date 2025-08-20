package DAY2;

public class _160_intersection_point {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {

            this.val = val;
            this.next = null;
        }
    }

    static int countOfList(ListNode node) {
        int count = 0;
        ListNode head = node;
        while (head != null) {
            head = head.next;
            count++;
        }
        return count;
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

        ListNode n5 = new ListNode(5);
        n5.next = n2;

        ListNode headA = n1;
        ListNode headB = n5;

        int lengthA = countOfList(headA);
        int lengthB = countOfList(headB);

        System.out.println(lengthA);
        System.out.println(lengthB);

        while (lengthA > lengthB) {
            lengthA--;
            headA = headA.next;

        }

        while (lengthB > lengthA) {
            lengthB--;
            headB = headB.next;

        }


        while (headB != null && headA != null) {

            if (headB == headA) {

                break;

            }
            headA = headA.next;
            headB = headB.next;

        }
        
        System.out.println(headB.val);



    }

}
