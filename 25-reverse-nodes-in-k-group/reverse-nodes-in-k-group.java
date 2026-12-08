/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {

    static ListNode findKthNode(ListNode temp, int k) {
        k -= 1;

        while (temp != null && k > 0) {
            k--;
            temp = temp.next;
        }

        return temp;
    }

    public ListNode reverseKGroup(ListNode head, int k) {

        ListNode prev = null;
        ListNode temp = head;

        while (temp != null) {

            ListNode kthNode = findKthNode(temp, k);

            // If remaining nodes are less than k
            if (kthNode == null) {
                if (prev != null) {
                    prev.next = temp;
                }
                break;
            }

            // Store the next group
            ListNode next = kthNode.next;

            // Disconnect current group
            kthNode.next = null;

            // Reverse current group
            reverse(temp);

            // First group
            if (prev == null) {
                head = kthNode;
            } else {
                prev.next = kthNode;
            }

            // Original first node becomes the tail
            prev = temp;

            // Move to next group
            temp = next;
        }

        return head;
    }

    public ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
}
