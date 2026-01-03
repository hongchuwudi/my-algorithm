public class leetcode_0235 {
    public static void main(String[] args) {
        // 构建测试用例
        TreeNode root = new TreeNode(6);
        root.left = new TreeNode(2);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(4);
        root.left.right.left = new TreeNode(3);
        root.left.right.right = new TreeNode(5);
        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);
        
        Solution solution = new Solution();
        TreeNode p = new TreeNode(2);
        TreeNode q = new TreeNode(8);
        System.out.println("输入: p = 2, q = 8");
        System.out.println("输出: " + solution.lowestCommonAncestor(root, p, q).val);
        System.out.println();
        
        p = new TreeNode(2);
        q = new TreeNode(4);
        System.out.println("输入: p = 2, q = 4");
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
            while (true) {
                if (root.val > p.val && root.val > q.val) root = root.left;
                else if (root.val < p.val && root.val < q.val) root = root.right;
                else break;
            }
            return root;
        }
    }
    
    // 解答
    static class Solution {
        public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
            while (true) {
                if (root.val > p.val && root.val > q.val) {
                    // 两个节点都在左子树
                    root = root.left;
                } else if (root.val < p.val && root.val < q.val) {
                    // 两个节点都在右子树
                    root = root.right;
                } else {
                    // 找到公共祖先
                    break;
                }
            }
            return root;
        }
    }
}