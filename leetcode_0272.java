import java.util.*;

public class leetcode_0272 {
    public static void main(String[] args) {
        // 构建测试用例
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(5);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);
        
        Solution solution = new Solution();
        double target = 3.714286;
        int k = 2;
        System.out.println("输入: root = [4,2,5,1,3], target = 3.714286, k = 2");
        System.out.println("输出: " + solution.closestKValues(root, target, k));
    }
    
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) { val = x; }
    }
    
    // 提交代码
    static class Submission1 {
        public List<Integer> closestKValues(TreeNode root, double target, int k) {
            Deque<Integer> deque = new LinkedList<>();
            inorder(root, target, k, deque);
            return new ArrayList<>(deque);
        }
        
        private void inorder(TreeNode root, double target, int k, Deque<Integer> deque) {
            if (root == null) return;
            inorder(root.left, target, k, deque);
            if (deque.size() < k) {
                deque.offerLast(root.val);
            } else {
                if (Math.abs(root.val - target) < Math.abs(deque.peekFirst() - target)) {
                    deque.pollFirst();
                    deque.offerLast(root.val);
                } else {
                    return;
                }
            }
            inorder(root.right, target, k, deque);
        }
    }
    
    // 解答
    static class Solution {
        public List<Integer> closestKValues(TreeNode root, double target, int k) {
            Deque<Integer> deque = new LinkedList<>();
            inorder(root, target, k, deque);
            return new ArrayList<>(deque);
        }
        
        private void inorder(TreeNode root, double target, int k, Deque<Integer> deque) {
            if (root == null) return;
            
            // 中序遍历左子树
            inorder(root.left, target, k, deque);
            
            // 处理当前节点
            if (deque.size() < k) {
                deque.offerLast(root.val);
            } else {
                // 如果当前节点比队列头部更接近目标，替换
                if (Math.abs(root.val - target) < Math.abs(deque.peekFirst() - target)) {
                    deque.pollFirst();
                    deque.offerLast(root.val);
                } else {
                    // 由于中序遍历是有序的，后续节点会更远，直接返回
                    return;
                }
            }
            
            // 中序遍历右子树
            inorder(root.right, target, k, deque);
        }
    }
}