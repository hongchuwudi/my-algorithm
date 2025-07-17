// https://leetcode.com/problems/permutations/
/**
 * 题目: 46. Permutations
 * 类型: Backtracking
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), nums, new boolean[nums.length]);
        return result;
    }

    private void backtrack(List<List<Integer>> result, List<Integer> current, int[] nums, boolean[] used) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (!used[i]) {
                used[i] = true;
                current.add(nums[i]);
                backtrack(result, current, nums, used);
                current.remove(current.size() - 1);
                used[i] = false;
            }
        }
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0046 {
    /**
     * 解决 Permutations 问题
     * 算法思路: 回溯法，使用used数组标记已使用的元素，生成所有可能的排列
     * 时间复杂度: O(n!*n)，空间复杂度: O(n)
     */
    public List<List<Integer>> solve(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), nums, new boolean[nums.length]);
        return result;
    }

    private void backtrack(List<List<Integer>> result, List<Integer> current, int[] nums, boolean[] used) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (!used[i]) {
                used[i] = true;
                current.add(nums[i]);
                backtrack(result, current, nums, used);
                current.remove(current.size() - 1);
                used[i] = false;
            }
        }
    }

    public static void main(String[] args) {
        leetcode_0046 solution = new leetcode_0046();

        // 测试用例1: 基本情况
        // 输入: [1,2,3]
        // 预期输出: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
        List<List<Integer>> result1 = solution.solve(new int[]{1, 2, 3});
        System.out.println("测试1: " + result1);

        // 测试用例2: 单个元素
        // 输入: [1]
        // 预期输出: [[1]]
        List<List<Integer>> result2 = solution.solve(new int[]{1});
        System.out.println("测试2: " + result2);

        // 测试用例3: 两个元素
        // 输入: [1,2]
        // 预期输出: [[1,2],[2,1]]
        List<List<Integer>> result3 = solution.solve(new int[]{1, 2});
        System.out.println("测试3: " + result3);

        // 测试用例4: 三个相同元素（实际不同位置）
        // 输入: [1,1,1]
        // 预期输出: 6个排列
        List<List<Integer>> result4 = solution.solve(new int[]{1, 1, 1});
        System.out.println("测试4: " + result4);

        // 测试用例5: 包含0
        // 输入: [0,1]
        // 预期输出: [[0,1],[1,0]]
        List<List<Integer>> result5 = solution.solve(new int[]{0, 1});
        System.out.println("测试5: " + result5);

        // 测试用例6: 四个元素
        // 输入: [1,2,3,4]
        // 预期输出: 24个排列
        List<List<Integer>> result6 = solution.solve(new int[]{1, 2, 3, 4});
        System.out.println("测试6: 排列数量 = " + result6.size());

        // 测试用例7: 验证排列数量
        // 输入: [1,2,3,4,5]
        // 预期输出: 120个排列
        List<List<Integer>> result7 = solution.solve(new int[]{1, 2, 3, 4, 5});
        System.out.println("测试7: 排列数量 = " + result7.size());
    }
}