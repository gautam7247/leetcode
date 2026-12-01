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
    public ListNode reverseBetween(ListNode head, int left, int right) {

        if(head == null || left == right){
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode temp = dummy;
        ListNode prev = temp;

        for(int i = 1; i < left; i++){
            prev = prev.next;
        }

        ListNode curr = prev.next;
        ListNode Next = null;
        ListNode prev1 = null;

        for(int i = 1; i <= right-left+1; i++){

            Next = curr.next;
            curr.next = prev1;
            prev1 = curr;
            curr = Next;
        }

        // Connect reversed list
        prev.next.next = curr;
        prev.next = prev1;

        return dummy.next;
    }
}