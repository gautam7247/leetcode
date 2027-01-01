
class Solution {
public List<Integer> mix(List<Integer> arr, List<Integer> brr) {
    List<Integer> ans = new ArrayList<>();

    int i = 0, j = 0;

    while (i < arr.size() && j < brr.size()) {

        if (arr.get(i) <= brr.get(j)) {
            ans.add(arr.get(i));
            i++;
        } else {
            ans.add(brr.get(j));
            j++;
        }
    }

    while (i < arr.size()) {
        ans.add(arr.get(i));
        i++;
    }

    while (j < brr.size()) {
        ans.add(brr.get(j));
        j++;
    }

    return ans;
}
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        TreeNode curr = root1;
        List<Integer> arr = new ArrayList<>();
        while (curr != null) {
            if (curr.left != null) {//find pred
                TreeNode pred = curr.left;
                while (pred.right != null && pred.right != curr) {
                    pred = pred.right;
                }
                if (pred.right == null) {
                    pred.right = curr;
                    curr = curr.left;
                }
                if (pred.right == curr) {
                    pred.right = null;
                    arr.add(curr.val);
                    curr = curr.right;
                }

            } else {
                arr.add(curr.val);
                curr = curr.right;
            }
        }
         curr = root2;
        List<Integer> brr = new ArrayList<>();
        while (curr != null) {
            if (curr.left != null) {//find pred
                TreeNode pred = curr.left;
                while (pred.right != null && pred.right != curr) {
                    pred = pred.right;
                }
                if (pred.right == null) {
                    pred.right = curr;
                    curr = curr.left;
                }
                if (pred.right == curr) {
                    pred.right = null;
                    brr.add(curr.val);
                    curr = curr.right;
                }

            } else {
                brr.add(curr.val);
                curr = curr.right;
            }
        }
        return mix(arr,brr);
    }
}