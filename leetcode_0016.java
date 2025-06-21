// https://leetcode.com/problems/3sum-closest/
/**
 * 题目: 16. 3Sum Closest
 * 类型: Two Pointers
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int closest = nums[0] + nums[1] + nums[2];
        for (int i = 0; i < nums.length - 2; i++) {
            int left = i + 1, right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (Math.abs(sum - target) < Math.abs(closest - target)) {
                    closest = sum;
                }
                if (sum == target) {
                    return target;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return closest;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0016 {
    /**
     * 解决 3Sum Closest 问题
     * 算法思路: 排序后使用双指针，找最接近目标的三数之和
     * 时间复杂度: O(n^2)，空间复杂度: O(1)
     */
    public int solve(int[] nums, int target) {
        Arrays.sort(nums);
        int closest = nums[0] + nums[1] + nums[2];
        for (int i = 0; i < nums.length - 2; i++) {
            int left = i + 1, right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (Math.abs(sum - target) < Math.abs(closest - target)) {
                    closest = sum;
                }
                if (sum == target) {
                    return target;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return closest;
    }

    public static void main(String[] args) {
        leetcode_0016 solution = new leetcode_0016();

        // 测试用例1: 基本情况
        // 输入: nums = [-1,2,1,-4], target = 1
        // 预期输出: 2 (-1+2+1=2)
        int[] nums1 = {-1, 2, 1, -4};
        int target1 = 1;
        int result1 = solution.solve(nums1, target1);
        System.out.println("测试1: " + result1); // 2

        // 测试用例2: 精确匹配
        // 输入: nums = [0,0,0], target = 0
        // 预期输出: 0
        int[] nums2 = {0, 0, 0};
        int target2 = 0;
        int result2 = solution.solve(nums2, target2);
        System.out.println("测试2: " + result2); // 0

        // 测试用例3: 全为正数
        // 输入: nums = [1,1,1,0], target = -100
        // 预期输出: 2
        int[] nums3 = {1, 1, 1, 0};
        int target3 = -100;
        int result3 = solution.solve(nums3, target3);
        System.out.println("测试3: " + result3); // 2

        // 测试用例4: 负数目标
        // 输入: nums = [-3,-2,5,-1], target = -1
        // 预期输出: -2
        int[] nums4 = {-3, -2, 5, -1};
        int target4 = -1;
        int result4 = solution.solve(nums4, target4);
        System.out.println("测试4: " + result4); // -2

        // 测试用例5: 多个可能的答案
        // 输入: nums = [1,2,5,10,11], target = 12
        // 预期输出: 13 (10+2+1=13)
        int[] nums5 = {1, 2, 5, 10, 11};
        int target5 = 12;
        int result5 = solution.solve(nums5, target5);
        System.out.println("测试5: " + result5); // 13

        // 测试用例6: 小数组
        // 输入: nums = [-1,-1,-1,-1], target = 0
        // 预期输出: -3
        int[] nums6 = {-1, -1, -1, -1};
        int target6 = 0;
        int result6 = solution.solve(nums6, target6);
        System.out.println("测试6: " + result6); // -3
    }
}