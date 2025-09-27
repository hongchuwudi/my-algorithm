import java.util.*;

public class leetcode_0098 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        TreeNode root1 = createTree(new Integer[]{2, 1, 3});
        System.out.println("Test 1: [2, 1, 3]");
        System.out.println(solution.isValidBST(root1));
        
        // 测试用例2: 无效的BST
        TreeNode root2 = createTree(new Integer[]{5, 1, 4, null, null, 3, 6});
        System.out.println("Test 2: [5, 1, 4, null, null, 3, 6]");
        System.out.println(solution.isValidBST(root2));
        
        // 测试用例3: 单个节点
        TreeNode root3 = new TreeNode(1);
        System.out.println("Test 3: [1]");
        System.out.println(solution.isValidBST(root3));
        
        // 测试用例4: 空树
        TreeNode root4 = null;
        System.out.println("Test 4: []");
        System.out.println(solution.isValidBST(root4));
        
        // 测试用例5: 右子树
        TreeNode root5 = createTree(new Integer[]{10, 5, 15, null, null, 6, 20});
        System.out.println("Test 5: [10, 5, 15, null, null, 6, 20]");
        System.out.println(solution.isValidBST(root5));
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
    public boolean isValidBST(TreeNode root) {
        return isValidBST(root, null, null);
    }
    
    private boolean isValidBST(TreeNode node, Integer min, Integer max) {
        if (node == null) {
            return true;
        }
        // 检查当前节点的值是否在允许的范围内
        if ((min != null && node.val <= min) || (max != null && node.val >= max)) {
            return false;
        }
        // 递归检查左子树和右子树
        return isValidBST(node.left, min, node.val) && isValidBST(node.right, node.val, max);
    }
}

// 提交答案
class Submission1 {
    public boolean isValidBST(TreeNode root) {
        return isValidBST(root, null, null);
    }
    
    private boolean isValidBST(TreeNode node, Integer min, Integer max) {
        if (node == null) {
            return true;
        }
        if ((min != null && node.val <= min) || (max != null && node.val >= max)) {
            return false;
        }
        return isValidBST(node.left, min, node.val) && isValidBST(node.right, node.val, max);
    }
}