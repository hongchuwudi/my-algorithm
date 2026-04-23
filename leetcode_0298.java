public class leetcode_0298 {
    public static void main(String[] args) {
        // 构建测试用例
        TreeNode root = new TreeNode(1);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(2);
        root.right.right = new TreeNode(4);
        root.right.right.right = new TreeNode(5);
        
        Solution solution = new Solution();
        System.out.println("输入: [1, null, 3, 2, 4, null, null, null, 5]");
        System.out.println("输出: " + solution.longestConsecutive(root));
    }
    
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) { val = x; }
    }
    
    // 提交代码
    static class Submission1 {
        private int maxLength = 0;
        
        public int longestConsecutive(TreeNode root) {
            dfs(root, null, 0);
            return maxLength;
        }
        
        private void dfs(TreeNode node, TreeNode parent, int length) {
            if (node == null) return;
            length = (parent != null && node.val == parent.val + 1) ? length + 1 : 1;
            maxLength = Math.max(maxLength, length);
            dfs(node.left, node, length);
            dfs(node.right, node, length);
        }
    }
    
    // 解答
    static class Solution {
        private int maxLength = 0;
        
        public int longestConsecutive(TreeNode root) {
            dfs(root, null, 0);
            return maxLength;
        }
        
        private void dfs(TreeNode node, TreeNode parent, int length) {
            if (node == null) return;
            
            // 计算当前连续长度
            length = (parent != null && node.val == parent.val + 1) ? length + 1 : 1;
            
            // 更新最大长度
            maxLength = Math.max(maxLength, length);
            
            // 递归左右子树
            dfs(node.left, node, length);
            dfs(node.right, node, length);
        }
    }
}