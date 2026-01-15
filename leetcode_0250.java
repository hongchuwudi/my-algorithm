public class leetcode_0250 {
    public static void main(String[] args) {
        // 构建测试用例
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(1);
        root.right = new TreeNode(5);
        root.left.left = new TreeNode(5);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(5);
        
        Solution solution = new Solution();
        System.out.println("输入: [5,1,5,5,5,null,5]");
        System.out.println("输出: " + solution.countUnivalSubtrees(root));
    }
    
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) { val = x; }
    }
    
    // 提交代码
    static class Submission1 {
        private int count = 0;
        
        public int countUnivalSubtrees(TreeNode root) {
            isUnival(root);
            return count;
        }
        
        private boolean isUnival(TreeNode node) {
            if (node == null) return true;
            boolean left = isUnival(node.left);
            boolean right = isUnival(node.right);
            if (left && right) {
                if (node.left != null && node.left.val != node.val) return false;
                if (node.right != null && node.right.val != node.val) return false;
                count++;
                return true;
            }
            return false;
        }
    }
    
    // 解答
    static class Solution {
        private int count = 0;
        
        public int countUnivalSubtrees(TreeNode root) {
            isUnival(root);
            return count;
        }
        
        private boolean isUnival(TreeNode node) {
            if (node == null) return true;
            
            // 递归检查左右子树
            boolean left = isUnival(node.left);
            boolean right = isUnival(node.right);
            
            if (left && right) {
                // 检查左子节点值是否与当前节点相同
                if (node.left != null && node.left.val != node.val) return false;
                // 检查右子节点值是否与当前节点相同
                if (node.right != null && node.right.val != node.val) return false;
                // 符合条件，计数加1
                count++;
                return true;
            }
            return false;
        }
    }
}