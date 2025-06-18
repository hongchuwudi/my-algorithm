// https://leetcode.com/problems/reverse-integer/
/**
 * 题目: 7. Reverse Integer
 * 类型: Math
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int reverse(int x) {
        int result = 0;
        while (x != 0) {
            int digit = x % 10;
            x /= 10;
            if (result > Integer.MAX_VALUE / 10 || (result == Integer.MAX_VALUE / 10 && digit > 7)) return 0;
            if (result < Integer.MIN_VALUE / 10 || (result == Integer.MIN_VALUE / 10 && digit < -8)) return 0;
            result = result * 10 + digit;
        }
        return result;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0007 {
    /**
     * 解决 Reverse Integer 问题
     * 算法思路: 逐位反转，注意溢出检查
     * 时间复杂度: O(log|x|)，空间复杂度: O(1)
     */
    public int solve(int x) {
        int result = 0;
        while (x != 0) {
            int digit = x % 10;
            x /= 10;
            if (result > Integer.MAX_VALUE / 10 || (result == Integer.MAX_VALUE / 10 && digit > 7)) return 0;
            if (result < Integer.MIN_VALUE / 10 || (result == Integer.MIN_VALUE / 10 && digit < -8)) return 0;
            result = result * 10 + digit;
        }
        return result;
    }

    public static void main(String[] args) {
        leetcode_0007 solution = new leetcode_0007();

        // 测试用例1: 基本情况
        // 输入: 123
        // 预期输出: 321
        int x1 = 123;
        int result1 = solution.solve(x1);
        System.out.println("测试1: " + result1); // 321

        // 测试用例2: 负数
        // 输入: -123
        // 预期输出: -321
        int x2 = -123;
        int result2 = solution.solve(x2);
        System.out.println("测试2: " + result2); // -321

        // 测试用例3: 末尾有0
        // 输入: 120
        // 预期输出: 21
        int x3 = 120;
        int result3 = solution.solve(x3);
        System.out.println("测试3: " + result3); // 21

        // 测试用例4: 溢出情况
        // 输入: 1534236469
        // 预期输出: 0
        int x4 = 1534236469;
        int result4 = solution.solve(x4);
        System.out.println("测试4: " + result4); // 0

        // 测试用例5: 负溢出
        // 输入: -2147483648 (会溢出)
        // 预期输出: 0
        int x5 = -2147483648;
        int result5 = solution.solve(x5);
        System.out.println("测试5: " + result5); // 0

        // 测试用例6: 0
        // 输入: 0
        // 预期输出: 0
        int x6 = 0;
        int result6 = solution.solve(x6);
        System.out.println("测试6: " + result6); // 0
    }
}