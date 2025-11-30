public class leetcode_0188 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int k1 = 2;
        int[] prices1 = {2, 4, 1};
        System.out.println("输入: k = " + k1 + ", prices = [2, 4, 1]");
        System.out.println("输出: " + solution.maxProfit(k1, prices1));
        System.out.println();
        
        // 测试用例2: 多次交易
        int k2 = 2;
        int[] prices2 = {3, 2, 6, 5, 0, 3};
        System.out.println("输入: k = " + k2 + ", prices = [3, 2, 6, 5, 0, 3]");
        System.out.println("输出: " + solution.maxProfit(k2, prices2));
        System.out.println();
        
        // 测试用例3: 交易次数超过价格天数的一半
        int k3 = 100;
        int[] prices3 = {1, 2, 3, 4, 5};
        System.out.println("输入: k = " + k3 + ", prices = [1, 2, 3, 4, 5]");
        System.out.println("输出: " + solution.maxProfit(k3, prices3));
    }
    
    // 提交代码
    static class Submission1 {
        public int maxProfit(int k, int[] prices) {
            int n = prices.length;
            if (n < 2) return 0;
            if (k >= n / 2) {
                int maxProfit = 0;
                for (int i = 1; i < n; i++) {
                    if (prices[i] > prices[i - 1]) maxProfit += prices[i] - prices[i - 1];
                }
                return maxProfit;
            }
            
            int[][] dp = new int[k + 1][n];
            for (int i = 1; i <= k; i++) {
                int maxDiff = -prices[0];
                for (int j = 1; j < n; j++) {
                    dp[i][j] = Math.max(dp[i][j - 1], prices[j] + maxDiff);
                    maxDiff = Math.max(maxDiff, dp[i - 1][j - 1] - prices[j]);
                }
            }
            return dp[k][n - 1];
        }
    }
    
    // 解答
    static class Solution {
        public int maxProfit(int k, int[] prices) {
            int n = prices.length;
            if (n < 2) return 0;
            
            // 如果k大于等于n/2，相当于可以进行无限次交易
            if (k >= n / 2) {
                int maxProfit = 0;
                for (int i = 1; i < n; i++) {
                    if (prices[i] > prices[i - 1]) maxProfit += prices[i] - prices[i - 1];
                }
                return maxProfit;
            }
            
            // 动态规划
            // dp[i][j]表示前j天进行i次交易的最大利润
            int[][] dp = new int[k + 1][n];
            
            for (int i = 1; i <= k; i++) {
                // maxDiff表示在第j天买入股票时，之前i-1次交易的最大利润减去当天价格
                int maxDiff = -prices[0];
                for (int j = 1; j < n; j++) {
                    // 要么不交易，要么在第j天卖出
                    dp[i][j] = Math.max(dp[i][j - 1], prices[j] + maxDiff);
                    // 更新maxDiff
                    maxDiff = Math.max(maxDiff, dp[i - 1][j - 1] - prices[j]);
                }
            }
            
            return dp[k][n - 1];
        }
    }
}