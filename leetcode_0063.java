import java.util.*;

public class leetcode_0063 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        int[][] obstacleGrid1 = {
            {0, 0, 0},
            {0, 1, 0},
            {0, 0, 0}
        };
        System.out.println("Test 1: [[0,0,0],[0,1,0],[0,0,0]]");
        System.out.println(solution.uniquePathsWithObstacles(obstacleGrid1));
        
        // 测试用例2: 起点有障碍物
        int[][] obstacleGrid2 = {
            {1, 0, 0},
            {0, 0, 0},
            {0, 0, 0}
        };
        System.out.println("Test 2: [[1,0,0],[0,0,0],[0,0,0]]");
        System.out.println(solution.uniquePathsWithObstacles(obstacleGrid2));
        
        // 测试用例3: 终点有障碍物
        int[][] obstacleGrid3 = {
            {0, 0, 0},
            {0, 0, 0},
            {0, 0, 1}
        };
        System.out.println("Test 3: [[0,0,0],[0,0,0],[0,0,1]]");
        System.out.println(solution.uniquePathsWithObstacles(obstacleGrid3));
        
        // 测试用例4: 单行
        int[][] obstacleGrid4 = {
            {0, 0, 1, 0, 0}
        };
        System.out.println("Test 4: [[0,0,1,0,0]]");
        System.out.println(solution.uniquePathsWithObstacles(obstacleGrid4));
        
        // 测试用例5: 单节点
        int[][] obstacleGrid5 = {{0}};
        System.out.println("Test 5: [[0]]");
        System.out.println(solution.uniquePathsWithObstacles(obstacleGrid5));
    }
}

class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        
        // 如果起点有障碍物，直接返回0
        if (obstacleGrid[0][0] == 1) {
            return 0;
        }
        
        // 创建dp数组
        int[][] dp = new int[m][n];
        
        // 初始化起点
        dp[0][0] = 1;
        
        // 初始化第一行
        for (int j = 1; j < n; j++) {
            if (obstacleGrid[0][j] == 1) {
                dp[0][j] = 0;
            } else {
                dp[0][j] = dp[0][j - 1];
            }
        }
        
        // 初始化第一列
        for (int i = 1; i < m; i++) {
            if (obstacleGrid[i][0] == 1) {
                dp[i][0] = 0;
            } else {
                dp[i][0] = dp[i - 1][0];
            }
        }
        
        // 填充dp数组
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (obstacleGrid[i][j] == 1) {
                    dp[i][j] = 0;
                } else {
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                }
            }
        }
        
        return dp[m - 1][n - 1];
    }
}

// 提交答案
class Submission1 {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        if (obstacleGrid[0][0] == 1) {
            return 0;
        }
        int[][] dp = new int[m][n];
        dp[0][0] = 1;
        for (int j = 1; j < n; j++) {
            if (obstacleGrid[0][j] == 1) {
                dp[0][j] = 0;
            } else {
                dp[0][j] = dp[0][j - 1];
            }
        }
        for (int i = 1; i < m; i++) {
            if (obstacleGrid[i][0] == 1) {
                dp[i][0] = 0;
            } else {
                dp[i][0] = dp[i - 1][0];
            }
        }
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (obstacleGrid[i][j] == 1) {
                    dp[i][j] = 0;
                } else {
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                }
            }
        }
        return dp[m - 1][n - 1];
    }
}