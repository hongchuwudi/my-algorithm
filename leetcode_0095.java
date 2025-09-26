import java.util.*;

public class leetcode_0095 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        System.out.println("Test 1: n=3");
        System.out.println(solution.generateTrees(3));
        
        // 测试用例2: 边界值
        System.out.println("Test 2: n=0");
        System.out.println(solution.generateTrees(0));
        
        // 测试用例3: 单个节点
        System.out.println("Test 3: n=1");
        System.out.println(solution.generateTrees(1));
        
        // 测试用例4: 两个节点
        System.out.println("Test 4: n=2");
        System.out.println(solution.generateTrees(2));
        
        // 测试用例5: 四个节点
        System.out.println("Test 5: n=4");
        System.out.println(solution.generateTrees(4));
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
    
    @Override
    public String toString() {
        return "TreeNode{" +
                "val=" + val +
                ", left=" + left +
                ", right=" + right +
                '}';
    }
}

class Solution {
    public List<TreeNode> generateTrees(int n) {
        if (n == 0) {
            return new ArrayList<>();
        }
        return generateTrees(1, n);
    }
    
    private List<TreeNode> generateTrees(int start, int end) {
        List<TreeNode> result = new ArrayList<>();
        if (start > end) {
            result.add(null);
            return result;
        }
        
        // 以每个节点为根节点
        for (int i = start; i <= end; i++) {
            // 生成左子树的所有可能
            List<TreeNode> leftTrees = generateTrees(start, i - 1);
            // 生成右子树的所有可能
            List<TreeNode> rightTrees = generateTrees(i + 1, end);
            
            // 组合左右子树
            for (TreeNode left : leftTrees) {
                for (TreeNode right : rightTrees) {
                    TreeNode root = new TreeNode(i);
                    root.left = left;
                    root.right = right;
                    result.add(root);
                }
            }
        }
        
        return result;
    }
}

// 提交答案
class Submission1 {
    public List<TreeNode> generateTrees(int n) {
        if (n == 0) {
            return new ArrayList<>();
        }
        return generateTrees(1, n);
    }
    
    private List<TreeNode> generateTrees(int start, int end) {
        List<TreeNode> result = new ArrayList<>();
        if (start > end) {
            result.add(null);
            return result;
        }
        for (int i = start; i <= end; i++) {
            List<TreeNode> leftTrees = generateTrees(start, i - 1);
            List<TreeNode> rightTrees = generateTrees(i + 1, end);
            for (TreeNode left : leftTrees) {
                for (TreeNode right : rightTrees) {
                    TreeNode root = new TreeNode(i);
                    root.left = left;
                    root.right = right;
                    result.add(root);
                }
            }
        }
        return result;
    }
}