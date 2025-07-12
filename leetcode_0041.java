// https://leetcode.com/problems/first-missing-positive/
/**
 * 题目: 41. First Missing Positive
 * 类型: Array
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int temp = nums[nums[i] - 1];
                nums[nums[i] - 1] = nums[i];
                nums[i] = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) return i + 1;
        }
        return n + 1;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0041 {
    /**
     * 解决 First Missing Positive 问题
     * 算法思路: 将每个正数放到其值对应的位置（1放在index 0，2放在index 1...），然后再次遍历找到第一个不匹配的位置
     * 时间复杂度: O(n)，空间复杂度: O(1)
     */
    public int solve(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int temp = nums[nums[i] - 1];
                nums[nums[i] - 1] = nums[i];
                nums[i] = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) return i + 1;
        }
        return n + 1;
    }

    public static void main(String[] args) {
        leetcode_0041 solution = new leetcode_0041();

        // 测试用例1: 基本情况
        // 输入: [1,2,0]
        // 预期输出: 3
        int result1 = solution.solve(new int[]{1, 2, 0});
        System.out.println("测试1: " + result1);

        // 测试用例2: 基本情况
        // 输入: [3,4,-1,1]
        // 预期输出: 2
        int result2 = solution.solve(new int[]{3, 4, -1, 1});
        System.out.println("测试2: " + result2);

        // 测试用例3: 全部相同
        // 输入: [1,1,1,1]
        // 预期输出: 2
        int result3 = solution.solve(new int[]{1, 1, 1, 1});
        System.out.println("测试3: " + result3);

        // 测试用例4: 空数组
        // 输入: []
        // 预期输出: 1
        int result4 = solution.solve(new int[]{});
        System.out.println("测试4: " + result4);

        // 测试用例5: 单个元素
        // 输入: [1]
        // 预期输出: 2
        int result5 = solution.solve(new int[]{1});
        System.out.println("测试5: " + result5);

        // 测试用例6: 包含0和负数
        // 输入: [0, 2, 2, 1, 1]
        // 预期输出: 3
        int result6 = solution.solve(new int[]{0, 2, 2, 1, 1});
        System.out.println("测试6: " + result6);

        // 测试用例7: 连续正数
        // 输入: [1, 2, 3, 4, 5]
        // 预期输出: 6
        int result7 = solution.solve(new int[]{1, 2, 3, 4, 5});
        System.out.println("测试7: " + result7);

        // 测试用例8: 缺少1
        // 输入: [2]
        // 预期输出: 1
        int result8 = solution.solve(new int[]{2});
        System.out.println("测试8: " + result8);
    }
}