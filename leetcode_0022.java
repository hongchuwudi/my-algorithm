// https://leetcode.com/problems/generate-parentheses/
/**
 * 题目: 22. Generate Parentheses
 * 类型: Backtracking
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(result, "", 0, 0, n);
        return result;
    }

    private void backtrack(List<String> result, String current, int open, int close, int n) {
        if (current.length() == n * 2) {
            result.add(current);
            return;
        }
        if (open < n) {
            backtrack(result, current + "(", open + 1, close, n);
        }
        if (close < open) {
            backtrack(result, current + ")", open, close + 1, n);
        }
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0022 {
    /**
     * 解决 Generate Parentheses 问题
     * 算法思路: 回溯法，当左括号数小于n时添加左括号，当右括号数小于左括号数时添加右括号
     * 时间复杂度: O(2^n)，空间复杂度: O(n)
     */
    public List<String> solve(int n) {
        List<String> result = new ArrayList<>();
        backtrack(result, "", 0, 0, n);
        return result;
    }

    private void backtrack(List<String> result, String current, int open, int close, int n) {
        if (current.length() == n * 2) {
            result.add(current);
            return;
        }
        if (open < n) {
            backtrack(result, current + "(", open + 1, close, n);
        }
        if (close < open) {
            backtrack(result, current + ")", open, close + 1, n);
        }
    }

    public static void main(String[] args) {
        leetcode_0022 solution = new leetcode_0022();

        // 测试用例1: n = 3
        // 输入: 3
        // 预期输出: ["((()))","(()())","(())()","()(())","()()()"]
        List<String> result1 = solution.solve(3);
        System.out.println("测试1: " + result1);

        // 测试用例2: n = 1
        // 输入: 1
        // 预期输出: ["()"]
        List<String> result2 = solution.solve(1);
        System.out.println("测试2: " + result2);

        // 测试用例3: n = 0
        // 输入: 0
        // 预期输出: [""]
        List<String> result3 = solution.solve(0);
        System.out.println("测试3: " + result3);

        // 测试用例4: n = 2
        // 输入: 2
        // 预期输出: ["(())","()()"]
        List<String> result4 = solution.solve(2);
        System.out.println("测试4: " + result4);

        // 测试用例5: n = 4
        // 输入: 4
        // 预期输出: 14种组合
        List<String> result5 = solution.solve(4);
        System.out.println("测试5: " + result5);

        // 测试用例6: 验证数量
        // 输入: 5
        // 预期输出: 42种组合
        List<String> result6 = solution.solve(5);
        System.out.println("测试6: 数量 = " + result6.size());
    }
}