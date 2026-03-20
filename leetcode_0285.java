public class leetcode_0285 {
    public static void main(String[] args) {
        // 构建测试用例
        TreeNode root = new TreeNode(2);
        root.left = new TreeNode(1);
        root.right = new TreeNode(3);
        
        Solution solution = new Solution();
        System.out.println("输入: root = [2,1,3], p = 1");
        TreeNode result = solution.inorderSuccessor(root, root.left);
        System.out.println("输出: " + (result != null ? result.val : "null"));
    }
    
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) { val = x; }
    }
    
    // 提交代码
    static class Submission1 {
        public TreeNode inorderSuccessor(TreeNode root, TreeNode p) {
            TreeNode successor = null;
            while (root != null) {
                if (p.val < root.val) {
                    successor = root;
                    root = root.left;
                } else {
                    root = root.right;
                }
            }
            return successor;
        }
    }
    
    // 解答
    static class Solution {
        public TreeNode inorderSuccessor(TreeNode root, TreeNode p) {
            TreeNode successor = null;
            
            while (root != null) {
                if (p.val < root.val) {
                    // 当前节点可能是后继，记录下来
                    successor = root;
                    // 继续向左搜索
                    root = root.left;
                } else {
                    // 当前节点不大于p，后继在右子树
                    root = root.right;
                }
            }
            
            return successor;
        }
    }
}