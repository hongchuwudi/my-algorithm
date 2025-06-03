// https://leetcode.com/problems/two-sum/
/**
 * 题目: 1. Two Sum
 * 类型: Array
 */

import java.util.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0001 {
    /**
     * 解决 Two Sum 问题
     * 算法思路: 使用哈希表存储已遍历的元素及其索引，遍历时检查是否存在目标差值
     * 时间复杂度: O(n)，空间复杂度: O(n)
     */
    public int[] solve(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        leetcode_0001 solution = new leetcode_0001();

        // 测试用例1: 基本情况
        // 输入: nums = [2, 7, 11, 15], target = 9
        // 预期输出: [0, 1] (因为 nums[0] + nums[1] = 2 + 7 = 9)
        int[] nums1 = {2, 7, 11, 15};
        int target1 = 9;
        int[] result1 = solution.solve(nums1, target1);
        System.out.println("测试1: " + Arrays.toString(result1)); // [0, 1]

        // 测试用例2: 不同位置
        // 输入: nums = [3, 2, 4], target = 6
        // 预期输出: [1, 2] (因为 nums[1] + nums[2] = 2 + 4 = 6)
        int[] nums2 = {3, 2, 4};
        int target2 = 6;
        int[] result2 = solution.solve(nums2, target2);
        System.out.println("测试2: " + Arrays.toString(result2)); // [1, 2]

        // 测试用例3: 相同元素
        // 输入: nums = [3, 3], target = 6
        // 预期输出: [0, 1]
        int[] nums3 = {3, 3};
        int target3 = 6;
        int[] result3 = solution.solve(nums3, target3);
        System.out.println("测试3: " + Arrays.toString(result3)); // [0, 1]

        // 测试用例4: 负数
        // 输入: nums = [-1, -2, -3, -4, -5], target = -8
        // 预期输出: [2, 4] (因为 -3 + -5 = -8)
        int[] nums4 = {-1, -2, -3, -4, -5};
        int target4 = -8;
        int[] result4 = solution.solve(nums4, target4);
        System.out.println("测试4: " + Arrays.toString(result4)); // [2, 4]

        // 测试用例5: 大数组
        // 输入: nums = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10], target = 15
        // 预期输出: [4, 10] (因为 5 + 10 = 15)
        int[] nums5 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int target5 = 15;
        int[] result5 = solution.solve(nums5, target5);
        System.out.println("测试5: " + Arrays.toString(result5)); // [4, 9]
    }
}