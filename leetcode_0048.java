// https://leetcode.com/problems/rotate-image/
/**
 * 题目: 48. Rotate Image
 * 类型: Matrix
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n / 2; i++) {
            for (int j = 0; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[n - 1 - i][j];
                matrix[n - 1 - i][j] = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0048 {
    /**
     * 解决 Rotate Image 问题
     * 算法思路: 先上下翻转，再按主对角线翻转，等价于顺时针旋转90度
     * 时间复杂度: O(n^2)，空间复杂度: O(1)
     */
    public void solve(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n / 2; i++) {
            for (int j = 0; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[n - 1 - i][j];
                matrix[n - 1 - i][j] = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }

    private void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            System.out.println(Arrays.toString(matrix[i]));
        }
    }

    public static void main(String[] args) {
        leetcode_0048 solution = new leetcode_0048();

        // 测试用例1: 基本情况
        // 输入: [[1,2,3],[4,5,6],[7,8,9]]
        // 预期输出: [[7,4,1],[8,5,2],[9,6,3]]
        int[][] matrix1 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        solution.solve(matrix1);
        System.out.println("测试1:");
        solution.printMatrix(matrix1);

        // 测试用例2: 4x4矩阵
        // 输入: [[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]
        // 预期输出: [[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]
        int[][] matrix2 = {{5, 1, 9, 11}, {2, 4, 8, 10}, {13, 3, 6, 7}, {15, 14, 12, 16}};
        solution.solve(matrix2);
        System.out.println("\n测试2:");
        solution.printMatrix(matrix2);

        // 测试用例3: 2x2矩阵
        // 输入: [[1,2],[3,4]]
        // 预期输出: [[3,1],[4,2]]
        int[][] matrix3 = {{1, 2}, {3, 4}};
        solution.solve(matrix3);
        System.out.println("\n测试3:");
        solution.printMatrix(matrix3);

        // 测试用例4: 单元素
        // 输入: [[1]]
        // 预期输出: [[1]]
        int[][] matrix4 = {{1}};
        solution.solve(matrix4);
        System.out.println("\n测试4:");
        solution.printMatrix(matrix4);

        // 测试用例5: 相同元素
        // 输入: [[1,1],[1,1]]
        // 预期输出: [[1,1],[1,1]]
        int[][] matrix5 = {{1, 1}, {1, 1}};
        solution.solve(matrix5);
        System.out.println("\n测试5:");
        solution.printMatrix(matrix5);

        // 测试用例6: 5x5矩阵
        int[][] matrix6 = {
            {1,  2,  3,  4,  5},
            {6,  7,  8,  9,  10},
            {11, 12, 13, 14, 15},
            {16, 17, 18, 19, 20},
            {21, 22, 23, 24, 25}
        };
        solution.solve(matrix6);
        System.out.println("\n测试6:");
        solution.printMatrix(matrix6);
    }
}