package DSAInterviewPrepTracker.week2;

/**
 * Reverse a Linked List
 */
public class ReverseALinkedList {

    public static ListNode reverseList(ListNode head) {

        ListNode tempNode = head;
        ListNode prev = null;
        ListNode temp = null;
        while (tempNode != null) {
            temp = tempNode.next;
            tempNode.next = prev;
            prev = tempNode;
            tempNode = temp;

        }

        return prev;
    }

    /**
     * my Code with little error in edge cases
     * @param head
     * @param n
     * @return
     */
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode fastPointer = head;
        ListNode slowPointer = head;
        ListNode prev = null;
        int counter = 0;

        if(n == 1 && head.next == null){
            return null;
        }

        while(counter < n && fastPointer != null){
            fastPointer = fastPointer.next;
            counter++;
        }

        while(fastPointer != null){
            fastPointer = fastPointer.next;
            prev = slowPointer;
            slowPointer = slowPointer.next;
        }

        if(fastPointer == null){
            prev.next = slowPointer.next;
            slowPointer = null;
        }
        return  head;
    }

    public static ListNode removeNthFromEndCoPilot(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head); // dummy node to handle edge cases
        ListNode fast = dummy;
        ListNode slow = dummy;

        // Move fast n+1 steps ahead to maintain gap
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }

        // Move both pointers until fast reaches end
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }

        // Remove the nth node from end
        slow.next = slow.next.next;

        return dummy.next;
    }


    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println(); // for newline after printing
    }

    public static ListNode buildList(int[] values) {
        if (values.length == 0) return null;
        ListNode head = new ListNode(values[0]);
        ListNode current = head;
        for (int i = 1; i < values.length; i++) {
            current.next = new ListNode(values[i]);
            current = current.next;
        }
        return head;
    }

    public static void main(String[] args) {

        ListNode head = new ListNode(42,
                new ListNode(17,
                        new ListNode(33,
                                new ListNode(5,
                                        new ListNode(99)))));

   //     ListNode reversedList = reverseList(head);

      //  printList(reversedList);

        ListNode head2 = new ListNode(1, new ListNode(2));

      //  ListNode newList =  removeNthFromEndCoPilot(head2,1);

        int[] input = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        ListNode head3 = buildList(input);

        ListNode newList3 = removeNthFromEndCoPilot(head3,5);

        printList(newList3);


    }


}
