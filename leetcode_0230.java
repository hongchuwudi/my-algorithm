import java.util.Stack;

public class leetcode_0230 {
    public static void main(String[] args) {
        // 构建测试用例
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(1);
        root.right = new TreeNode(4);
        root.left.right = new TreeNode(2);
        
        Solution solution = new Solution();
        int k = 1;
        System.out.println("输入: root = [3,1,4,null,2], k = " + k);
        System.out.println("输出: " + solution.kthSmallest(root, k));
        System.out.println();
        
        // 测试用例2
        TreeNode root2 = new TreeNode(5);
        root2.left = new TreeNode(3);
        root2.right = new TreeNode(6);
        root2.left.left = new TreeNode(2);
        root2.left.right = new TreeNode(4);
        root2.left.left.left = new TreeNode(1);
        
        int k2 = 3;
        System.out.println("输入: root = [5,3,6,2,4,null,null,1], k = " + k2);
        System.out.println("输出: " + solution.kthSmallest(root2, k2));
    }
    
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) { val = x; }
    }
    
    // 提交代码
    static class Submission1 {
        public int kthSmallest(TreeNode root, int k) {
            Stack<TreeNode> stack = new Stack<>();
            while (root != null || !stack.isEmpty()) {
                while (root != null) {
                    stack.push(root);
                    root = root.left;
                }
                root = stack.pop();
                if (--k == 0) return root.val;
                root = root.right;
            }
            return -1;
        }
    }
    
    // 解答
    static class Solution {
        public int kthSmallest(TreeNode root, int k) {
            Stack<TreeNode> stack = new Stack<>();
            // 中序遍历BST
            while (root != null || !stack.isEmpty()) {
                // 遍历左子树
                while (root != null) {
                    stack.push(root);
                    root = root.left;
                }
                // 处理当前节点
                root = stack.pop();
                if (--k == 0) return root.val;
                // 遍历右子树
                root = root.right;
            }
            return -1;
        }
    }
}