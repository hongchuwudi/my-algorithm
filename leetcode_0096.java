import java.util.*;

public class leetcode_0096 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        System.out.println("Test 1: n=3");
        System.out.println(solution.numTrees(3));
        
        // 测试用例2: 边界值
        System.out.println("Test 2: n=0");
        System.out.println(solution.numTrees(0));
        
        // 测试用例3: 单个节点
        System.out.println("Test 3: n=1");
        System.out.println(solution.numTrees(1));
        
        // 测试用例4: 两个节点
        System.out.println("Test 4: n=2");
        System.out.println(solution.numTrees(2));
        
        // 测试用例5: 较大值
        System.out.println("Test 5: n=5");
        System.out.println(solution.numTrees(5));
    }
}

class Solution {
    public int numTrees(int n) {
        if (n == 0) {
            return 1;
        }
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;
        
        for (int i = 2; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                dp[i] += dp[j - 1] * dp[i - j];
            }
        }
        
        return dp[n];
    }
}

// 提交答案
class Submission1 {
    public int numTrees(int n) {
        if (n == 0) {
            return 1;
        }
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                dp[i] += dp[j - 1] * dp[i - j];
            }
        }
        return dp[n];
    }
}