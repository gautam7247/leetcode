/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
     ListNode temp1=headA;
     ListNode temp2=headB;
     int lengthA=0;
     int lengthB=0;
     while(temp1!=null){
        temp1=temp1.next;
        lengthA++;
     }   
    while(temp2!=null){
        temp2=temp2.next;
        lengthB++;
     } 
     temp1=headA;
     temp2=headB;
     if(lengthA>lengthB){
        int step1=lengthA-lengthB;
        for(int i=1;i<=step1;i++){
            temp1=temp1.next;
        }
     }
     else{
        int step2=lengthB-lengthA;
         for(int i=1;i<=step2;i++){
            temp2=temp2.next;
        }       
     }
     while(temp1!=temp2){
        temp1=temp1.next;
        temp2=temp2.next;
     }
     return temp1;
    }
}