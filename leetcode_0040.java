// https://leetcode.com/problems/combination-sum-ii/
/**
 * 题目: 40. Combination Sum II
 * 类型: Backtracking
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(result, new ArrayList<>(), candidates, target, 0, new boolean[candidates.length]);
        return result;
    }

    private void backtrack(List<List<Integer>> result, List<Integer> current, int[] candidates, int target, int start, boolean[] used) {
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < candidates.length && candidates[i] <= target; i++) {
            if (i > 0 && candidates[i] == candidates[i - 1] && !used[i - 1]) continue;
            current.add(candidates[i]);
            used[i] = true;
            backtrack(result, current, candidates, target - candidates[i], i + 1, used);
            used[i] = false;
            current.remove(current.size() - 1);
        }
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0040 {
    /**
     * 解决 Combination Sum II 问题
     * 算法思路: 回溯法，排序后通过used数组避免重复使用同一位置的元素，跳过相同值的重复组合
     * 时间复杂度: O(n * 2^n)，空间复杂度: O(n)
     */
    public List<List<Integer>> solve(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(result, new ArrayList<>(), candidates, target, 0, new boolean[candidates.length]);
        return result;
    }

    private void backtrack(List<List<Integer>> result, List<Integer> current, int[] candidates, int target, int start, boolean[] used) {
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < candidates.length && candidates[i] <= target; i++) {
            if (i > 0 && candidates[i] == candidates[i - 1] && !used[i - 1]) continue;
            current.add(candidates[i]);
            used[i] = true;
            backtrack(result, current, candidates, target - candidates[i], i + 1, used);
            used[i] = false;
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {
        leetcode_0040 solution = new leetcode_0040();

        // 测试用例1: 基本情况
        // 输入: candidates = [10,1,2,7,6,1,5], target = 8
        // 预期输出: [[1,1,6],[1,2,5],[1,7],[2,6]]
        List<List<Integer>> result1 = solution.solve(new int[]{10, 1, 2, 7, 6, 1, 5}, 8);
        System.out.println("测试1: " + result1);

        // 测试用例2: 无解
        // 输入: candidates = [2,3,5], target = 1
        // 预期输出: []
        List<List<Integer>> result2 = solution.solve(new int[]{2, 3, 5}, 1);
        System.out.println("测试2: " + result2);

        // 测试用例3: 全部相同
        // 输入: candidates = [1,1,1,1,1], target = 3
        // 预期输出: [[1,1,1]]
        List<List<Integer>> result3 = solution.solve(new int[]{1, 1, 1, 1, 1}, 3);
        System.out.println("测试3: " + result3);

        // 测试用例4: 目标为0
        // 输入: candidates = [1,2], target = 0
        // 预期输出: [[]]
        List<List<Integer>> result4 = solution.solve(new int[]{1, 2}, 0);
        System.out.println("测试4: " + result4);

        // 测试用例5: 包含重复元素
        // 输入: candidates = [1,1,1,1], target = 2
        // 预期输出: [[1,1]]
        List<List<Integer>> result5 = solution.solve(new int[]{1, 1, 1, 1}, 2);
        System.out.println("测试5: " + result5);

        // 测试用例6: 单个元素刚好
        // 输入: candidates = [2], target = 2
        // 预期输出: [[2]]
        List<List<Integer>> result6 = solution.solve(new int[]{2}, 2);
        System.out.println("测试6: " + result6);

        // 测试用例7: 大目标
        // 输入: candidates = [1,2,3,4,5,6,7,8,9,10], target = 10
        // 预期输出: 多种组合
        List<List<Integer>> result7 = solution.solve(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 10);
        System.out.println("测试7: " + result7);
    }
}