// https://leetcode.com/problems/next-permutation/
/**
 * 题目: 31. Next Permutation
 * 类型: Array
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public void nextPermutation(int[] nums) {
        if (nums == null || nums.length <= 1) return;
        int i = nums.length - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) i--;
        if (i >= 0) {
            int j = nums.length - 1;
            while (j >= 0 && nums[j] <= nums[i]) j--;
            swap(nums, i, j);
        }
        reverse(nums, i + 1);
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private void reverse(int[] nums, int start) {
        int i = start, j = nums.length - 1;
        while (i < j) {
            swap(nums, i, j);
            i++;
            j--;
        }
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0031 {
    /**
     * 解决 Next Permutation 问题
     * 算法思路: 1) 从右向左找到第一个降序的位置i 2) 找到i右边最后一个大于nums[i]的位置j 3) 交换i和j 4) 反转i之后的元素
     * 时间复杂度: O(n)，空间复杂度: O(1)
     */
    public void solve(int[] nums) {
        if (nums == null || nums.length <= 1) return;
        int i = nums.length - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) i--;
        if (i >= 0) {
            int j = nums.length - 1;
            while (j >= 0 && nums[j] <= nums[i]) j--;
            swap(nums, i, j);
        }
        reverse(nums, i + 1);
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private void reverse(int[] nums, int start) {
        int i = start, j = nums.length - 1;
        while (i < j) {
            swap(nums, i, j);
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        leetcode_0031 solution = new leetcode_0031();

        // 测试用例1: 基本情况
        // 输入: [1,2,3]
        // 预期输出: [1,3,2]
        int[] nums1 = {1, 2, 3};
        solution.solve(nums1);
        System.out.println("测试1: " + Arrays.toString(nums1));

        // 测试用例2: 降序数组
        // 输入: [3,2,1]
        // 预期输出: [1,2,3]
        int[] nums2 = {3, 2, 1};
        solution.solve(nums2);
        System.out.println("测试2: " + Arrays.toString(nums2));

        // 测试用例3: 单个元素
        // 输入: [1]
        // 预期输出: [1]
        int[] nums3 = {1};
        solution.solve(nums3);
        System.out.println("测试3: " + Arrays.toString(nums3));

        // 测试用例4: 两个元素
        // 输入: [1,1]
        // 预期输出: [1,1]
        int[] nums4 = {1, 1};
        solution.solve(nums4);
        System.out.println("测试4: " + Arrays.toString(nums4));

        // 测试用例5: 部分降序
        // 输入: [1,5,1]
        // 预期输出: [5,1,1]
        int[] nums5 = {1, 5, 1};
        solution.solve(nums5);
        System.out.println("测试5: " + Arrays.toString(nums5));

        // 测试用例6: 包含重复
        // 输入: [1,2,3,6,5,4,3,2,1]
        // 预期输出: [1,2,4,1,2,3,3,5,6]
        int[] nums6 = {1, 2, 3, 6, 5, 4, 3, 2, 1};
        solution.solve(nums6);
        System.out.println("测试6: " + Arrays.toString(nums6));

        // 测试用例7: [1,3,2] -> [2,1,3]
        int[] nums7 = {1, 3, 2};
        solution.solve(nums7);
        System.out.println("测试7: " + Arrays.toString(nums7));
    }
}