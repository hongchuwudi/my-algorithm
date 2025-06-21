// https://leetcode.com/problems/4sum/
/**
 * 题目: 18. 4Sum
 * 类型: Two Pointers
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length < 4) return result;
        Arrays.sort(nums);
        int n = nums.length;
        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;
                int left = j + 1, right = n - 1;
                while (left < right) {
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];
                    if (sum == target) {
                        result.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        while (left < right && nums[left] == nums[left + 1]) left++;
                        while (left < right && nums[right] == nums[right - 1]) right--;
                        left++;
                        right--;
                    } else if (sum < target) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }
        return result;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0018 {
    /**
     * 解决 4Sum 问题
     * 算法思路: 排序后使用双层循环+双指针，注意去重
     * 时间复杂度: O(n^3)，空间复杂度: O(1)（不计结果空间）
     */
    public List<List<Integer>> solve(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length < 4) return result;
        Arrays.sort(nums);
        int n = nums.length;
        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;
                int left = j + 1, right = n - 1;
                while (left < right) {
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];
                    if (sum == target) {
                        result.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        while (left < right && nums[left] == nums[left + 1]) left++;
                        while (left < right && nums[right] == nums[right - 1]) right--;
                        left++;
                        right--;
                    } else if (sum < target) {
                        left++;
                    } else {
                        right--;
                    }
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        leetcode_0018 solution = new leetcode_0018();

        // 测试用例1: 基本情况
        // 输入: nums = [1,0,-1,0,-2,2], target = 0
        // 预期输出: [[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
        int[] nums1 = {1, 0, -1, 0, -2, 2};
        int target1 = 0;
        List<List<Integer>> result1 = solution.solve(nums1, target1);
        System.out.println("测试1: " + result1);

        // 测试用例2: 全为0
        // 输入: nums = [0,0,0,0], target = 0
        // 预期输出: [[0,0,0,0]]
        int[] nums2 = {0, 0, 0, 0};
        int target2 = 0;
        List<List<Integer>> result2 = solution.solve(nums2, target2);
        System.out.println("测试2: " + result2);

        // 测试用例3: 无解
        // 输入: nums = [1,2,3,4], target = 100
        // 预期输出: []
        int[] nums3 = {1, 2, 3, 4};
        int target3 = 100;
        List<List<Integer>> result3 = solution.solve(nums3, target3);
        System.out.println("测试3: " + result3);

        // 测试用例4: 负数目标
        // 输入: nums = [-1,-2,-3,-4], target = -10
        // 预期输出: [[-4,-3,-2,-1]]
        int[] nums4 = {-1, -2, -3, -4};
        int target4 = -10;
        List<List<Integer>> result4 = solution.solve(nums4, target4);
        System.out.println("测试4: " + result4);

        // 测试用例5: 重复数字
        // 输入: nums = [2,2,2,2], target = 8
        // 预期输出: [[2,2,2,2]]
        int[] nums5 = {2, 2, 2, 2};
        int target5 = 8;
        List<List<Integer>> result5 = solution.solve(nums5, target5);
        System.out.println("测试5: " + result5);

        // 测试用例6: 数组长度不足4
        // 输入: nums = [1,2,3], target = 6
        // 预期输出: []
        int[] nums6 = {1, 2, 3};
        int target6 = 6;
        List<List<Integer>> result6 = solution.solve(nums6, target6);
        System.out.println("测试6: " + result6);
    }
}