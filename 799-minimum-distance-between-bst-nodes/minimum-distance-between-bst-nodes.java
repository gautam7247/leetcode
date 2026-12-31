class Solution {
    static TreeNode prev;
    static int min_diff;

    public int minDiffInBST(TreeNode root) {

        prev = null;
        min_diff = Integer.MAX_VALUE;

        inorder(root);

        return min_diff;
    }

    public void inorder(TreeNode root) {

        if (root == null) return;

        inorder(root.left);

        if (prev != null) {
            min_diff = Math.min(min_diff, root.val - prev.val);
        }

        prev = root;

        inorder(root.right);
    }
}