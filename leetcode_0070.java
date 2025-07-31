import java.util.*;

public class leetcode_0070 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        System.out.println("Test 1: n=2");
        System.out.println(solution.climbStairs(2));
        
        // 测试用例2: 标准测试
        System.out.println("Test 2: n=3");
        System.out.println(solution.climbStairs(3));
        
        // 测试用例3: 小数字
        System.out.println("Test 3: n=1");
        System.out.println(solution.climbStairs(1));
        
        // 测试用例4: 较大数字
        System.out.println("Test 4: n=45");
        System.out.println(solution.climbStairs(45));
        
        // 测试用例5: 中等数字
        System.out.println("Test 5: n=10");
        System.out.println(solution.climbStairs(10));
    }
}

class Solution {
    public int climbStairs(int n) {
        if (n == 1) return 1;
        if (n == 2) return 2;
        
        // 动态规划数组，dp[i]表示爬到第i阶的方法数
        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[2] = 2;
        
        // 填充dp数组
        for (int i = 3; i <= n; i++) {
            // 到达第i阶的方法数等于到达第i-1阶和第i-2阶的方法数之和
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        
        return dp[n];
    }
}

// 提交答案
class Submission1 {
    public int climbStairs(int n) {
        if (n == 1) return 1;
        if (n == 2) return 2;
        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[2] = 2;
        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }
}