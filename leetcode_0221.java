public class leetcode_0221 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        char[][] matrix1 = {
            {'1','0','1','0','0'},
            {'1','0','1','1','1'},
            {'1','1','1','1','1'},
            {'1','0','0','1','0'}
        };
        System.out.println("输入: matrix = [[1,0,1,0,0],[1,0,1,1,1],[1,1,1,1,1],[1,0,0,1,0]]");
        System.out.println("输出: " + solution.maximalSquare(matrix1));
        System.out.println();
        
        // 测试用例2: 空矩阵
        char[][] matrix2 = {};
        System.out.println("输入: matrix = []");
        System.out.println("输出: " + solution.maximalSquare(matrix2));
        System.out.println();
        
        // 测试用例3: 全0矩阵
        char[][] matrix3 = {{'0'}};
        System.out.println("输入: matrix = [[0]]");
        System.out.println("输出: " + solution.maximalSquare(matrix3));
    }
    
    // 提交代码
    static class Submission1 {
        public int maximalSquare(char[][] matrix) {
            if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return 0;
            int m = matrix.length, n = matrix[0].length;
            int[][] dp = new int[m][n];
            int maxSide = 0;
            
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (matrix[i][j] == '1') {
                        if (i == 0 || j == 0) dp[i][j] = 1;
                        else dp[i][j] = Math.min(Math.min(dp[i-1][j], dp[i][j-1]), dp[i-1][j-1]) + 1;
                        maxSide = Math.max(maxSide, dp[i][j]);
                    }
                }
            }
            return maxSide * maxSide;
        }
    }
    
    // 解答
    static class Solution {
        public int maximalSquare(char[][] matrix) {
            if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return 0;
            int m = matrix.length, n = matrix[0].length;
            // dp[i][j]表示以(i,j)为右下角的最大正方形的边长
            int[][] dp = new int[m][n];
            int maxSide = 0;
            
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (matrix[i][j] == '1') {
                        if (i == 0 || j == 0) dp[i][j] = 1; // 边界情况
                        else dp[i][j] = Math.min(Math.min(dp[i-1][j], dp[i][j-1]), dp[i-1][j-1]) + 1;
                        maxSide = Math.max(maxSide, dp[i][j]);
                    }
                }
            }
            return maxSide * maxSide;
        }
    }
}