public class leetcode_0213 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {2, 3, 2};
        System.out.println("输入: [2, 3, 2]");
        System.out.println("输出: " + solution.rob(nums1));
        System.out.println();
        
        // 测试用例2: 首尾不相连
        int[] nums2 = {1, 2, 3, 1};
        System.out.println("输入: [1, 2, 3, 1]");
        System.out.println("输出: " + solution.rob(nums2));
        System.out.println();
        
        // 测试用例3: 单个元素
        int[] nums3 = {1};
        System.out.println("输入: [1]");
        System.out.println("输出: " + solution.rob(nums3));
    }
    
    // 提交代码
    static class Submission1 {
        public int rob(int[] nums) {
            if (nums.length == 0) return 0;
            if (nums.length == 1) return nums[0];
            return Math.max(robRange(nums, 0, nums.length - 2), robRange(nums, 1, nums.length - 1));
        }
        
        private int robRange(int[] nums, int start, int end) {
            int prev = 0, curr = 0;
            for (int i = start; i <= end; i++) {
                int temp = Math.max(curr, prev + nums[i]);
                prev = curr;
                curr = temp;
            }
            return curr;
        }
    }
    
    // 解答
    static class Solution {
        public int rob(int[] nums) {
            if (nums.length == 0) return 0;
            if (nums.length == 1) return nums[0];
            
            // 分两种情况：不偷第一个或不偷最后一个
            return Math.max(robRange(nums, 0, nums.length - 2), robRange(nums, 1, nums.length - 1));
        }
        
        // 标准的打家劫舍解法
        private int robRange(int[] nums, int start, int end) {
            int prev = 0, curr = 0;
            for (int i = start; i <= end; i++) {
                int temp = Math.max(curr, prev + nums[i]);
                prev = curr;
                curr = temp;
            }
            return curr;
        }
    }
}