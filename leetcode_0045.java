// https://leetcode.com/problems/jump-game-ii/
/**
 * 题目: 45. Jump Game II
 * 类型: Greedy
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int jump(int[] nums) {
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }
        return jumps;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0045 {
    /**
     * 解决 Jump Game II 问题
     * 算法思路: 贪心算法，在每一步能跳到的范围内，选择能跳到最远的下一步
     * 时间复杂度: O(n)，空间复杂度: O(1)
     */
    public int solve(int[] nums) {
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }
        return jumps;
    }

    public static void main(String[] args) {
        leetcode_0045 solution = new leetcode_0045();

        // 测试用例1: 基本情况
        // 输入: [2,3,1,1,4]
        // 预期输出: 2
        int result1 = solution.solve(new int[]{2, 3, 1, 1, 4});
        System.out.println("测试1: " + result1);

        // 测试用例2: 一步一步跳
        // 输入: [1,1,1,1,1]
        // 预期输出: 4
        int result2 = solution.solve(new int[]{1, 1, 1, 1, 1});
        System.out.println("测试2: " + result2);

        // 测试用例3: 一次到位
        // 输入: [2,1,1,1,1]
        // 预期输出: 1
        int result3 = solution.solve(new int[]{2, 1, 1, 1, 1});
        System.out.println("测试3: " + result3);

        // 测试用例4: 单个元素
        // 输入: [0]
        // 预期输出: 0
        int result4 = solution.solve(new int[]{0});
        System.out.println("测试4: " + result4);

        // 测试用例5: 两个元素
        // 输入: [2,1]
        // 预期输出: 1
        int result5 = solution.solve(new int[]{2, 1});
        System.out.println("测试5: " + result5);

        // 测试用例6: 从开头能跳最远
        // 输入: [3,2,1,1,4]
        // 预期输出: 2
        int result6 = solution.solve(new int[]{3, 2, 1, 1, 4});
        System.out.println("测试6: " + result6);

        // 测试用例7: 递增跳跃
        // 输入: [1,2,3,4,5]
        // 预期输出: 4
        int result7 = solution.solve(new int[]{1, 2, 3, 4, 5});
        System.out.println("测试7: " + result7);

        // 测试用例8: 大跳跃
        // 输入: [1,3,5,8,9,3,2,1,2,1]
        // 预期输出: 3
        int result8 = solution.solve(new int[]{1, 3, 5, 8, 9, 3, 2, 1, 2, 1});
        System.out.println("测试8: " + result8);
    }
}