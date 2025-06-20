// https://leetcode.com/problems/integer-to-roman/
/**
 * 题目: 12. Integer to Roman
 * 类型: Math
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public String intToRoman(int num) {
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            while (num >= values[i]) {
                sb.append(symbols[i]);
                num -= values[i];
            }
        }
        return sb.toString();
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0012 {
    /**
     * 解决 Integer to Roman 问题
     * 算法思路: 贪心算法，从最大面值开始逐个处理
     * 时间复杂度: O(1)，空间复杂度: O(1)
     */
    public String solve(int num) {
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            while (num >= values[i]) {
                sb.append(symbols[i]);
                num -= values[i];
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        leetcode_0012 solution = new leetcode_0012();

        // 测试用例1: 基本情况
        // 输入: 3
        // 预期输出: "III"
        int num1 = 3;
        String result1 = solution.solve(num1);
        System.out.println("测试1: " + result1); // "III"

        // 测试用例2: 特殊情况4
        // 输入: 4
        // 预期输出: "IV"
        int num2 = 4;
        String result2 = solution.solve(num2);
        System.out.println("测试2: " + result2); // "IV"

        // 测试用例3: 特殊情况9
        // 输入: 9
        // 预期输出: "IX"
        int num3 = 9;
        String result3 = solution.solve(num3);
        System.out.println("测试3: " + result3); // "IX"

        // 测试用例4: 基本情况58
        // 输入: 58
        // 预期输出: "LVIII"
        int num4 = 58;
        String result4 = solution.solve(num4);
        System.out.println("测试4: " + result4); // "LVIII"

        // 测试用例5: 最大值1994
        // 输入: 1994
        // 预期输出: "MCMXCIV"
        int num5 = 1994;
        String result5 = solution.solve(num5);
        System.out.println("测试5: " + result5); // "MCMXCIV"

        // 测试用例6: 1000
        // 输入: 1000
        // 预期输出: "M"
        int num6 = 1000;
        String result6 = solution.solve(num6);
        System.out.println("测试6: " + result6); // "M"

        // 测试用例7: 3999
        // 输入: 3999
        // 预期输出: "MMMCMXCIX"
        int num7 = 3999;
        String result7 = solution.solve(num7);
        System.out.println("测试7: " + result7); // "MMMCMXCIX"
    }
}