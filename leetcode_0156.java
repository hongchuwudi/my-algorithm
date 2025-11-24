public class leetcode_0156 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        TreeNode root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.right = new TreeNode(3);
        root1.left.left = new TreeNode(4);
        root1.left.right = new TreeNode(5);
        System.out.println("输入: 1->2->3, 2->4->5");
        TreeNode result1 = solution.upsideDownBinaryTree(root1);
        System.out.print("输出: ");
        printTree(result1);
        System.out.println();
        
        // 测试用例2: 空树
        TreeNode root2 = null;
        System.out.println("输入: null");
        TreeNode result2 = solution.upsideDownBinaryTree(root2);
        System.out.print("输出: ");
        printTree(result2);
        System.out.println();
        
        // 测试用例3: 单节点树
        TreeNode root3 = new TreeNode(1);
        System.out.println("输入: 1");
        TreeNode result3 = solution.upsideDownBinaryTree(root3);
        System.out.print("输出: ");
        printTree(result3);
        System.out.println();
    }
    
    // 打印树
    private static void printTree(TreeNode root) {
        if (root == null) {
            System.out.print("null");
            return;
        }
        System.out.print(root.val);
        if (root.left != null || root.right != null) {
            System.out.print("->");
            printTree(root.left);
            System.out.print(", ");
            printTree(root.right);
        }
    }
    
    // 提交代码
    static class Submission1 {
        public TreeNode upsideDownBinaryTree(TreeNode root) {
            if (root == null || root.left == null) return root;
            
            TreeNode newRoot = upsideDownBinaryTree(root.left);
            root.left.left = root.right;
            root.left.right = root;
            root.left = null;
            root.right = null;
            
            return newRoot;
        }
    }
    
    // 解答
    static class Solution {
        public TreeNode upsideDownBinaryTree(TreeNode root) {
            // 递归终止条件：当节点为null或没有左子节点时，返回该节点
            if (root == null || root.left == null) return root;
            
            // 递归处理左子树
            TreeNode newRoot = upsideDownBinaryTree(root.left);
            
            // 翻转操作：
            // 1. 左子节点的左子节点指向原右子节点
            root.left.left = root.right;
            // 2. 左子节点的右子节点指向原父节点
            root.left.right = root;
            // 3. 原父节点的左右子节点设为null
            root.left = null;
            root.right = null;
            
            return newRoot;
        }
    }
    
    // 树节点
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) { val = x; }
    }
}