public class leetcode_0222 {
    public static void main(String[] args) {
        // 构建测试用例1: 完全二叉树
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);
        root1.left.left = new TreeNode(4);
        root1.left.right = new TreeNode(5);
        root1.right.left = new TreeNode(6);
        
        Solution solution = new Solution();
        System.out.println("输入: [1,2,3,4,5,6]");
        System.out.println("输出: " + solution.countNodes(root1));
        System.out.println();
        
        // 测试用例2: 空树
        System.out.println("输入: []");
        System.out.println("输出: " + solution.countNodes(null));
        System.out.println();
        
        // 测试用例3: 单节点树
        TreeNode root3 = new TreeNode(1);
        System.out.println("输入: [1]");
        System.out.println("输出: " + solution.countNodes(root3));
    }
    
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) { val = x; }
    }
    
    // 提交代码
    static class Submission1 {
        public int countNodes(TreeNode root) {
            if (root == null) return 0;
            int leftDepth = getDepth(root.left);
            int rightDepth = getDepth(root.right);
            if (leftDepth == rightDepth) return (1 << leftDepth) + countNodes(root.right);
            else return (1 << rightDepth) + countNodes(root.left);
        }
        
        private int getDepth(TreeNode node) {
            int depth = 0;
            while (node != null) {
                depth++;
                node = node.left;
            }
            return depth;
        }
    }
    
    // 解答
    static class Solution {
        public int countNodes(TreeNode root) {
            if (root == null) return 0;
            
            // 计算左右子树的深度
            int leftDepth = getDepth(root.left);
            int rightDepth = getDepth(root.right);
            
            if (leftDepth == rightDepth) {
                // 左子树是满二叉树
                return (1 << leftDepth) + countNodes(root.right);
            } else {
                // 右子树是满二叉树
                return (1 << rightDepth) + countNodes(root.left);
            }
        }
        
        // 计算树的深度（仅左子树）
        private int getDepth(TreeNode node) {
            int depth = 0;
            while (node != null) {
                depth++;
                node = node.left;
            }
            return depth;
        }
    }
}