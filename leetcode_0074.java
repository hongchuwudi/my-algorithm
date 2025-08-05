import java.util.*;

public class leetcode_0074 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        int[][] matrix1 = {
            {1, 3, 5, 7},
            {10, 11, 16, 20},
            {23, 30, 34, 60}
        };
        System.out.println("Test 1: matrix=[[1,3,5,7],[10,11,16,20],[23,30,34,60]], target=3");
        System.out.println(solution.searchMatrix(matrix1, 3));
        
        // 测试用例2: 不存在的目标
        System.out.println("Test 2: matrix=[[1,3,5,7],[10,11,16,20],[23,30,34,60]], target=13");
        System.out.println(solution.searchMatrix(matrix1, 13));
        
        // 测试用例3: 边界值
        System.out.println("Test 3: matrix=[[1,3,5,7],[10,11,16,20],[23,30,34,60]], target=60");
        System.out.println(solution.searchMatrix(matrix1, 60));
        
        // 测试用例4: 单行
        int[][] matrix4 = {{1, 3, 5, 7, 9}};
        System.out.println("Test 4: matrix=[[1,3,5,7,9]], target=5");
        System.out.println(solution.searchMatrix(matrix4, 5));
        
        // 测试用例5: 单列
        int[][] matrix5 = {{1}, {3}, {5}, {7}};
        System.out.println("Test 5: matrix=[[1],[3],[5],[7]], target=3");
        System.out.println(solution.searchMatrix(matrix5, 3));
    }
}

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }
        
        int m = matrix.length;
        int n = matrix[0].length;
        int left = 0;
        int right = m * n - 1;
        
        // 二分查找
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midValue = matrix[mid / n][mid % n];
            
            if (midValue == target) {
                return true;
            } else if (midValue < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return false;
    }
}

// 提交答案
class Submission1 {
    public boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }
        int m = matrix.length;
        int n = matrix[0].length;
        int left = 0;
        int right = m * n - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midValue = matrix[mid / n][mid % n];
            if (midValue == target) {
                return true;
            } else if (midValue < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return false;
    }
}