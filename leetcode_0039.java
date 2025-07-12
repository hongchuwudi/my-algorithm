// https://leetcode.com/problems/combination-sum/
/**
 * 题目: 39. Combination Sum
 * 类型: Backtracking
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(result, new ArrayList<>(), candidates, target, 0);
        return result;
    }

    private void backtrack(List<List<Integer>> result, List<Integer> current, int[] candidates, int target, int start) {
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < candidates.length && candidates[i] <= target; i++) {
            current.add(candidates[i]);
            backtrack(result, current, candidates, target - candidates[i], i);
            current.remove(current.size() - 1);
        }
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0039 {
    /**
     * 解决 Combination Sum 问题
     * 算法思路: 回溯法，先排序以支持剪枝，每次可以从当前位置或之后继续选择（因为可以重复使用元素）
     * 时间复杂度: O(n * 2^n)，空间复杂度: O(target / min(candidates))
     */
    public List<List<Integer>> solve(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(result, new ArrayList<>(), candidates, target, 0);
        return result;
    }

    private void backtrack(List<List<Integer>> result, List<Integer> current, int[] candidates, int target, int start) {
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i < candidates.length && candidates[i] <= target; i++) {
            current.add(candidates[i]);
            backtrack(result, current, candidates, target - candidates[i], i);
            current.remove(current.size() - 1);
        }
    }

    public static void main(String[] args) {
        leetcode_0039 solution = new leetcode_0039();

        // 测试用例1: 基本情况
        // 输入: candidates = [2,3,6,7], target = 7
        // 预期输出: [[2,2,3],[7]]
        List<List<Integer>> result1 = solution.solve(new int[]{2, 3, 6, 7}, 7);
        System.out.println("测试1: " + result1);

        // 测试用例2: 无解
        // 输入: candidates = [2,3,5], target = 1
        // 预期输出: []
        List<List<Integer>> result2 = solution.solve(new int[]{2, 3, 5}, 1);
        System.out.println("测试2: " + result2);

        // 测试用例3: 单个元素
        // 输入: candidates = [2], target = 4
        // 预期输出: [[2,2]]
        List<List<Integer>> result3 = solution.solve(new int[]{2}, 4);
        System.out.println("测试3: " + result3);

        // 测试用例4: 目标为0
        // 输入: candidates = [1,2], target = 0
        // 预期输出: [[]]
        List<List<Integer>> result4 = solution.solve(new int[]{1, 2}, 0);
        System.out.println("测试4: " + result4);

        // 测试用例5: 多个解
        // 输入: candidates = [2,3,5], target = 8
        // 预期输出: [[2,2,2,2],[2,3,3],[3,5]]
        List<List<Integer>> result5 = solution.solve(new int[]{2, 3, 5}, 8);
        System.out.println("测试5: " + result5);

        // 测试用例6: 包含1
        // 输入: candidates = [1], target = 1
        // 预期输出: [[1]]
        List<List<Integer>> result6 = solution.solve(new int[]{1}, 1);
        System.out.println("测试6: " + result6);

        // 测试用例7: 目标为7
        // 输入: candidates = [2,7,6,3,5], target = 7
        // 预期输出: 多种组合
        List<List<Integer>> result7 = solution.solve(new int[]{2, 7, 6, 3, 5}, 7);
        System.out.println("测试7: " + result7);
    }
}