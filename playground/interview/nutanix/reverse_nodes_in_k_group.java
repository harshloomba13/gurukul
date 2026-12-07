/*
Reverse Nodes in k-Group

Problem: Given a linked list, reverse the nodes of the list k at a time and return
the modified list. If the number of nodes is not a multiple of k, leave the
remaining nodes as is.

Example:
Input:  1 -> 2 -> 3 -> 4 -> 5 -> 6, k = 2
Output: 2 -> 1 -> 4 -> 3 -> 6 -> 5

Key Logic:
- Find the start and end of each group of k nodes
- Reverse the group
- Connect groups properly
- If remaining nodes < k, leave them as-is

Time Complexity: O(N) — each node visited once
*/

class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }
}

public class ReverseNodesInKGroup {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        // Tail of the previous reversed group. Starts in front of 1.
        ListNode tail = dummy;

        while (true) {
            // Save the node that will be this group's head AFTER reversal,
            // before any next pointers change.
            // k=3, list 1->2->3->4->5->6: first save is 3, second save is 6.
            ListNode newHead = tail;
            for (int i = 0; i < k && newHead != null; i++) {
                newHead = newHead.next;
            }
            if (newHead == null) {
                break;
            }
            ListNode after = newHead.next;

            ListNode prev = null;
            ListNode current = tail.next;
            while (current != after) {
                ListNode temp = current.next;
                current.next = prev;
                prev = current;
                current = temp;
            }

            // Old head is now the tail of this group (1, then later 4).
            ListNode oldHead = tail.next;
            // Join: previous tail -> this group's new head.
            // First join: dummy -> 3. Second join: 1 -> 6.
            tail.next = newHead;
            oldHead.next = after;
            // This group's tail is the previous tail for the next round.
            tail = oldHead;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        System.out.println(toString(new ReverseNodesInKGroup().reverseKGroup(list(1, 2, 3, 4, 5, 6), 3)));
    }

    private static ListNode list(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int value : values) {
            current.next = new ListNode(value);
            current = current.next;
        }
        return dummy.next;
    }

    private static String toString(ListNode head) {
        StringBuilder out = new StringBuilder();
        while (head != null) {
            if (out.length() > 0) {
                out.append(" -> ");
            }
            out.append(head.val);
            head = head.next;
        }
        return out.toString();
    }
}
