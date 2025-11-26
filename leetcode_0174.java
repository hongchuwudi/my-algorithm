public class leetcode_0174 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[][] dungeon1 = {
            {-2, -3, 3},
            {-5, -10, 1},
            {10, 30, -5}
        };
        System.out.println("输入:");
        printMatrix(dungeon1);
        System.out.println("输出: " + solution.calculateMinimumHP(dungeon1));
        System.out.println();
        
        // 测试用例2: 单行
        int[][] dungeon2 = {{-1, -3, 2, 1}};
        System.out.println("输入:");
        printMatrix(dungeon2);
        System.out.println("输出: " + solution.calculateMinimumHP(dungeon2));
        System.out.println();
        
        // 测试用例3: 单列
        int[][] dungeon3 = {{-1}, {-3}, {2}, {1}};
        System.out.println("输入:");
        printMatrix(dungeon3);
        System.out.println("输出: " + solution.calculateMinimumHP(dungeon3));
    }
    
    // 打印矩阵
    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int num : row) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
    
    // 提交代码
    static class Submission1 {
        public int calculateMinimumHP(int[][] dungeon) {
            int m = dungeon.length, n = dungeon[0].length;
            int[][] dp = new int[m][n];
            
            // 终点的初始值
            dp[m-1][n-1] = Math.max(1, 1 - dungeon[m-1][n-1]);
            
            // 填充最后一行
            for (int i = m-2; i >= 0; i--) {
                dp[i][n-1] = Math.max(1, dp[i+1][n-1] - dungeon[i][n-1]);
            }
            
            // 填充最后一列
            for (int j = n-2; j >= 0; j--) {
                dp[m-1][j] = Math.max(1, dp[m-1][j+1] - dungeon[m-1][j]);
            }
            
            // 填充其他位置
            for (int i = m-2; i >= 0; i--) {
                for (int j = n-2; j >= 0; j--) {
                    int min = Math.min(dp[i+1][j], dp[i][j+1]);
                    dp[i][j] = Math.max(1, min - dungeon[i][j]);
                }
            }
            
            return dp[0][0];
        }
    }
    
    // 解答
    static class Solution {
        public int calculateMinimumHP(int[][] dungeon) {
            int m = dungeon.length, n = dungeon[0].length;
            int[][] dp = new int[m][n];
            
            // 从终点倒推
            // 终点的最小健康值
            dp[m-1][n-1] = Math.max(1, 1 - dungeon[m-1][n-1]);
            
            // 填充最后一行
            for (int i = m-2; i >= 0; i--) {
                dp[i][n-1] = Math.max(1, dp[i+1][n-1] - dungeon[i][n-1]);
            }
            
            // 填充最后一列
            for (int j = n-2; j >= 0; j--) {
                dp[m-1][j] = Math.max(1, dp[m-1][j+1] - dungeon[m-1][j]);
            }
            
            // 填充其他位置
            for (int i = m-2; i >= 0; i--) {
                for (int j = n-2; j >= 0; j--) {
                    // 选择右边和下边中较小的健康值需求
                    int min = Math.min(dp[i+1][j], dp[i][j+1]);
                    // 计算当前位置的最小健康值
                    dp[i][j] = Math.max(1, min - dungeon[i][j]);
                }
            }
            
            return dp[0][0];
        }
    }
}