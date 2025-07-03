// https://leetcode.com/problems/search-in-rotated-sorted-array/
/**
 * 题目: 33. Search in Rotated Sorted Array
 * 类型: Binary Search
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0033 {
    /**
     * 解决 Search in Rotated Sorted Array 问题
     * 算法思路: 二分查找，通过判断哪一半是有序的来确定目标值所在的范围
     * 时间复杂度: O(log n)，空间复杂度: O(1)
     */
    public int solve(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        leetcode_0033 solution = new leetcode_0033();

        // 测试用例1: 基本情况
        // 输入: [4,5,6,7,0,1,2], target = 0
        // 预期输出: 4
        int result1 = solution.solve(new int[]{4, 5, 6, 7, 0, 1, 2}, 0);
        System.out.println("测试1: " + result1);

        // 测试用例2: 目标不存在
        // 输入: [4,5,6,7,0,1,2], target = 3
        // 预期输出: -1
        int result2 = solution.solve(new int[]{4, 5, 6, 7, 0, 1, 2}, 3);
        System.out.println("测试2: " + result2);

        // 测试用例3: 单个元素匹配
        // 输入: [1], target = 1
        // 预期输出: 0
        int result3 = solution.solve(new int[]{1}, 1);
        System.out.println("测试3: " + result3);

        // 测试用例4: 单个元素不匹配
        // 输入: [1], target = 2
        // 预期输出: -1
        int result4 = solution.solve(new int[]{1}, 2);
        System.out.println("测试4: " + result4);

        // 测试用例5: 未旋转的数组
        // 输入: [1,2,3,4,5], target = 3
        // 预期输出: 2
        int result5 = solution.solve(new int[]{1, 2, 3, 4, 5}, 3);
        System.out.println("测试5: " + result5);

        // 测试用例6: 找最小值
        // 输入: [4,5,6,7,0,1,2], target = 0
        // 预期输出: 4
        int result6 = solution.solve(new int[]{4, 5, 6, 7, 0, 1, 2}, 0);
        System.out.println("测试6: " + result6);

        // 测试用例7: 找最大值
        // 输入: [4,5,6,7,0,1,2], target = 7
        // 预期输出: 3
        int result7 = solution.solve(new int[]{4, 5, 6, 7, 0, 1, 2}, 7);
        System.out.println("测试7: " + result7);

        // 测试用例8: 两元素
        // 输入: [3,1], target = 1
        // 预期输出: 1
        int result8 = solution.solve(new int[]{3, 1}, 1);
        System.out.println("测试8: " + result8);
    }
}