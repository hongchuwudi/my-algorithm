public class leetcode_0270 {
    public static void main(String[] args) {
        // 构建测试用例
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(5);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);
        
        Solution solution = new Solution();
        double target = 3.714286;
        System.out.println("输入: root = [4,2,5,1,3], target = 3.714286");
        System.out.println("输出: " + solution.closestValue(root, target));
    }
    
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) { val = x; }
    }
    
    // 提交代码
    static class Submission1 {
        public int closestValue(TreeNode root, double target) {
            int closest = root.val;
            while (root != null) {
                if (Math.abs(root.val - target) < Math.abs(closest - target)) {
                    closest = root.val;
                }
                root = target < root.val ? root.left : root.right;
            }
            return closest;
        }
    }
    
    // 解答
    static class Solution {
        public int closestValue(TreeNode root, double target) {
            int closest = root.val;
            
            // 遍历二叉搜索树
            while (root != null) {
                // 更新最接近的节点值
                if (Math.abs(root.val - target) < Math.abs(closest - target)) {
                    closest = root.val;
                }
                
                // 根据目标值与当前节点值的大小关系，决定向左还是向右子树搜索
                root = target < root.val ? root.left : root.right;
            }
            
            return closest;
        }
    }
}