import java.util.ArrayList;
import java.util.List;

public class leetcode_0199 {
    public static class TreeNode {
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
    
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);
        root1.left.right = new TreeNode(5);
        root1.right.right = new TreeNode(4);
        System.out.println("输入: [1, 2, 3, null, 5, null, 4]");
        System.out.println("输出: " + solution.rightSideView(root1));
        System.out.println();
        
        // 测试用例2: 单个节点
        TreeNode root2 = new TreeNode(1);
        System.out.println("输入: [1]");
        System.out.println("输出: " + solution.rightSideView(root2));
        System.out.println();
        
        // 测试用例3: 空树
        TreeNode root3 = null;
        System.out.println("输入: []");
        System.out.println("输出: " + solution.rightSideView(root3));
    }
    
    // 提交代码
    static class Submission1 {
        public List<Integer> rightSideView(TreeNode root) {
            List<Integer> result = new ArrayList<>();
            dfs(root, 0, result);
            return result;
        }
        
        private void dfs(TreeNode node, int depth, List<Integer> result) {
            if (node == null) return;
            if (depth == result.size()) result.add(node.val);
            dfs(node.right, depth + 1, result);
            dfs(node.left, depth + 1, result);
        }
    }
    
    // 解答
    static class Solution {
        public List<Integer> rightSideView(TreeNode root) {
            List<Integer> result = new ArrayList<>();
            dfs(root, 0, result);
            return result;
        }
        
        private void dfs(TreeNode node, int depth, List<Integer> result) {
            if (node == null) return;
            
            // 如果当前深度等于结果列表的大小，说明是该层的第一个节点（从右边看）
            if (depth == result.size()) result.add(node.val);
            
            // 先遍历右子树，再遍历左子树
            dfs(node.right, depth + 1, result);
            dfs(node.left, depth + 1, result);
        }
    }
}