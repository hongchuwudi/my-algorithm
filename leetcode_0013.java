// https://leetcode.com/problems/roman-to-integer/
/**
 * 题目: 13. Roman to Integer
 * 类型: Math
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int romanToInt(String s) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);
        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            if (i > 0 && map.get(s.charAt(i)) > map.get(s.charAt(i - 1))) {
                result += map.get(s.charAt(i)) - 2 * map.get(s.charAt(i - 1));
            } else {
                result += map.get(s.charAt(i));
            }
        }
        return result;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0013 {
    /**
     * 解决 Roman to Integer 问题
     * 算法思路: 遍历字符串，如果当前字符比前一个字符大，则减去2倍的前一个字符
     * 时间复杂度: O(n)，空间复杂度: O(1)
     */
    public int solve(String s) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1);
        map.put('V', 5);
        map.put('X', 10);
        map.put('L', 50);
        map.put('C', 100);
        map.put('D', 500);
        map.put('M', 1000);
        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            if (i > 0 && map.get(s.charAt(i)) > map.get(s.charAt(i - 1))) {
                result += map.get(s.charAt(i)) - 2 * map.get(s.charAt(i - 1));
            } else {
                result += map.get(s.charAt(i));
            }
        }
        return result;
    }

    public static void main(String[] args) {
        leetcode_0013 solution = new leetcode_0013();

        // 测试用例1: 基本情况
        // 输入: "III"
        // 预期输出: 3
        String s1 = "III";
        int result1 = solution.solve(s1);
        System.out.println("测试1: " + result1); // 3

        // 测试用例2: 特殊情况IV
        // 输入: "IV"
        // 预期输出: 4
        String s2 = "IV";
        int result2 = solution.solve(s2);
        System.out.println("测试2: " + result2); // 4

        // 测试用例3: 特殊情况IX
        // 输入: "IX"
        // 预期输出: 9
        String s3 = "IX";
        int result3 = solution.solve(s3);
        System.out.println("测试3: " + result3); // 9

        // 测试用例4: 基本情况58
        // 输入: "LVIII"
        // 预期输出: 58
        String s4 = "LVIII";
        int result4 = solution.solve(s4);
        System.out.println("测试4: " + result4); // 58

        // 测试用例5: 最大值1994
        // 输入: "MCMXCIV"
        // 预期输出: 1994
        String s5 = "MCMXCIV";
        int result5 = solution.solve(s5);
        System.out.println("测试5: " + result5); // 1994

        // 测试用例6: 单个字符
        // 输入: "M"
        // 预期输出: 1000
        String s6 = "M";
        int result6 = solution.solve(s6);
        System.out.println("测试6: " + result6); // 1000

        // 测试用例7: 特殊情况CM
        // 输入: "CM"
        // 预期输出: 900
        String s7 = "CM";
        int result7 = solution.solve(s7);
        System.out.println("测试7: " + result7); // 900
    }
}