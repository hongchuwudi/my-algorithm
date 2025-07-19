import java.util.*;

public class leetcode_0062 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        System.out.println("Test 1: m=3, n=7");
        System.out.println(solution.uniquePaths(3, 7));
        
        // 测试用例2: 小网格
        System.out.println("Test 2: m=3, n=2");
        System.out.println(solution.uniquePaths(3, 2));
        
        // 测试用例3: 单行
        System.out.println("Test 3: m=1, n=5");
        System.out.println(solution.uniquePaths(1, 5));
        
        // 测试用例4: 单列
        System.out.println("Test 4: m=5, n=1");
        System.out.println(solution.uniquePaths(5, 1));
        
        // 测试用例5: 中等网格
        System.out.println("Test 5: m=5, n=5");
        System.out.println(solution.uniquePaths(5, 5));
    }
}

class Solution {
    public int uniquePaths(int m, int n) {
        // 创建二维dp数组，dp[i][j]表示到达(i,j)的路径数
        int[][] dp = new int[m][n];
        
        // 初始化第一行和第一列，因为只能向右或向下移动，所以第一行和第一列的路径数都是1
        for (int i = 0; i < m; i++) {
            dp[i][0] = 1;
        }
        for (int j = 0; j < n; j++) {
            dp[0][j] = 1;
        }
        
        // 填充dp数组
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                // 到达(i,j)的路径数等于到达(i-1,j)和(i,j-1)的路径数之和
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        
        return dp[m - 1][n - 1];
    }
}

// 提交答案
class Submission1 {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            dp[i][0] = 1;
        }
        for (int j = 0; j < n; j++) {
            dp[0][j] = 1;
        }
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        return dp[m - 1][n - 1];
    }
}