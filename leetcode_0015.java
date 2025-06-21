// https://leetcode.com/problems/3sum/
/**
 * 题目: 15. 3Sum
 * 类型: Two Pointers
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int left = i + 1, right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0015 {
    /**
     * 解决 3Sum 问题
     * 算法思路: 排序后使用双指针，注意去重
     * 时间复杂度: O(n^2)，空间复杂度: O(1)（不计结果空间）
     */
    public List<List<Integer>> solve(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int left = i + 1, right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        leetcode_0015 solution = new leetcode_0015();

        // 测试用例1: 基本情况
        // 输入: [-1,0,1,2,-1,-4]
        // 预期输出: [[-1,-1,2],[-1,0,1]]
        int[] nums1 = {-1, 0, 1, 2, -1, -4};
        List<List<Integer>> result1 = solution.solve(nums1);
        System.out.println("测试1: " + result1);

        // 测试用例2: 全为0
        // 输入: [0,0,0,0]
        // 预期输出: [[0,0,0]]
        int[] nums2 = {0, 0, 0, 0};
        List<List<Integer>> result2 = solution.solve(nums2);
        System.out.println("测试2: " + result2);

        // 测试用例3: 无解
        // 输入: [1,2,3]
        // 预期输出: []
        int[] nums3 = {1, 2, 3};
        List<List<Integer>> result3 = solution.solve(nums3);
        System.out.println("测试3: " + result3);

        // 测试用例4: 有重复数字
        // 输入: [-2,0,0,2,2]
        // 预期输出: [[-2,0,2]]
        int[] nums4 = {-2, 0, 0, 2, 2};
        List<List<Integer>> result4 = solution.solve(nums4);
        System.out.println("测试4: " + result4);

        // 测试用例5: 全负数
        // 输入: [-3,-1,-1,-2]
        // 预期输出: [[-3,1,2]]
        int[] nums5 = {-3, -1, -1, -2};
        List<List<Integer>> result5 = solution.solve(nums5);
        System.out.println("测试5: " + result5);

        // 测试用例6: 空数组
        // 输入: []
        // 预期输出: []
        int[] nums6 = {};
        List<List<Integer>> result6 = solution.solve(nums6);
        System.out.println("测试6: " + result6);
    }
}