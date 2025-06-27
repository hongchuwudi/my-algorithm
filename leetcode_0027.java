// https://leetcode.com/problems/remove-element/
/**
 * 题目: 27. Remove Element
 * 类型: Array
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int removeElement(int[] nums, int val) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[count] = nums[i];
                count++;
            }
        }
        return count;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0027 {
    /**
     * 解决 Remove Element 问题
     * 算法思路: 双指针，将不等于val的元素移到数组前面
     * 时间复杂度: O(n)，空间复杂度: O(1)
     */
    public int solve(int[] nums, int val) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[count] = nums[i];
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        leetcode_0027 solution = new leetcode_0027();

        // 测试用例1: 基本情况
        // 输入: [3,2,2,3], val = 3
        // 预期输出: 2, nums = [2,2]
        int[] nums1 = {3, 2, 2, 3};
        int len1 = solution.solve(nums1, 3);
        System.out.println("测试1: 长度 = " + len1 + ", 数组 = " + Arrays.toString(nums1));

        // 测试用例2: 全是要删除的元素
        // 输入: [1,1,1,1], val = 1
        // 预期输出: 0
        int[] nums2 = {1, 1, 1, 1};
        int len2 = solution.solve(nums2, 1);
        System.out.println("测试2: 长度 = " + len2 + ", 数组 = " + Arrays.toString(nums2));

        // 测试用例3: 没有要删除的元素
        // 输入: [1,2,3,4], val = 5
        // 预期输出: 4
        int[] nums3 = {1, 2, 3, 4};
        int len3 = solution.solve(nums3, 5);
        System.out.println("测试3: 长度 = " + len3 + ", 数组 = " + Arrays.toString(nums3));

        // 测试用例4: 空数组
        // 输入: [], val = 1
        // 预期输出: 0
        int[] nums4 = {};
        int len4 = solution.solve(nums4, 1);
        System.out.println("测试4: 长度 = " + len4);

        // 测试用例5: 单个元素匹配
        // 输入: [1], val = 1
        // 预期输出: 0
        int[] nums5 = {1};
        int len5 = solution.solve(nums5, 1);
        System.out.println("测试5: 长度 = " + len5);

        // 测试用例6: 单个元素不匹配
        // 输入: [1], val = 2
        // 预期输出: 1
        int[] nums6 = {1};
        int len6 = solution.solve(nums6, 2);
        System.out.println("测试6: 长度 = " + len6 + ", 数组 = " + Arrays.toString(nums6));

        // 测试用例7: 混合情况
        // 输入: [1,2,3,2,4,2,5], val = 2
        // 预期输出: 3
        int[] nums7 = {1, 2, 3, 2, 4, 2, 5};
        int len7 = solution.solve(nums7, 2);
        System.out.println("测试7: 长度 = " + len7 + ", 数组 = " + Arrays.toString(nums7));
    }
}