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
    public boolean hasCycle(ListNode head) {
        if(head==null){
            return false;
        }
        if(head.next==null){
            return false;
        }
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null){
            if(slow==null ){
                return false;
            }
            if(fast.next==null){
                return false;
            }

            slow=slow.next;
            fast=fast.next.next;
        if(fast==null){
                return false;
            }
            if(slow==fast){
                return true;
            }
        }
        return false;
    }
}