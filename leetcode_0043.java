// https://leetcode.com/problems/multiply-strings/
/**
 * 题目: 43. Multiply Strings
 * 类型: String
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) return "0";
        int m = num1.length(), n = num2.length();
        int[] result = new int[m + n];
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int mul = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
                int p1 = i + j, p2 = i + j + 1;
                int sum = mul + result[p2];
                result[p1] += sum / 10;
                result[p2] = sum % 10;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int num : result) {
            if (sb.length() != 0 || num != 0) sb.append(num);
        }
        return sb.length() == 0 ? "0" : sb.toString();
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0043 {
    /**
     * 解决 Multiply Strings 问题
     * 算法思路: 模拟竖式乘法，按位相乘并处理进位，结果数组长度最多为m+n
     * 时间复杂度: O(m*n)，空间复杂度: O(m+n)
     */
    public String solve(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) return "0";
        int m = num1.length(), n = num2.length();
        int[] result = new int[m + n];
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int mul = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
                int p1 = i + j, p2 = i + j + 1;
                int sum = mul + result[p2];
                result[p1] += sum / 10;
                result[p2] = sum % 10;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int num : result) {
            if (sb.length() != 0 || num != 0) sb.append(num);
        }
        return sb.length() == 0 ? "0" : sb.toString();
    }

    public static void main(String[] args) {
        leetcode_0043 solution = new leetcode_0043();

        // 测试用例1: 基本情况
        // 输入: num1 = "2", num2 = "3"
        // 预期输出: "6"
        String result1 = solution.solve("2", "3");
        System.out.println("测试1: " + result1);

        // 测试用例2: 大数相乘
        // 输入: num1 = "123", num2 = "456"
        // 预期输出: "56088"
        String result2 = solution.solve("123", "456");
        System.out.println("测试2: " + result2);

        // 测试用例3: 包含0
        // 输入: num1 = "123", num2 = "0"
        // 预期输出: "0"
        String result3 = solution.solve("123", "0");
        System.out.println("测试3: " + result3);

        // 测试用例4: 包含1
        // 输入: num1 = "123", num2 = "1"
        // 预期输出: "123"
        String result4 = solution.solve("123", "1");
        System.out.println("测试4: " + result4);

        // 测试用例5: 大数相乘
        // 输入: num1 = "999", num2 = "999"
        // 预期输出: "998001"
        String result5 = solution.solve("999", "999");
        System.out.println("测试5: " + result5);

        // 测试用例6: 单个数字
        // 输入: num1 = "5", num2 = "5"
        // 预期输出: "25"
        String result6 = solution.solve("5", "5");
        System.out.println("测试6: " + result6);

        // 测试用例7: 长数字
        // 输入: num1 = "123456789", num2 = "987654321"
        // 预期输出: 一个很大的数字
        String result7 = solution.solve("123456789", "987654321");
        System.out.println("测试7: " + result7);

        // 测试用例8: 100 * 100
        // 输入: num1 = "100", num2 = "100"
        // 预期输出: "10000"
        String result8 = solution.solve("100", "100");
        System.out.println("测试8: " + result8);
    }
}