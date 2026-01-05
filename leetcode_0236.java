public class leetcode_0236 {
    public static void main(String[] args) {
        // 构建测试用例
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(5);
        root.right = new TreeNode(1);
        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);
        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);
        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);
        
        Solution solution = new Solution();
        TreeNode p = root.left; // 5
        TreeNode q = root.left.right.right; // 4
        System.out.println("输入: p = 5, q = 4");
        System.out.println("输出: " + solution.lowestCommonAncestor(root, p, q).val);
        System.out.println();
        
        p = root.left; // 5
        q = root.right; // 1
        System.out.println("输入: p = 5, q = 1");
        System.out.println("输出: " + solution.lowestCommonAncestor(root, p, q).val);
    }
    
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) { val = x; }
    }
    
    // 提交代码
    static class Submission1 {
        public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
            if (root == null || root == p || root == q) return root;
            TreeNode left = lowestCommonAncestor(root.left, p, q);
            TreeNode right = lowestCommonAncestor(root.right, p, q);
            if (left != null && right != null) return root;
            return left != null ? left : right;
        }
    }
    
    // 解答
    static class Solution {
        public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
            if (root == null || root == p || root == q) return root;
            
            // 递归查找左右子树
            TreeNode left = lowestCommonAncestor(root.left, p, q);
            TreeNode right = lowestCommonAncestor(root.right, p, q);
            
            if (left != null && right != null) return root; // 左右子树各找到一个节点，当前节点是公共祖先
            return left != null ? left : right; // 只在一侧找到，返回找到的节点
        }
    }
}