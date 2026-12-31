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
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
        public TreeNode helper(List<Integer> nums,int lo,int high){
        if(lo>high) return null;
        int mid=(lo+high)/2;
        TreeNode root=new TreeNode(nums.get(mid));
        root.left=helper(nums,lo,mid-1);
        root.right=helper(nums,mid+1,high);
        return root;
    }
    public TreeNode sortedListToBST(ListNode head) {
  List<Integer> nums=new ArrayList<>();
  ListNode temp=head;
  int n=0;
  while(temp!=null){
    nums.add(temp.val);
    n++;
    temp=temp.next;
  }
     return   helper(nums,0,n-1);
        


    }
}