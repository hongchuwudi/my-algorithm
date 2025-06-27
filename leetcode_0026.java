// https://leetcode.com/problems/remove-duplicates-from-sorted-array/
/**
 * 题目: 26. Remove Duplicates from Sorted Array
 * 类型: Array
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        int count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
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
public class leetcode_0026 {
    /**
     * 解决 Remove Duplicates from Sorted Array 问题
     * 算法思路: 双指针，快指针遍历，慢指针指向不重复元素的下一个位置
     * 时间复杂度: O(n)，空间复杂度: O(1)
     */
    public int solve(int[] nums) {
        if (nums.length == 0) return 0;
        int count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                nums[count] = nums[i];
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        leetcode_0026 solution = new leetcode_0026();

        // 测试用例1: 基本情况
        // 输入: [1,1,2]
        // 预期输出: 2, nums = [1,2]
        int[] nums1 = {1, 1, 2};
        int len1 = solution.solve(nums1);
        System.out.println("测试1: 长度 = " + len1 + ", 数组 = " + Arrays.toString(nums1));

        // 测试用例2: 全部相同
        // 输入: [1,1,1,1,1]
        // 预期输出: 1, nums = [1]
        int[] nums2 = {1, 1, 1, 1, 1};
        int len2 = solution.solve(nums2);
        System.out.println("测试2: 长度 = " + len2 + ", 数组 = " + Arrays.toString(nums2));

        // 测试用例3: 无重复
        // 输入: [1,2,3,4,5]
        // 预期输出: 5
        int[] nums3 = {1, 2, 3, 4, 5};
        int len3 = solution.solve(nums3);
        System.out.println("测试3: 长度 = " + len3 + ", 数组 = " + Arrays.toString(nums3));

        // 测试用例4: 空数组
        // 输入: []
        // 预期输出: 0
        int[] nums4 = {};
        int len4 = solution.solve(nums4);
        System.out.println("测试4: 长度 = " + len4);

        // 测试用例5: 单个元素
        // 输入: [1]
        // 预期输出: 1
        int[] nums5 = {1};
        int len5 = solution.solve(nums5);
        System.out.println("测试5: 长度 = " + len5 + ", 数组 = " + Arrays.toString(nums5));

        // 测试用例6: 两个不同元素
        // 输入: [1,2]
        // 预期输出: 2
        int[] nums6 = {1, 2};
        int len6 = solution.solve(nums6);
        System.out.println("测试6: 长度 = " + len6 + ", 数组 = " + Arrays.toString(nums6));

        // 测试用例7: 多个重复分组
        // 输入: [1,1,1,2,2,3,3,4,4,5]
        // 预期输出: 5
        int[] nums7 = {1, 1, 1, 2, 2, 3, 3, 4, 4, 5};
        int len7 = solution.solve(nums7);
        System.out.println("测试7: 长度 = " + len7 + ", 数组 = " + Arrays.toString(nums7));
    }
}