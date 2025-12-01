public class leetcode_0198 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {1, 2, 3, 1};
        System.out.println("输入: [1, 2, 3, 1]");
        System.out.println("输出: " + solution.rob(nums1));
        System.out.println();
        
        // 测试用例2: 多个连续
        int[] nums2 = {2, 7, 9, 3, 1};
        System.out.println("输入: [2, 7, 9, 3, 1]");
        System.out.println("输出: " + solution.rob(nums2));
        System.out.println();
        
        // 测试用例3: 空数组
        int[] nums3 = {};
        System.out.println("输入: []");
        System.out.println("输出: " + solution.rob(nums3));
    }
    
    // 提交代码
    static class Submission1 {
        public int rob(int[] nums) {
            if (nums.length == 0) return 0;
            if (nums.length == 1) return nums[0];
            
            int[] dp = new int[nums.length];
            dp[0] = nums[0];
            dp[1] = Math.max(nums[0], nums[1]);
            
            for (int i = 2; i < nums.length; i++) {
                dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
            }
            
            return dp[nums.length - 1];
        }
    }
    
    // 解答
    static class Solution {
        public int rob(int[] nums) {
            if (nums.length == 0) return 0;
            if (nums.length == 1) return nums[0];
            
            // 动态规划
            // dp[i]表示前i个房屋能偷到的最大金额
            int[] dp = new int[nums.length];
            dp[0] = nums[0];
            dp[1] = Math.max(nums[0], nums[1]);
            
            for (int i = 2; i < nums.length; i++) {
                // 两种选择：不偷第i个房屋，或偷第i个房屋（那么不能偷第i-1个）
                dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
            }
            
            return dp[nums.length - 1];
        }
    }
}