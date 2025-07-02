// https://leetcode.com/problems/divide-two-integers/
/**
 * 题目: 29. Divide Two Integers
 * 类型: Math
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) return Integer.MAX_VALUE;
        boolean negative = (dividend < 0) ^ (divisor < 0);
        long dividendAbs = Math.abs((long) dividend);
        long divisorAbs = Math.abs((long) divisor);
        int result = 0;
        while (dividendAbs >= divisorAbs) {
            long temp = divisorAbs;
            int shift = 0;
            while (dividendAbs >= (temp << 1)) {
                temp <<= 1;
                shift++;
            }
            dividendAbs -= temp;
            result += (1 << shift);
        }
        return negative ? -result : result;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0029 {
    /**
     * 解决 Divide Two Integers 问题
     * 算法思路: 使用位移实现除法，避免溢出和负数边界问题
     * 时间复杂度: O(log n)，空间复杂度: O(1)
     */
    public int solve(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) return Integer.MAX_VALUE;
        boolean negative = (dividend < 0) ^ (divisor < 0);
        long dividendAbs = Math.abs((long) dividend);
        long divisorAbs = Math.abs((long) divisor);
        int result = 0;
        while (dividendAbs >= divisorAbs) {
            long temp = divisorAbs;
            int shift = 0;
            while (dividendAbs >= (temp << 1)) {
                temp <<= 1;
                shift++;
            }
            dividendAbs -= temp;
            result += (1 << shift);
        }
        return negative ? -result : result;
    }

    public static void main(String[] args) {
        leetcode_0029 solution = new leetcode_0029();

        // 测试用例1: 基本情况
        // 输入: dividend = 10, divisor = 3
        // 预期输出: 3
        int result1 = solution.solve(10, 3);
        System.out.println("测试1: " + result1);

        // 测试用例2: 负数除法
        // 输入: dividend = -10, divisor = 3
        // 预期输出: -3
        int result2 = solution.solve(-10, 3);
        System.out.println("测试2: " + result2);

        // 测试用例3: 正数除法
        // 输入: dividend = -10, divisor = -3
        // 预期输出: 3
        int result3 = solution.solve(-10, -3);
        System.out.println("测试3: " + result3);

        // 测试用例4: 溢出边界
        // 输入: dividend = Integer.MIN_VALUE, divisor = -1
        // 预期输出: Integer.MAX_VALUE
        int result4 = solution.solve(Integer.MIN_VALUE, -1);
        System.out.println("测试4: " + result4);

        // 测试用例5: 商为0
        // 输入: dividend = 1, divisor = 2
        // 预期输出: 0
        int result5 = solution.solve(1, 2);
        System.out.println("测试5: " + result5);

        // 测试用例6: 大数除法
        // 输入: dividend = 100, divisor = 2
        // 预期输出: 50
        int result6 = solution.solve(100, 2);
        System.out.println("测试6: " + result6);

        // 测试用例7: 被除数为0
        // 输入: dividend = 0, divisor = 1
        // 预期输出: 0
        int result7 = solution.solve(0, 1);
        System.out.println("测试7: " + result7);

        // 测试用例8: 负溢出情况
        // 输入: dividend = -2147483648, divisor = 2
        // 预期输出: -1073741824
        int result8 = solution.solve(-2147483648, 2);
        System.out.println("测试8: " + result8);
    }
}