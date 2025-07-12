// https://leetcode.com/problems/trapping-rain-water/
/**
 * 题目: 42. Trapping Rain Water
 * 类型: Two Pointers
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int trap(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int result = 0;
        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    result += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    result += rightMax - height[right];
                }
                right--;
            }
        }
        return result;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0042 {
    /**
     * 解决 Trapping Rain Water 问题
     * 算法思路: 双指针，从两端向中间遍历，维护左右最大高度，当前能接的水取决于较小的那一边
     * 时间复杂度: O(n)，空间复杂度: O(1)
     */
    public int solve(int[] height) {
        int left = 0, right = height.length - 1;
        int leftMax = 0, rightMax = 0;
        int result = 0;
        while (left < right) {
            if (height[left] < height[right]) {
                if (height[left] >= leftMax) {
                    leftMax = height[left];
                } else {
                    result += leftMax - height[left];
                }
                left++;
            } else {
                if (height[right] >= rightMax) {
                    rightMax = height[right];
                } else {
                    result += rightMax - height[right];
                }
                right--;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        leetcode_0042 solution = new leetcode_0042();

        // 测试用例1: 基本情况
        // 输入: [0,1,0,2,1,0,1,3,2,1,2,1]
        // 预期输出: 6
        int result1 = solution.solve(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1});
        System.out.println("测试1: " + result1);

        // 测试用例2: 全是0
        // 输入: [0,0,0,0]
        // 预期输出: 0
        int result2 = solution.solve(new int[]{0, 0, 0, 0});
        System.out.println("测试2: " + result2);

        // 测试用例3: 递增
        // 输入: [1,2,3,4,5]
        // 预期输出: 0
        int result3 = solution.solve(new int[]{1, 2, 3, 4, 5});
        System.out.println("测试3: " + result3);

        // 测试用例4: 递减
        // 输入: [5,4,3,2,1]
        // 预期输出: 0
        int result4 = solution.solve(new int[]{5, 4, 3, 2, 1});
        System.out.println("测试4: " + result4);

        // 测试用例5: 两边高中间低
        // 输入: [3,0,0,0,3]
        // 预期输出: 6
        int result5 = solution.solve(new int[]{3, 0, 0, 0, 3});
        System.out.println("测试5: " + result5);

        // 测试用例6: 波浪形
        // 输入: [2,0,2]
        // 预期输出: 2
        int result6 = solution.solve(new int[]{2, 0, 2});
        System.out.println("测试6: " + result6);

        // 测试用例7: 单个元素
        // 输入: [1]
        // 预期输出: 0
        int result7 = solution.solve(new int[]{1});
        System.out.println("测试7: " + result7);

        // 测试用例8: 两个元素
        // 输入: [1,0]
        // 预期输出: 0
        int result8 = solution.solve(new int[]{1, 0});
        System.out.println("测试8: " + result8);
    }
}