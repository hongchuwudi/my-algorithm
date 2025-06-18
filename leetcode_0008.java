// https://leetcode.com/problems/string-to-integer-atoi/
/**
 * 题目: 8. String to Integer (atoi)
 * 类型: String
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int myAtoi(String s) {
        if (s == null || s.length() == 0) return 0;
        s = s.trim();
        if (s.length() == 0) return 0;
        int sign = 1;
        int index = 0;
        if (s.charAt(0) == '+' || s.charAt(0) == '-') {
            sign = s.charAt(0) == '+' ? 1 : -1;
            index++;
        }
        long result = 0;
        while (index < s.length() && Character.isDigit(s.charAt(index))) {
            result = result * 10 + (s.charAt(index) - '0');
            if (result * sign > Integer.MAX_VALUE) return Integer.MAX_VALUE;
            if (result * sign < Integer.MIN_VALUE) return Integer.MIN_VALUE;
            index++;
        }
        return (int) result * sign;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0008 {
    /**
     * 解决 String to Integer (atoi) 问题
     * 算法思路: 逐字符解析，处理空格、符号位和数字，注意溢出
     * 时间复杂度: O(n)，空间复杂度: O(1)
     */
    public int solve(String s) {
        if (s == null || s.length() == 0) return 0;
        s = s.trim();
        if (s.length() == 0) return 0;
        int sign = 1;
        int index = 0;
        if (s.charAt(0) == '+' || s.charAt(0) == '-') {
            sign = s.charAt(0) == '+' ? 1 : -1;
            index++;
        }
        long result = 0;
        while (index < s.length() && Character.isDigit(s.charAt(index))) {
            result = result * 10 + (s.charAt(index) - '0');
            if (result * sign > Integer.MAX_VALUE) return Integer.MAX_VALUE;
            if (result * sign < Integer.MIN_VALUE) return Integer.MIN_VALUE;
            index++;
        }
        return (int) result * sign;
    }

    public static void main(String[] args) {
        leetcode_0008 solution = new leetcode_0008();

        // 测试用例1: 基本情况
        // 输入: "42"
        // 预期输出: 42
        String s1 = "42";
        int result1 = solution.solve(s1);
        System.out.println("测试1: " + result1); // 42

        // 测试用例2: 带前导空格
        // 输入: "   -42"
        // 预期输出: -42
        String s2 = "   -42";
        int result2 = solution.solve(s2);
        System.out.println("测试2: " + result2); // -42

        // 测试用例3: 带额外字符
        // 输入: "4193 with words"
        // 预期输出: 4193
        String s3 = "4193 with words";
        int result3 = solution.solve(s3);
        System.out.println("测试3: " + result3); // 4193

        // 测试用例4: 溢出情况
        // 输入: "91283472332"
        // 预期输出: 2147483647
        String s4 = "91283472332";
        int result4 = solution.solve(s4);
        System.out.println("测试4: " + result4); // 2147483647

        // 测试用例5: 空字符串
        // 输入: ""
        // 预期输出: 0
        String s5 = "";
        int result5 = solution.solve(s5);
        System.out.println("测试5: " + result5); // 0

        // 测试用例6: 只有空格
        // 输入: "   "
        // 预期输出: 0
        String s6 = "   ";
        int result6 = solution.solve(s6);
        System.out.println("测试6: " + result6); // 0

        // 测试用例7: 正号
        // 输入: "+1"
        // 预期输出: 1
        String s7 = "+1";
        int result7 = solution.solve(s7);
        System.out.println("测试7: " + result7); // 1

        // 测试用例8: 负溢出
        // 输入: "-91283472332"
        // 预期输出: -2147483648
        String s8 = "-91283472332";
        int result8 = solution.solve(s8);
        System.out.println("测试8: " + result8); // -2147483648
    }
}