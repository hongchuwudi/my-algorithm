public class leetcode_0240 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[][] matrix1 = {
            {1, 4, 7, 11, 15},
            {2, 5, 8, 12, 19},
            {3, 6, 9, 16, 22},
            {10, 13, 14, 17, 24},
            {18, 21, 23, 26, 30}
        };
        int target1 = 5;
        System.out.println("输入: matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]], target = " + target1);
        System.out.println("输出: " + solution.searchMatrix(matrix1, target1));
        System.out.println();
        
        // 测试用例2: 目标值不存在
        int target2 = 20;
        System.out.println("输入: matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]], target = " + target2);
        System.out.println("输出: " + solution.searchMatrix(matrix1, target2));
        System.out.println();
        
        // 测试用例3: 空矩阵
        int[][] matrix3 = {};
        int target3 = 1;
        System.out.println("输入: matrix = [], target = " + target3);
        System.out.println("输出: " + solution.searchMatrix(matrix3, target3));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean searchMatrix(int[][] matrix, int target) {
            if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return false;
            int row = 0, col = matrix[0].length - 1;
            while (row < matrix.length && col >= 0) {
                if (matrix[row][col] == target) return true;
                if (matrix[row][col] > target) col--;
                else row++;
            }
            return false;
        }
    }
    
    // 解答
    static class Solution {
        public boolean searchMatrix(int[][] matrix, int target) {
            if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return false;
            // 从右上角开始搜索
            int row = 0, col = matrix[0].length - 1;
            while (row < matrix.length && col >= 0) {
                if (matrix[row][col] == target) return true;
                if (matrix[row][col] > target) col--; // 目标值在左边
                else row++; // 目标值在下面
            }
            return false;
        }
    }
}