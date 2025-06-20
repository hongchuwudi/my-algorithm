// https://leetcode.com/problems/regular-expression-matching/
/**
 * 题目: 10. Regular Expression Matching
 * 类型: DP
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public boolean isMatch(String s, String p) {
        if (s == null || p == null) return false;
        boolean[][] dp = new boolean[s.length() + 1][p.length() + 1];
        dp[0][0] = true;
        for (int j = 2; j <= p.length(); j++) {
            if (p.charAt(j - 1) == '*') dp[0][j] = dp[0][j - 2];
        }
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 1; j <= p.length(); j++) {
                if (p.charAt(j - 1) == '*') {
                    dp[i][j] = dp[i][j - 2];
                    if (p.charAt(j - 2) == '.' || p.charAt(j - 2) == s.charAt(i - 1)) {
                        dp[i][j] = dp[i][j] || dp[i - 1][j];
                    }
                } else if (p.charAt(j - 1) == '.' || p.charAt(j - 1) == s.charAt(i - 1)) {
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
public class leetcode_0010 {
    /**
     * 解决 Regular Expression Matching 问题
     * 算法思路: 动态规划，dp[i][j]表示s[0..i-1]与p[0..j-1]的匹配情况
     * 时间复杂度: O(mn)，空间复杂度: O(mn)
     */
    public boolean solve(String s, String p) {
        if (s == null || p == null) return false;
        boolean[][] dp = new boolean[s.length() + 1][p.length() + 1];
        dp[0][0] = true;
        for (int j = 2; j <= p.length(); j++) {
            if (p.charAt(j - 1) == '*') dp[0][j] = dp[0][j - 2];
        }
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 1; j <= p.length(); j++) {
                if (p.charAt(j - 1) == '*') {
                    dp[i][j] = dp[i][j - 2];
                    if (p.charAt(j - 2) == '.' || p.charAt(j - 2) == s.charAt(i - 1)) {
                        dp[i][j] = dp[i][j] || dp[i - 1][j];
                    }
                } else if (p.charAt(j - 1) == '.' || p.charAt(j - 1) == s.charAt(i - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                }
            }
        }
        return dp[s.length()][p.length()];
    }

    public static void main(String[] args) {
        leetcode_0010 solution = new leetcode_0010();

        // 测试用例1: 基本匹配
        // 输入: s = "aa", p = "a"
        // 预期输出: false
        String s1 = "aa", p1 = "a";
        boolean result1 = solution.solve(s1, p1);
        System.out.println("测试1: " + result1); // false

        // 测试用例2: 星号匹配
        // 输入: s = "aa", p = "a*"
        // 预期输出: true
        String s2 = "aa", p2 = "a*";
        boolean result2 = solution.solve(s2, p2);
        System.out.println("测试2: " + result2); // true

        // 测试用例3: 点号匹配
        // 输入: s = "ab", p = ".*"
        // 预期输出: true
        String s3 = "ab", p3 = ".*";
        boolean result3 = solution.solve(s3, p3);
        System.out.println("测试3: " + result3); // true

        // 测试用例4: 复杂匹配
        // 输入: s = "aab", p = "c*a*b"
        // 预期输出: true
        String s4 = "aab", p4 = "c*a*b";
        boolean result4 = solution.solve(s4, p4);
        System.out.println("测试4: " + result4); // true

        // 测试用例5: 不匹配
        // 输入: s = "mississippi", p = "mis*is*p*."
        // 预期输出: false
        String s5 = "mississippi", p5 = "mis*is*p*.";
        boolean result5 = solution.solve(s5, p5);
        System.out.println("测试5: " + result5); // false

        // 测试用例6: 空字符串和空模式
        // 输入: s = "", p = ""
        // 预期输出: true
        String s6 = "", p6 = "";
        boolean result6 = solution.solve(s6, p6);
        System.out.println("测试6: " + result6); // true

        // 测试用例7: 空字符串匹配a*
        // 输入: s = "", p = "a*"
        // 预期输出: true
        String s7 = "", p7 = "a*";
        boolean result7 = solution.solve(s7, p7);
        System.out.println("测试7: " + result7); // true
    }
}