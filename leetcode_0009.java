// https://leetcode.com/problems/palindrome-number/
/**
 * 题目: 9. Palindrome Number
 * 类型: Math
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public boolean isPalindrome(int x) {
        if (x < 0) return false;
        int reversed = 0;
        int original = x;
        while (x > 0) {
            reversed = reversed * 10 + x % 10;
            x /= 10;
        }
        return reversed == original;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0009 {
    /**
     * 解决 Palindrome Number 问题
     * 算法思路: 反转数字并比较，注意负数不是回文数
     * 时间复杂度: O(log10(n))，空间复杂度: O(1)
     */
    public boolean solve(int x) {
        if (x < 0) return false;
        int reversed = 0;
        int original = x;
        while (x > 0) {
            reversed = reversed * 10 + x % 10;
            x /= 10;
        }
        return reversed == original;
    }

    public static void main(String[] args) {
        leetcode_0009 solution = new leetcode_0009();

        // 测试用例1: 基本回文数
        // 输入: 121
        // 预期输出: true
        int x1 = 121;
        boolean result1 = solution.solve(x1);
        System.out.println("测试1: " + result1); // true

        // 测试用例2: 负数不是回文
        // 输入: -121
        // 预期输出: false
        int x2 = -121;
        boolean result2 = solution.solve(x2);
        System.out.println("测试2: " + result2); // false

        // 测试用例3: 末尾有0
        // 输入: 10
        // 预期输出: false
        int x3 = 10;
        boolean result3 = solution.solve(x3);
        System.out.println("测试3: " + result3); // false

        // 测试用例4: 单个数字
        // 输入: 0
        // 预期输出: true
        int x4 = 0;
        boolean result4 = solution.solve(x4);
        System.out.println("测试4: " + result4); // true

        // 测试用例5: 大回文数
        // 输入: 123454321
        // 预期输出: true
        int x5 = 123454321;
        boolean result5 = solution.solve(x5);
        System.out.println("测试5: " + result5); // true

        // 测试用例6: 非回文数
        // 输入: 123
        // 预期输出: false
        int x6 = 123;
        boolean result6 = solution.solve(x6);
        System.out.println("测试6: " + result6); // false
    }
}