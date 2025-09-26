import java.util.*;

public class leetcode_0094 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        TreeNode root1 = createTree(new Integer[]{1, null, 2, 3});
        System.out.println("Test 1: [1, null, 2, 3]");
        System.out.println(solution.inorderTraversal(root1));
        
        // 测试用例2: 空树
        TreeNode root2 = null;
        System.out.println("Test 2: []");
        System.out.println(solution.inorderTraversal(root2));
        
        // 测试用例3: 单个节点
        TreeNode root3 = new TreeNode(1);
        System.out.println("Test 3: [1]");
        System.out.println(solution.inorderTraversal(root3));
        
        // 测试用例4: 左子树
        TreeNode root4 = createTree(new Integer[]{2, 1, 3});
        System.out.println("Test 4: [2, 1, 3]");
        System.out.println(solution.inorderTraversal(root4));
        
        // 测试用例5: 右子树
        TreeNode root5 = createTree(new Integer[]{1, 2, 3, 4, 5, null, 6});
        System.out.println("Test 5: [1, 2, 3, 4, 5, null, 6]");
        System.out.println(solution.inorderTraversal(root5));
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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }
    
    private void inorder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        inorder(node.left, result);
        result.add(node.val);
        inorder(node.right, result);
    }
}

// 提交答案
class Submission1 {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorder(root, result);
        return result;
    }
    
    private void inorder(TreeNode node, List<Integer> result) {
        if (node == null) {
            return;
        }
        inorder(node.left, result);
        result.add(node.val);
        inorder(node.right, result);
    }
}