import java.util.*;

public class leetcode_0091 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        System.out.println("Test 1: s=\"12\"");
        System.out.println(solution.numDecodings("12"));
        
        // 测试用例2: 包含0的情况
        System.out.println("Test 2: s=\"226\"");
        System.out.println(solution.numDecodings("226"));
        
        // 测试用例3: 以0开头
        System.out.println("Test 3: s=\"0\"");
        System.out.println(solution.numDecodings("0"));
        
        // 测试用例4: 包含连续0
        System.out.println("Test 4: s=\"06\"");
        System.out.println(solution.numDecodings("06"));
        
        // 测试用例5: 较长的字符串
        System.out.println("Test 5: s=\"111111111111111111111111111111111111111111111\"");
        System.out.println(solution.numDecodings("111111111111111111111111111111111111111111111"));
    }
}

class Solution {
    public int numDecodings(String s) {
        if (s == null || s.length() == 0 || s.charAt(0) == '0') {
            return 0;
        }
        
        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1; // 空字符串有一种解码方式
        dp[1] = 1; // 第一个字符非0，有一种解码方式
        
        for (int i = 2; i <= n; i++) {
            // 检查当前字符是否可以单独解码
            int oneDigit = Integer.parseInt(s.substring(i - 1, i));
            if (oneDigit >= 1 && oneDigit <= 9) {
                dp[i] += dp[i - 1];
            }
            
            // 检查前两个字符是否可以解码
            int twoDigits = Integer.parseInt(s.substring(i - 2, i));
            if (twoDigits >= 10 && twoDigits <= 26) {
                dp[i] += dp[i - 2];
            }
        }
        
        return dp[n];
    }
}

// 提交答案
class Submission1 {
    public int numDecodings(String s) {
        if (s == null || s.length() == 0 || s.charAt(0) == '0') {
            return 0;
        }
        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            int oneDigit = Integer.parseInt(s.substring(i - 1, i));
            if (oneDigit >= 1 && oneDigit <= 9) {
                dp[i] += dp[i - 1];
            }
            int twoDigits = Integer.parseInt(s.substring(i - 2, i));
            if (twoDigits >= 10 && twoDigits <= 26) {
                dp[i] += dp[i - 2];
            }
        }
        return dp[n];
    }
}