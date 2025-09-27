import java.util.*;

public class leetcode_0100 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        TreeNode p1 = createTree(new Integer[]{1, 2, 3});
        TreeNode q1 = createTree(new Integer[]{1, 2, 3});
        System.out.println("Test 1: p=[1, 2, 3], q=[1, 2, 3]");
        System.out.println(solution.isSameTree(p1, q1));
        
        // 测试用例2: 结构不同
        TreeNode p2 = createTree(new Integer[]{1, 2});
        TreeNode q2 = createTree(new Integer[]{1, null, 2});
        System.out.println("Test 2: p=[1, 2], q=[1, null, 2]");
        System.out.println(solution.isSameTree(p2, q2));
        
        // 测试用例3: 值不同
        TreeNode p3 = createTree(new Integer[]{1, 2, 1});
        TreeNode q3 = createTree(new Integer[]{1, 1, 2});
        System.out.println("Test 3: p=[1, 2, 1], q=[1, 1, 2]");
        System.out.println(solution.isSameTree(p3, q3));
        
        // 测试用例4: 空树
        TreeNode p4 = null;
        TreeNode q4 = null;
        System.out.println("Test 4: p=null, q=null");
        System.out.println(solution.isSameTree(p4, q4));
        
        // 测试用例5: 一个为空
        TreeNode p5 = null;
        TreeNode q5 = new TreeNode(0);
        System.out.println("Test 5: p=null, q=[0]");
        System.out.println(solution.isSameTree(p5, q5));
    }
    
    private static TreeNode createTree(Integer[] values) {
        if (values == null || values.length == 0) {
            return null;
        }
        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int i = 1;
        while (!queue.isEmpty() && i < values.length) {
            TreeNode current = queue.poll();
            if (values[i] != null) {
                current.left = new TreeNode(values[i]);
                queue.offer(current.left);
            }
            i++;
            if (i < values.length && values[i] != null) {
                current.right = new TreeNode(values[i]);
                queue.offer(current.right);
            }
            i++;
        }
        return root;
    }
}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // 两个节点都为空
        if (p == null && q == null) {
            return true;
        }
        // 一个为空，一个不为空
        if (p == null || q == null) {
            return false;
        }
        // 值不相等
        if (p.val != q.val) {
            return false;
        }
        // 递归检查左右子树
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}

// 提交答案
class Submission1 {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }
        if (p == null || q == null) {
            return false;
        }
        if (p.val != q.val) {
            return false;
        }
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}