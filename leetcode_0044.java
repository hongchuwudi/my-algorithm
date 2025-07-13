// https://leetcode.com/problems/wildcard-matching/
/**
 * 题目: 44. Wildcard Matching
 * 类型: Dynamic Programming
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public boolean isMatch(String s, String p) {
        boolean[][] dp = new boolean[s.length() + 1][p.length() + 1];
        dp[0][0] = true;
        for (int j = 1; j <= p.length(); j++) {
            if (p.charAt(j - 1) == '*') dp[0][j] = dp[0][j - 1];
        }
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 1; j <= p.length(); j++) {
                if (p.charAt(j - 1) == '*') {
                    dp[i][j] = dp[i][j - 1] || dp[i - 1][j];
                } else if (p.charAt(j - 1) == '?' || p.charAt(j - 1) == s.charAt(i - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                }
            }
        }
        return dp[s.length()][p.length()];
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0044 {
    /**
     * 解决 Wildcard Matching 问题
     * 算法思路: 动态规划，dp[i][j]表示s的前i个字符能否匹配p的前j个字符
     * '*'可以匹配0个或任意多个字符，所以dp[i][j] = dp[i][j-1]（匹配0个）或dp[i-1][j]（匹配1个或多个）
     * 时间复杂度: O(m*n)，空间复杂度: O(m*n)
     */
    public boolean solve(String s, String p) {
        boolean[][] dp = new boolean[s.length() + 1][p.length() + 1];
        dp[0][0] = true;
        for (int j = 1; j <= p.length(); j++) {
            if (p.charAt(j - 1) == '*') dp[0][j] = dp[0][j - 1];
        }
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 1; j <= p.length(); j++) {
                if (p.charAt(j - 1) == '*') {
                    dp[i][j] = dp[i][j - 1] || dp[i - 1][j];
                } else if (p.charAt(j - 1) == '?' || p.charAt(j - 1) == s.charAt(i - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                }
            }
        }
        return dp[s.length()][p.length()];
    }

    public static void main(String[] args) {
        leetcode_0044 solution = new leetcode_0044();

        // 测试用例1: 基本情况
        // 输入: s = "aa", p = "a"
        // 预期输出: false
        boolean result1 = solution.solve("aa", "a");
        System.out.println("测试1: " + result1);

        // 测试用例2: 通配符匹配
        // 输入: s = "aa", p = "*"
        // 预期输出: true
        boolean result2 = solution.solve("aa", "*");
        System.out.println("测试2: " + result2);

        // 测试用例3: 复杂模式
        // 输入: s = "cb", p = "?a"
        // 预期输出: false
        boolean result3 = solution.solve("cb", "?a");
        System.out.println("测试3: " + result3);

        // 测试用例4: 全匹配
        // 输入: s = "adceb", p = "*a*b"
        // 预期输出: true
        boolean result4 = solution.solve("adceb", "*a*b");
        System.out.println("测试4: " + result4);

        // 测试用例5: 不匹配
        // 输入: s = "acdcb", p = "a*c?b"
        // 预期输出: false
        boolean result5 = solution.solve("acdcb", "a*c?b");
        System.out.println("测试5: " + result5);

        // 测试用例6: 空字符串
        // 输入: s = "", p = "*"
        // 预期输出: true
        boolean result6 = solution.solve("", "*");
        System.out.println("测试6: " + result6);

        // 测试用例7: 空字符串和普通模式
        // 输入: s = "", p = "abc"
        // 预期输出: false
        boolean result7 = solution.solve("", "abc");
        System.out.println("测试7: " + result7);

        // 测试用例8: 全问号
        // 输入: s = "abc", p = "???"
        // 预期输出: true
        boolean result8 = solution.solve("abc", "???");
        System.out.println("测试8: " + result8);
    }
}