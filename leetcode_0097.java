import java.util.*;

public class leetcode_0097 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        System.out.println("Test 1: s1=\"aabcc\", s2=\"dbbca\", s3=\"aadbbcbcac\"");
        System.out.println(solution.isInterleave("aabcc", "dbbca", "aadbbcbcac"));
        
        // 测试用例2: 不匹配
        System.out.println("Test 2: s1=\"aabcc\", s2=\"dbbca\", s3=\"aadbbbaccc\"");
        System.out.println(solution.isInterleave("aabcc", "dbbca", "aadbbbaccc"));
        
        // 测试用例3: 空字符串
        System.out.println("Test 3: s1=\"\", s2=\"\", s3=\"\"");
        System.out.println(solution.isInterleave("", "", ""));
        
        // 测试用例4: 一个为空
        System.out.println("Test 4: s1=\"\", s2=\"a\", s3=\"a\"");
        System.out.println(solution.isInterleave("", "a", "a"));
        
        // 测试用例5: 长度不匹配
        System.out.println("Test 5: s1=\"a\", s2=\"b\", s3=\"abx\"");
        System.out.println(solution.isInterleave("a", "b", "abx"));
    }
}

class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        if (s1.length() + s2.length() != s3.length()) {
            return false;
        }
        
        int m = s1.length();
        int n = s2.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;
        
        // 初始化第一行
        for (int j = 1; j <= n; j++) {
            dp[0][j] = dp[0][j - 1] && s2.charAt(j - 1) == s3.charAt(j - 1);
        }
        
        // 初始化第一列
        for (int i = 1; i <= m; i++) {
            dp[i][0] = dp[i - 1][0] && s1.charAt(i - 1) == s3.charAt(i - 1);
        }
        
        // 填充dp数组
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                // 来自s1的字符或来自s2的字符
                dp[i][j] = (dp[i - 1][j] && s1.charAt(i - 1) == s3.charAt(i + j - 1)) ||
                           (dp[i][j - 1] && s2.charAt(j - 1) == s3.charAt(i + j - 1));
            }
        }
        
        return dp[m][n];
    }
}

// 提交答案
class Submission1 {
    public boolean isInterleave(String s1, String s2, String s3) {
        if (s1.length() + s2.length() != s3.length()) {
            return false;
        }
        int m = s1.length();
        int n = s2.length();
        boolean[][] dp = new boolean[m + 1][n + 1];
        dp[0][0] = true;
        for (int j = 1; j <= n; j++) {
            dp[0][j] = dp[0][j - 1] && s2.charAt(j - 1) == s3.charAt(j - 1);
        }
        for (int i = 1; i <= m; i++) {
            dp[i][0] = dp[i - 1][0] && s1.charAt(i - 1) == s3.charAt(i - 1);
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                dp[i][j] = (dp[i - 1][j] && s1.charAt(i - 1) == s3.charAt(i + j - 1)) ||
                           (dp[i][j - 1] && s2.charAt(j - 1) == s3.charAt(i + j - 1));
            }
        }
        return dp[m][n];
    }
}