// https://leetcode.com/problems/valid-parentheses/
/**
 * 题目: 20. Valid Parentheses
 * 类型: Stack
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' && !stack.isEmpty() && stack.peek() == '(') {
                stack.pop();
            } else if (c == ']' && !stack.isEmpty() && stack.peek() == '[') {
                stack.pop();
            } else if (c == '}' && !stack.isEmpty() && stack.peek() == '{') {
                stack.pop();
            } else {
                return false;
            }
        }
        return stack.isEmpty();
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0020 {
    /**
     * 解决 Valid Parentheses 问题
     * 算法思路: 使用栈保存左括号，遇到右括号时检查是否匹配
     * 时间复杂度: O(n)，空间复杂度: O(n)
     */
    public boolean solve(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else if (c == ')' && !stack.isEmpty() && stack.peek() == '(') {
                stack.pop();
            } else if (c == ']' && !stack.isEmpty() && stack.peek() == '[') {
                stack.pop();
            } else if (c == '}' && !stack.isEmpty() && stack.peek() == '{') {
                stack.pop();
            } else {
                return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        leetcode_0020 solution = new leetcode_0020();

        // 测试用例1: 基本情况
        // 输入: "()"
        // 预期输出: true
        String s1 = "()";
        boolean result1 = solution.solve(s1);
        System.out.println("测试1: " + result1); // true

        // 测试用例2: 嵌套括号
        // 输入: "()[]{}"
        // 预期输出: true
        String s2 = "()[]{}";
        boolean result2 = solution.solve(s2);
        System.out.println("测试2: " + result2); // true

        // 测试用例3: 不匹配
        // 输入: "(]"
        // 预期输出: false
        String s3 = "(]";
        boolean result3 = solution.solve(s3);
        System.out.println("测试3: " + result3); // false

        // 测试用例4: 复杂嵌套
        // 输入: "([{}])"
        // 预期输出: true
        String s4 = "([{}])";
        boolean result4 = solution.solve(s4);
        System.out.println("测试4: " + result4); // true

        // 测试用例5: 空字符串
        // 输入: ""
        // 预期输出: true
        String s5 = "";
        boolean result5 = solution.solve(s5);
        System.out.println("测试5: " + result5); // true

        // 测试用例6: 只有左括号
        // 输入: "(((("
        // 预期输出: false
        String s6 = "((((";
        boolean result6 = solution.solve(s6);
        System.out.println("测试6: " + result6); // false

        // 测试用例7: 交错括号
        // 输入: "([)]"
        // 预期输出: false
        String s7 = "([)]";
        boolean result7 = solution.solve(s7);
        System.out.println("测试7: " + result7); // false

        // 测试用例8: 单个右括号
        // 输入: "}"
        // 预期输出: false
        String s8 = "}";
        boolean result8 = solution.solve(s8);
        System.out.println("测试8: " + result8); // false
    }
}