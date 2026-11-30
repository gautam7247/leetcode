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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode temp1=list1;
        ListNode temp2=list2;
        if(temp1==null && temp2==null){
            return null;
        }
        if(temp1==null && temp2!=null){
            return temp2;
        }
                if(temp2==null && temp1!=null){
            return temp1;
        }
         ListNode temp3;
        if(temp1.val<temp2.val){
        temp3=temp1;
         temp1=temp1.next;

        }
        else{
         temp3=temp2;
         temp2=temp2.next;
        }
        ListNode head=temp3;
        while(temp1!=null &&  temp2!=null){
            if(temp1.val<temp2.val){
               head.next=temp1;
            temp1=temp1.next;
            }
            else{
            head.next=temp2;
            temp2=temp2.next;  
            }
            head=head.next;

        }
        if(temp1!=null){
            head.next=temp1;
        }
        if(temp2!=null){
            head.next=temp2;
        }
        return temp3;
    }
}