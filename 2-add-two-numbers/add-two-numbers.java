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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
       ListNode temp1=l1;
       ListNode temp2=l2;
       ListNode head=new ListNode(0);
       ListNode temp3=head;
       int carry=0;
       if(temp1==null && temp2==null){
           return null;
       }
        if(temp1==null){
            temp3.next=temp2;
            return temp3.next;
       }
        if(temp2==null){
            temp3.next=temp2;
           return temp3.next;
       }
       while(temp1!=null || temp2!=null || carry!=0){
        int sum=carry;
        if(temp1!=null){
            sum+=temp1.val;
            temp1=temp1.next;
        }
        if(temp2!=null){
            sum+=temp2.val;
            temp2=temp2.next;
        }
        carry=sum/10;

        ListNode t=new ListNode(sum%10);
        temp3.next=t;
        temp3=t;
  
        
       } 

       return head.next;
    }
}