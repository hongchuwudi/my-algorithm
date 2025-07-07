// https://leetcode.com/problems/search-insert-position/
/**
 * 题目: 35. Search Insert Position
 * 类型: Binary Search
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int searchInsert(int[] nums, int target) {
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0035 {
    /**
     * 解决 Search Insert Position 问题
     * 算法思路: 二分查找变形，找到第一个大于等于目标值的位置
     * 时间复杂度: O(log n)，空间复杂度: O(1)
     */
    public int solve(int[] nums, int target) {
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        leetcode_0035 solution = new leetcode_0035();

        // 测试用例1: 基本情况
        // 输入: [1,3,5,6], target = 5
        // 预期输出: 2
        int result1 = solution.solve(new int[]{1, 3, 5, 6}, 5);
        System.out.println("测试1: " + result1);

        // 测试用例2: 插入到末尾
        // 输入: [1,3,5,6], target = 7
        // 预期输出: 4
        int result2 = solution.solve(new int[]{1, 3, 5, 6}, 7);
        System.out.println("测试2: " + result2);

        // 测试用例3: 插入到开头
        // 输入: [1,3,5,6], target = 0
        // 预期输出: 0
        int result3 = solution.solve(new int[]{1, 3, 5, 6}, 0);
        System.out.println("测试3: " + result3);

        // 测试用例4: 中间插入
        // 输入: [1,3,5,6], target = 2
        // 预期输出: 1
        int result4 = solution.solve(new int[]{1, 3, 5, 6}, 2);
        System.out.println("测试4: " + result4);

        // 测试用例5: 单个元素匹配
        // 输入: [1], target = 1
        // 预期输出: 0
        int result5 = solution.solve(new int[]{1}, 1);
        System.out.println("测试5: " + result5);

        // 测试用例6: 单个元素插入
        // 输入: [1], target = 2
        // 预期输出: 1
        int result6 = solution.solve(new int[]{1}, 2);
        System.out.println("测试6: " + result6);

        // 测试用例7: 空数组
        // 输入: [], target = 1
        // 预期输出: 0
        int result7 = solution.solve(new int[]{}, 1);
        System.out.println("测试7: " + result7);

        // 测试用例8: 两个元素
        // 输入: [1,3], target = 2
        // 预期输出: 1
        int result8 = solution.solve(new int[]{1, 3}, 2);
        System.out.println("测试8: " + result8);
    }
}