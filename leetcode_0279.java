public class leetcode_0279 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int n1 = 12;
        System.out.println("输入: " + n1);
        System.out.println("输出: " + solution.numSquares(n1));
        System.out.println();
        
        // 测试用例2: 边界情况
        int n2 = 13;
        System.out.println("输入: " + n2);
        System.out.println("输出: " + solution.numSquares(n2));
    }
    
    // 提交代码
    static class Submission1 {
        public int numSquares(int n) {
            int[] dp = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                dp[i] = i;
                for (int j = 1; j * j <= i; j++) {
                    dp[i] = Math.min(dp[i], dp[i - j * j] + 1);
                }
            }
            return dp[n];
        }
    }
    
    // 解答
    static class Solution {
        public int numSquares(int n) {
            // 动态规划数组，dp[i]表示组成i所需的最少完全平方数个数
            int[] dp = new int[n + 1];
            
            for (int i = 1; i <= n; i++) {
                // 初始化为i，即全由1组成
                dp[i] = i;
                // 尝试所有可能的完全平方数
                for (int j = 1; j * j <= i; j++) {
                    dp[i] = Math.min(dp[i], dp[i - j * j] + 1);
                }
            }
            
            return dp[n];
        }
    }
}