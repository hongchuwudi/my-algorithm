// https://leetcode.com/problems/longest-valid-parentheses/
/**
 * 题目: 32. Longest Valid Parentheses
 * 类型: Stack
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int longestValidParentheses(String s) {
        int maxLen = 0;
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxLen = Math.max(maxLen, i - stack.peek());
                }
            }
        }
        return maxLen;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0032 {
    /**
     * 解决 Longest Valid Parentheses 问题
     * 算法思路: 使用栈，栈中存储上一个非法位置的索引，计算有效括号的最大长度
     * 时间复杂度: O(n)，空间复杂度: O(n)
     */
    public int solve(String s) {
        int maxLen = 0;
        Stack<Integer> stack = new Stack<>();
        stack.push(-1);
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();
                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxLen = Math.max(maxLen, i - stack.peek());
                }
            }
        }
        return maxLen;
    }

    public static void main(String[] args) {
        leetcode_0032 solution = new leetcode_0032();

        // 测试用例1: 基本情况
        // 输入: ")()())"
        // 预期输出: 4
        int result1 = solution.solve(")()())");
        System.out.println("测试1: " + result1);

        // 测试用例2: 空字符串
        // 输入: ""
        // 预期输出: 0
        int result2 = solution.solve("");
        System.out.println("测试2: " + result2);

        // 测试用例3: 全部有效
        // 输入: "(()())"
        // 预期输出: 6
        int result3 = solution.solve("(()())");
        System.out.println("测试3: " + result3);

        // 测试用例4: 全部左括号
        // 输入: "(((("
        // 预期输出: 0
        int result4 = solution.solve("((((");
        System.out.println("测试4: " + result4);

        // 测试用例5: 全部右括号
        // 输入: "))))"
        // 预期输出: 0
        int result5 = solution.solve("))))");
        System.out.println("测试5: " + result5);

        // 测试用例6: 有效在开头
        // 输入: "()()()"
        // 预期输出: 6
        int result6 = solution.solve("()()()");
        System.out.println("测试6: " + result6);

        // 测试用例7: 嵌套
        // 输入: "((()))"
        // 预期输出: 6
        int result7 = solution.solve("((()))");
        System.out.println("测试7: " + result7);

        // 测试用例8: 单个有效
        // 输入: "()"
        // 预期输出: 2
        int result8 = solution.solve("()");
        System.out.println("测试8: " + result8);
    }
}