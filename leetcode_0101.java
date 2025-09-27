import java.util.*;

public class leetcode_0101 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 对称二叉树
        TreeNode root1 = createTree(new Integer[]{1, 2, 2, 3, 4, 4, 3});
        System.out.println("Test 1: [1, 2, 2, 3, 4, 4, 3]");
        System.out.println(solution.isSymmetric(root1));
        
        // 测试用例2: 不对称二叉树
        TreeNode root2 = createTree(new Integer[]{1, 2, 2, null, 3, null, 3});
        System.out.println("Test 2: [1, 2, 2, null, 3, null, 3]");
        System.out.println(solution.isSymmetric(root2));
        
        // 测试用例3: 单个节点
        TreeNode root3 = new TreeNode(1);
        System.out.println("Test 3: [1]");
        System.out.println(solution.isSymmetric(root3));
        
        // 测试用例4: 空树
        TreeNode root4 = null;
        System.out.println("Test 4: []");
        System.out.println(solution.isSymmetric(root4));
        
        // 测试用例5: 只有左子树
        TreeNode root5 = createTree(new Integer[]{1, 2, null, 3});
        System.out.println("Test 5: [1, 2, null, 3]");
        System.out.println(solution.isSymmetric(root5));
    }
    
    private static TreeNode createTree(Integer[] values) {
        if (values == null || values.length == 0) {
            return null;
        }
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
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }
        return isMirror(root.left, root.right);
    }
    
    private boolean isMirror(TreeNode left, TreeNode right) {
        if (left == null && right == null) {
            return true;
        }
        if (left == null || right == null) {
            return false;
        }
        return (left.val == right.val) && isMirror(left.left, right.right) && isMirror(left.right, right.left);
    }
}

class Submission1 {
    public boolean isSymmetric(TreeNode root) {
        if (root == null) return true;
        return isMirror(root.left, root.right);
    }
    
    private boolean isMirror(TreeNode left, TreeNode right) {
        if (left == null && right == null) return true;
        if (left == null || right == null) return false;
        return (left.val == right.val) && isMirror(left.left, right.right) && isMirror(left.right, right.left);
    }
}
