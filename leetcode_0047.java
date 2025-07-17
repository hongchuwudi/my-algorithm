// https://leetcode.com/problems/permutations-ii/
/**
 * 题目: 47. Permutations II
 * 类型: Backtracking
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(result, new ArrayList<>(), nums, new boolean[nums.length]);
        return result;
    }

    private void backtrack(List<List<Integer>> result, List<Integer> current, int[] nums, boolean[] used) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i] || (i > 0 && nums[i] == nums[i - 1] && !used[i - 1])) continue;
            used[i] = true;
            current.add(nums[i]);
            backtrack(result, current, nums, used);
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0047 {
    /**
     * 解决 Permutations II 问题
     * 算法思路: 回溯法，排序后通过used数组和剪枝条件避免重复排列
     * 剪枝条件: 如果当前元素与前一个相同，且前一个未被使用，则跳过
     * 时间复杂度: O(n!*n)，空间复杂度: O(n)
     */
    public List<List<Integer>> solve(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(result, new ArrayList<>(), nums, new boolean[nums.length]);
        return result;
    }

    private void backtrack(List<List<Integer>> result, List<Integer> current, int[] nums, boolean[] used) {
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i] || (i > 0 && nums[i] == nums[i - 1] && !used[i - 1])) continue;
            used[i] = true;
            current.add(nums[i]);
            backtrack(result, current, nums, used);
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        leetcode_0047 solution = new leetcode_0047();

        // 测试用例1: 基本情况
        // 输入: [1,1,2]
        // 预期输出: [[1,1,2],[1,2,1],[2,1,1]]
        List<List<Integer>> result1 = solution.solve(new int[]{1, 1, 2});
        System.out.println("测试1: " + result1);

        // 测试用例2: 无重复
        // 输入: [1,2,3]
        // 预期输出: 6个排列
        List<List<Integer>> result2 = solution.solve(new int[]{1, 2, 3});
        System.out.println("测试2: " + result2);

        // 测试用例3: 全部相同
        // 输入: [1,1,1,1]
        // 预期输出: 1个排列
        List<List<Integer>> result3 = solution.solve(new int[]{1, 1, 1, 1});
        System.out.println("测试3: " + result3);

        // 测试用例4: 两个重复
        // 输入: [1,1,1,2,2]
        // 预期输出: 多个排列
        List<List<Integer>> result4 = solution.solve(new int[]{1, 1, 1, 2, 2});
        System.out.println("测试4: 排列数量 = " + result4.size());

        // 测试用例5: 单个元素
        // 输入: [1]
        // 预期输出: [[1]]
        List<List<Integer>> result5 = solution.solve(new int[]{1});
        System.out.println("测试5: " + result5);

        // 测试用例6: 两个元素相同
        // 输入: [1,1]
        // 预期输出: [[1,1]]
        List<List<Integer>> result6 = solution.solve(new int[]{1, 1});
        System.out.println("测试6: " + result6);

        // 测试用例7: 三个元素两个重复
        // 输入: [1,2,2]
        // 预期输出: 3个排列
        List<List<Integer>> result7 = solution.solve(new int[]{1, 2, 2});
        System.out.println("测试7: " + result7);
    }
}