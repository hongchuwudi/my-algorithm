// https://leetcode.com/problems/container-with-most-water/
/**
 * 题目: 11. Container With Most Water
 * 类型: Two Pointers
 */

import java.util.*;
import java.io.*;



/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1;
        int maxArea = 0;
        while (left < right) {
            int h = Math.min(height[left], height[right]);
            maxArea = Math.max(maxArea, h * (right - left));
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0011 {
    /**
     * 解决 Container With Most Water 问题
     * 算法思路: 双指针从两端向中间移动，每次移动较短的那条边
     * 时间复杂度: O(n)，空间复杂度: O(1)
     */
    public int solve(int[] height) {
        int left = 0, right = height.length - 1;
        int maxArea = 0;
        while (left < right) {
            int h = Math.min(height[left], height[right]);
            maxArea = Math.max(maxArea, h * (right - left));
            if (height[left] < height[right]) left++;
            else right--;
        }
        return maxArea;
    }

    public static void main(String[] args) {
        leetcode_0011 solution = new leetcode_0011();

        // 测试用例1: 基本情况
        // 输入: [1,8,6,2,5,4,8,3,7]
        // 预期输出: 49
        int[] height1 = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int result1 = solution.solve(height1);
        System.out.println("测试1: " + result1); // 49

        // 测试用例2: 两根柱子
        // 输入: [1,1]
        // 预期输出: 1
        int[] height2 = {1, 1};
        int result2 = solution.solve(height2);
        System.out.println("测试2: " + result2); // 1

        // 测试用例3: 递增序列
        // 输入: [1,2,3,4,5]
        // 预期输出: 6
        int[] height3 = {1, 2, 3, 4, 5};
        int result3 = solution.solve(height3);
        System.out.println("测试3: " + result3); // 6

        // 测试用例4: 递减序列
        // 输入: [5,4,3,2,1]
        // 预期输出: 6
        int[] height4 = {5, 4, 3, 2, 1};
        int result4 = solution.solve(height4);
        System.out.println("测试4: " + result4); // 6

        // 测试用例5: 全相同高度
        // 输入: [3,3,3,3,3]
        // 预期输出: 12
        int[] height5 = {3, 3, 3, 3, 3};
        int result5 = solution.solve(height5);
        System.out.println("测试5: " + result5); // 12

        // 测试用例6: 单个柱子
        // 输入: [1]
        // 预期输出: 0
        int[] height6 = {1};
        int result6 = solution.solve(height6);
        System.out.println("测试6: " + result6); // 0
    }
}