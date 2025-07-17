// https://leetcode.com/problems/powx-n/
/**
 * 题目: 50. Pow(x, n)
 * 类型: Math
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public double myPow(double x, int n) {
        if (n == 0) return 1;
        if (n < 0) {
            x = 1 / x;
            n = -n;
        }
        double result = 1;
        while (n > 0) {
            if (n % 2 == 1) {
                result *= x;
            }
            x *= x;
            n /= 2;
        }
        return result;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0050 {
    /**
     * 解决 Pow(x, n) 问题
     * 算法思路: 快速幂算法，将指数n转化为二进制表示，通过平方和乘积来高效计算
     * 时间复杂度: O(log n)，空间复杂度: O(1)
     */
    public double solve(double x, int n) {
        if (n == 0) return 1;
        if (n < 0) {
            x = 1 / x;
            n = -n;
        }
        double result = 1;
        while (n > 0) {
            if (n % 2 == 1) {
                result *= x;
            }
            x *= x;
            n /= 2;
        }
        return result;
    }

    public static void main(String[] args) {
        leetcode_0050 solution = new leetcode_0050();

        // 测试用例1: 基本情况
        // 输入: x = 2.00000, n = 10
        // 预期输出: 1024.00000
        double result1 = solution.solve(2.0, 10);
        System.out.println("测试1: " + result1);

        // 测试用例2: 负指数
        // 输入: x = 2.00000, n = -2
        // 预期输出: 0.25000
        double result2 = solution.solve(2.0, -2);
        System.out.println("测试2: " + result2);

        // 测试用例3: n = 0
        // 输入: x = 2.00000, n = 0
        // 预期输出: 1.00000
        double result3 = solution.solve(2.0, 0);
        System.out.println("测试3: " + result3);

        // 测试用例4: x = 1.00000
        // 输入: x = 1.00000, n = 2147483647
        // 预期输出: 1.00000
        double result4 = solution.solve(1.0, 2147483647);
        System.out.println("测试4: " + result4);

        // 测试用例5: x < 1
        // 输入: x = 0.50000, n = 3
        // 预期输出: 0.12500
        double result5 = solution.solve(0.5, 3);
        System.out.println("测试5: " + result5);

        // 测试用例6: 负数底
        // 输入: x = -1.00000, n = 2
        // 预期输出: 1.00000
        double result6 = solution.solve(-1.0, 2);
        System.out.println("测试6: " + result6);

        // 测试用例7: 负数底奇数指数
        // 输入: x = -1.00000, n = 3
        // 预期输出: -1.00000
        double result7 = solution.solve(-1.0, 3);
        System.out.println("测试7: " + result7);

        // 测试用例8: 大负指数
        // 输入: x = 2.00000, n = -2147483648
        // 预期输出: 0.00000
        double result8 = solution.solve(2.0, -2147483648);
        System.out.println("测试8: " + result8);
    }
}