import java.util.*;

public class leetcode_0064 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        int[][] grid1 = {
            {1, 3, 1},
            {1, 5, 1},
            {4, 2, 1}
        };
        System.out.println("Test 1: [[1,3,1],[1,5,1],[4,2,1]]");
        System.out.println(solution.minPathSum(grid1));
        
        // 测试用例2: 小网格
        int[][] grid2 = {
            {1, 2},
            {1, 1}
        };
        System.out.println("Test 2: [[1,2],[1,1]]");
        System.out.println(solution.minPathSum(grid2));
        
        // 测试用例3: 单行
        int[][] grid3 = {{1, 3, 5, 8}};
        System.out.println("Test 3: [[1,3,5,8]]");
        System.out.println(solution.minPathSum(grid3));
        
        // 测试用例4: 单列
        int[][] grid4 = {{1}, {2}, {3}, {4}};
        System.out.println("Test 4: [[1],[2],[3],[4]]");
        System.out.println(solution.minPathSum(grid4));
        
        // 测试用例5: 单节点
        int[][] grid5 = {{1}};
        System.out.println("Test 5: [[1]]");
        System.out.println(solution.minPathSum(grid5));
    }
}

class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        // 创建dp数组，dp[i][j]表示到达(i,j)的最小路径和
        int[][] dp = new int[m][n];
        
        // 初始化起点
        dp[0][0] = grid[0][0];
        
        // 初始化第一行
        for (int j = 1; j < n; j++) {
            dp[0][j] = dp[0][j - 1] + grid[0][j];
        }
        
        // 初始化第一列
        for (int i = 1; i < m; i++) {
            dp[i][0] = dp[i - 1][0] + grid[i][0];
        }
        
        // 填充dp数组
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                // 到达(i,j)的最小路径和等于从上方或左方来的最小路径和加上当前格子的值
                dp[i][j] = Math.min(dp[i - 1][j], dp[i][j - 1]) + grid[i][j];
            }
        }
        
        return dp[m - 1][n - 1];
    }
}

// 提交答案
class Submission1 {
    public int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        dp[0][0] = grid[0][0];
        for (int j = 1; j < n; j++) {
            dp[0][j] = dp[0][j - 1] + grid[0][j];
        }
        for (int i = 1; i < m; i++) {
            dp[i][0] = dp[i - 1][0] + grid[i][0];
        }
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = Math.min(dp[i - 1][j], dp[i][j - 1]) + grid[i][j];
            }
        }
        return dp[m - 1][n - 1];
    }
}