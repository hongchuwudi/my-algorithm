import java.util.ArrayList;
import java.util.List;

public class leetcode_0257 {
    public static void main(String[] args) {
        // 构建测试用例
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(5);
        
        Solution solution = new Solution();
        System.out.println("输入: [1,2,3,null,5]");
        System.out.println("输出: " + solution.binaryTreePaths(root));
    }
    
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) { val = x; }
    }
    
    // 提交代码
    static class Submission1 {
        public List<String> binaryTreePaths(TreeNode root) {
            List<String> result = new ArrayList<>();
            if (root != null) helper(root, "", result);
            return result;
        }
        
        private void helper(TreeNode node, String path, List<String> result) {
            if (node.left == null && node.right == null) {
                result.add(path + node.val);
                return;
            }
            if (node.left != null) helper(node.left, path + node.val + "->", result);
            if (node.right != null) helper(node.right, path + node.val + "->", result);
        }
    }
    
    // 解答
    static class Solution {
        public List<String> binaryTreePaths(TreeNode root) {
            List<String> result = new ArrayList<>();
            if (root != null) helper(root, "", result);
            return result;
        }
        
        private void helper(TreeNode node, String path, List<String> result) {
            // 到达叶子节点，添加路径
            if (node.left == null && node.right == null) {
                result.add(path + node.val);
                return;
            }
            
            // 递归左子树
            if (node.left != null) helper(node.left, path + node.val + "->", result);
            // 递归右子树
            if (node.right != null) helper(node.right, path + node.val + "->", result);
        }
    }
}