public class leetcode_0256 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[][] costs1 = {{17, 2, 17}, {16, 16, 5}, {14, 3, 19}};
        System.out.println("输入: [[17, 2, 17], [16, 16, 5], [14, 3, 19]]");
        System.out.println("输出: " + solution.minCost(costs1));
    }
    
    // 提交代码
    static class Submission1 {
        public int minCost(int[][] costs) {
            if (costs == null || costs.length == 0) return 0;
            int n = costs.length;
            for (int i = 1; i < n; i++) {
                costs[i][0] += Math.min(costs[i-1][1], costs[i-1][2]);
                costs[i][1] += Math.min(costs[i-1][0], costs[i-1][2]);
                costs[i][2] += Math.min(costs[i-1][0], costs[i-1][1]);
            }
            return Math.min(Math.min(costs[n-1][0], costs[n-1][1]), costs[n-1][2]);
        }
    }
    
    // 解答
    static class Solution {
        public int minCost(int[][] costs) {
            if (costs == null || costs.length == 0) return 0;
            
            int n = costs.length;
            // 动态规划：从第二栋房子开始，计算每栋房子选择不同颜色的最小成本
            for (int i = 1; i < n; i++) {
                costs[i][0] += Math.min(costs[i-1][1], costs[i-1][2]); // 选择红色
                costs[i][1] += Math.min(costs[i-1][0], costs[i-1][2]); // 选择蓝色
                costs[i][2] += Math.min(costs[i-1][0], costs[i-1][1]); // 选择绿色
            }
            
            // 最后返回最后一栋房子的最小成本
            return Math.min(Math.min(costs[n-1][0], costs[n-1][1]), costs[n-1][2]);
        }
    }
}