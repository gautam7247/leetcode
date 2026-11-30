/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {

        if (head == null) {
            return null;
        }
        if (head.next == null) {
            return null;
        }
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null) {
            if (slow == null) {
                return null;
            }
            if (fast.next == null) {
                return null;
            }

            slow = slow.next;
            fast = fast.next.next;
            if (fast == null) {
                return null;
            }
            if (slow == fast) {
                break;
            }
        }
        ListNode  temp= head;
        while (temp!=slow) {
            slow = slow.next;
            temp=temp.next;
        }
        return slow;
        
    }
}
