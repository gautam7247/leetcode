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

    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null || k==0){
            return head;
        }
         int size=1;
         ListNode temp=head;
         while(temp.next!=null){
            size++;
            temp=temp.next;
         }
         k=k%size;
         if(k==0){
            return head;
         }
         temp.next=head;

         int newsize=size-k;
         ListNode newtail=head;
         for(int i=1;i<newsize;i++){
          newtail=newtail.next;

         }
         ListNode newhead=newtail.next;
         newtail.next=null;
        return newhead;
         
    }
}