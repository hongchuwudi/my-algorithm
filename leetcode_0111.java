import java.util.*;

public class leetcode_0111 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        TreeNode root = createTree(new Integer[]{3,9,20,null,null,15,7});
        System.out.println(solution.minDepth(root));
    }
    private static TreeNode createTree(Integer[] values) {
        if (values == null || values.length == 0) return null;
        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int i = 1;
        while (!queue.isEmpty() && i < values.length) {
            TreeNode current = queue.poll();
            if (values[i] != null) {
                current.left = new TreeNode(values[i]);
                queue.offer(current.left);
            }
            i++;
            if (i < values.length && values[i] != null) {
                current.right = new TreeNode(values[i]);
                queue.offer(current.right);
            }
            i++;
        }
        return root;
    }
}

class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) { this.val = val; }
}

class Solution {
    public int minDepth(TreeNode root) {
        if (root == null) return 0;
        if (root.left == null && root.right == null) return 1;
        int minDepth = Integer.MAX_VALUE;
        if (root.left != null) minDepth = Math.min(minDepth, minDepth(root.left));
        if (root.right != null) minDepth = Math.min(minDepth, minDepth(root.right));
        return minDepth + 1;
    }
}

class Submission1 {
    public int minDepth(TreeNode root) {
        if (root == null) return 0;
        if (root.left == null && root.right == null) return 1;
        int minDepth = Integer.MAX_VALUE;
        if (root.left != null) minDepth = Math.min(minDepth, minDepth(root.left));
        if (root.right != null) minDepth = Math.min(minDepth, minDepth(root.right));
        return minDepth + 1;
    }
}
