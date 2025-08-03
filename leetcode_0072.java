import java.util.*;

public class leetcode_0072 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        System.out.println("Test 1: word1=\"horse\", word2=\"ros\"");
        System.out.println(solution.minDistance("horse", "ros"));
        
        // 测试用例2: 标准测试
        System.out.println("Test 2: word1=\"intention\", word2=\"execution\"");
        System.out.println(solution.minDistance("intention", "execution"));
        
        // 测试用例3: 空字符串
        System.out.println("Test 3: word1=\"\", word2=\"abc\"");
        System.out.println(solution.minDistance("", "abc"));
        
        // 测试用例4: 相同字符串
        System.out.println("Test 4: word1=\"abc\", word2=\"abc\"");
        System.out.println(solution.minDistance("abc", "abc"));
        
        // 测试用例5: 一个字符
        System.out.println("Test 5: word1=\"a\", word2=\"b\"");
        System.out.println(solution.minDistance("a", "b"));
    }
}

class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        
        // 创建dp数组，dp[i][j]表示word1的前i个字符转换为word2的前j个字符需要的最少操作数
        int[][] dp = new int[m + 1][n + 1];
        
        // 初始化第一行和第一列
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i; // 插入i个字符
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j; // 删除j个字符
        }
        
        // 填充dp数组
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    // 字符相同，不需要操作
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    // 取插入、删除、替换中的最小值
                    dp[i][j] = 1 + Math.min(Math.min(dp[i][j - 1], dp[i - 1][j]), dp[i - 1][j - 1]);
                }
            }
        }
        
        return dp[m][n];
    }
}

// 提交答案
class Submission1 {
    public int minDistance(String word1, String word2) {
        int m = word1.length();
        int n = word2.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(Math.min(dp[i][j - 1], dp[i - 1][j]), dp[i - 1][j - 1]);
                }
            }
        }
        return dp[m][n];
    }
}