// https://leetcode.com/problems/longest-palindromic-substring/
/**
 * 题目: 5. Longest Palindromic Substring
 * 类型: String/DP
 */


/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public String longestPalindrome(String s) {
        if (s == null || s.length() < 2) return s;
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        int left = 0, right = 0;
        for (int i = n - 2; i >= 0; i--) {
            dp[i][i] = true;
            for (int j = i + 1; j < n; j++) {
                dp[i][j] = (s.charAt(i) == s.charAt(j)) && (j - i < 3 || dp[i + 1][j - 1]);
                if (dp[i][j] && j - i > right - left) {
                    left = i;
                    right = j;
                }
            }
        }
        dp[n - 1][n - 1] = true;
        return s.substring(left, right + 1);
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0005 {
    /**
     * 解决 Longest Palindromic Substring 问题
     * 算法思路: 动态规划，dp[i][j]表示s[i..j]是否为回文串
     * 时间复杂度: O(n^2)，空间复杂度: O(n^2)
     */
    public String solve(String s) {
        if (s == null || s.length() < 2) return s;
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        int left = 0, right = 0;
        for (int i = n - 2; i >= 0; i--) {
            dp[i][i] = true;
            for (int j = i + 1; j < n; j++) {
                dp[i][j] = (s.charAt(i) == s.charAt(j)) && (j - i < 3 || dp[i + 1][j - 1]);
                if (dp[i][j] && j - i > right - left) {
                    left = i;
                    right = j;
                }
            }
        }
        dp[n - 1][n - 1] = true;
        return s.substring(left, right + 1);
    }

    public static void main(String[] args) {
        leetcode_0005 solution = new leetcode_0005();

        // 测试用例1: 基本情况
        // 输入: "babad"
        // 预期输出: "bab" 或 "aba"
        String s1 = "babad";
        String result1 = solution.solve(s1);
        System.out.println("测试1: " + result1); // "bab" or "aba"

        // 测试用例2: 全相同字符
        // 输入: "cbbd"
        // 预期输出: "bb"
        String s2 = "cbbd";
        String result2 = solution.solve(s2);
        System.out.println("测试2: " + result2); // "bb"

        // 测试用例3: 单个字符
        // 输入: "a"
        // 预期输出: "a"
        String s3 = "a";
        String result3 = solution.solve(s3);
        System.out.println("测试3: " + result3); // "a"

        // 测试用例4: 整个字符串是回文
        // 输入: "racecar"
        // 预期输出: "racecar"
        String s4 = "racecar";
        String result4 = solution.solve(s4);
        System.out.println("测试4: " + result4); // "racecar"

        // 测试用例5: 相邻重复
        // 输入: "aabbaa"
        // 预期输出: "aabbaa"
        String s5 = "aabbaa";
        String result5 = solution.solve(s5);
        System.out.println("测试5: " + result5); // "aabbaa"

        // 测试用例6: 分散重复
        // 输入: "abcda"
        // 预期输出: "a" 或 "b" 或 "c" 或 "d"
        String s6 = "abcda";
        String result6 = solution.solve(s6);
        System.out.println("测试6: " + result6); // "a"
    }
}