import java.util.Arrays;

public class leetcode_0300 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println("输入: [10, 9, 2, 5, 3, 7, 101, 18]");
        System.out.println("输出: " + solution.lengthOfLIS(nums1));
        System.out.println();
        
        // 测试用例2: 边界情况
        int[] nums2 = {0, 1, 0, 3, 2, 3};
        System.out.println("输入: [0, 1, 0, 3, 2, 3]");
        System.out.println("输出: " + solution.lengthOfLIS(nums2));
    }
    
    // 提交代码
    static class Submission1 {
        public int lengthOfLIS(int[] nums) {
            if (nums == null || nums.length == 0) return 0;
            int[] dp = new int[nums.length];
            Arrays.fill(dp, 1);
            int max = 1;
            for (int i = 1; i < nums.length; i++) {
                for (int j = 0; j < i; j++) {
                    if (nums[i] > nums[j]) {
                        dp[i] = Math.max(dp[i], dp[j] + 1);
                    }
                }
                max = Math.max(max, dp[i]);
            }
            return max;
        }
    }
    
    // 解答
    static class Solution {
        public int lengthOfLIS(int[] nums) {
            if (nums == null || nums.length == 0) return 0;
            
            // dp[i]表示以第i个元素结尾的最长递增子序列长度
            int[] dp = new int[nums.length];
            Arrays.fill(dp, 1);
            int max = 1;
            
            for (int i = 1; i < nums.length; i++) {
                for (int j = 0; j < i; j++) {
                    if (nums[i] > nums[j]) {
                        dp[i] = Math.max(dp[i], dp[j] + 1);
                    }
                }
                max = Math.max(max, dp[i]);
            }
            
            return max;
        }
    }
}