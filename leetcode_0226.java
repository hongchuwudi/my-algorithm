public class leetcode_0226 {
    public static void main(String[] args) {
        // 构建测试用例
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(9);
        
        Solution solution = new Solution();
        TreeNode result = solution.invertTree(root);
        
        // 打印结果（层序遍历）
        printTree(result);
    }
    
    static void printTree(TreeNode root) {
        if (root == null) return;
        System.out.print(root.val + " ");
        printTree(root.left);
        printTree(root.right);
    }
    
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) { val = x; }
    }
    
    // 提交代码
    static class Submission1 {
        public TreeNode invertTree(TreeNode root) {
            if (root == null) return null;
            TreeNode temp = root.left;
            root.left = invertTree(root.right);
            root.right = invertTree(temp);
            return root;
        }
    }
    
    // 解答
    static class Solution {
        public TreeNode invertTree(TreeNode root) {
            if (root == null) return null;
            
            // 交换左右子树
            TreeNode temp = root.left;
            root.left = invertTree(root.right);
            root.right = invertTree(temp);
            
            return root;
        }
    }
}