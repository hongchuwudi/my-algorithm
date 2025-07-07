// https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
/**
 * 题目: 34. Find First and Last Position of Element in Sorted Array
 * 类型: Binary Search
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int[] searchRange(int[] nums, int target) {
        int[] result = {-1, -1};
        result[0] = findFirst(nums, target);
        result[1] = findLast(nums, target);
        return result;
    }

    private int findFirst(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        int index = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] >= target) {
                if (nums[mid] == target) index = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return index;
    }

    private int findLast(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        int index = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] <= target) {
                if (nums[mid] == target) index = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return index;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0034 {
    /**
     * 解决 Find First and Last Position of Element in Sorted Array 问题
     * 算法思路: 两次二分查找，分别找目标值的第一次出现和最后一次出现位置
     * 时间复杂度: O(log n)，空间复杂度: O(1)
     */
    public int[] solve(int[] nums, int target) {
        int[] result = {-1, -1};
        result[0] = findFirst(nums, target);
        result[1] = findLast(nums, target);
        return result;
    }

    private int findFirst(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        int index = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] >= target) {
                if (nums[mid] == target) index = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return index;
    }

    private int findLast(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        int index = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] <= target) {
                if (nums[mid] == target) index = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return index;
    }

    public static void main(String[] args) {
        leetcode_0034 solution = new leetcode_0034();

        // 测试用例1: 基本情况
        // 输入: [5,7,7,8,8,10], target = 8
        // 预期输出: [3,4]
        int[] result1 = solution.solve(new int[]{5, 7, 7, 8, 8, 10}, 8);
        System.out.println("测试1: " + Arrays.toString(result1));

        // 测试用例2: 目标不存在
        // 输入: [5,7,7,8,8,10], target = 6
        // 预期输出: [-1,-1]
        int[] result2 = solution.solve(new int[]{5, 7, 7, 8, 8, 10}, 6);
        System.out.println("测试2: " + Arrays.toString(result2));

        // 测试用例3: 单个元素匹配
        // 输入: [1], target = 1
        // 预期输出: [0,0]
        int[] result3 = solution.solve(new int[]{1}, 1);
        System.out.println("测试3: " + Arrays.toString(result3));

        // 测试用例4: 所有元素相同
        // 输入: [1,1,1,1,1], target = 1
        // 预期输出: [0,4]
        int[] result4 = solution.solve(new int[]{1, 1, 1, 1, 1}, 1);
        System.out.println("测试4: " + Arrays.toString(result4));

        // 测试用例5: 空数组
        // 输入: [], target = 1
        // 预期输出: [-1,-1]
        int[] result5 = solution.solve(new int[]{}, 1);
        System.out.println("测试5: " + Arrays.toString(result5));

        // 测试用例6: 在开头
        // 输入: [1,2,3,4,5], target = 1
        // 预期输出: [0,0]
        int[] result6 = solution.solve(new int[]{1, 2, 3, 4, 5}, 1);
        System.out.println("测试6: " + Arrays.toString(result6));

        // 测试用例7: 在末尾
        // 输入: [1,2,3,4,5], target = 5
        // 预期输出: [4,4]
        int[] result7 = solution.solve(new int[]{1, 2, 3, 4, 5}, 5);
        System.out.println("测试7: " + Arrays.toString(result7));

        // 测试用例8: 两个元素
        // 输入: [1,2], target = 1
        // 预期输出: [0,0]
        int[] result8 = solution.solve(new int[]{1, 2}, 1);
        System.out.println("测试8: " + Arrays.toString(result8));
    }
}