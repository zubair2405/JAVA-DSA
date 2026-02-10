class ListNode {
    int val;
    ListNode next;
    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}

public class RemoveLoopInLinkedList {

    // Function to detect and remove loop
    public void removeLoop(ListNode head) {
        if (head == null || head.next == null) return;

        ListNode slow = head;
        ListNode fast = head;

        // Step 1: Detect loop
        boolean loopExists = false;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                loopExists = true;
                break;
            }
        }

        // Step 2: If loop exists, find start of loop
        if (loopExists) {
            slow = head;
            if (slow == fast) {
                // Special case: loop starts at head
                while (fast.next != slow) {
                    fast = fast.next;
                }
            } else {
                while (slow.next != fast.next) {
                    slow = slow.next;
                    fast = fast.next;
                }
            }
            // Step 3: Remove loop
            fast.next = null;
        }
    }

    // Helper method to print linked list
    public void printList(ListNode head) {
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        RemoveLoopInLinkedList listOps = new RemoveLoopInLinkedList();

        // Creating a list with loop
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        // Creating a loop (last node points to node 3)
        head.next.next.next.next.next = head.next.next;
        // Remove loop
        listOps.removeLoop(head);

        // Print list after loop removal
        listOps.printList(head);
    }
}