public class leetcode_0209 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {2, 3, 1, 2, 4, 3};
        int target1 = 7;
        System.out.println("输入: target = " + target1 + ", nums = [2, 3, 1, 2, 4, 3]");
        System.out.println("输出: " + solution.minSubArrayLen(target1, nums1));
        System.out.println();
        
        // 测试用例2: 自身就是最小
        int[] nums2 = {1, 4, 4};
        int target2 = 4;
        System.out.println("输入: target = " + target2 + ", nums = [1, 4, 4]");
        System.out.println("输出: " + solution.minSubArrayLen(target2, nums2));
        System.out.println();
        
        // 测试用例3: 无法满足
        int[] nums3 = {1, 1, 1, 1};
        int target3 = 11;
        System.out.println("输入: target = " + target3 + ", nums = [1, 1, 1, 1]");
        System.out.println("输出: " + solution.minSubArrayLen(target3, nums3));
    }
    
    // 提交代码
    static class Submission1 {
        public int minSubArrayLen(int target, int[] nums) {
            int left = 0, sum = 0, minLen = Integer.MAX_VALUE;
            for (int right = 0; right < nums.length; right++) {
                sum += nums[right];
                while (sum >= target) {
                    minLen = Math.min(minLen, right - left + 1);
                    sum -= nums[left++];
                }
            }
            return minLen == Integer.MAX_VALUE ? 0 : minLen;
        }
    }
    
    // 解答
    static class Solution {
        public int minSubArrayLen(int target, int[] nums) {
            int left = 0, sum = 0, minLen = Integer.MAX_VALUE;
            
            // 滑动窗口
            for (int right = 0; right < nums.length; right++) {
                sum += nums[right];
                
                // 当窗口和大于等于target时，尝试收缩窗口
                while (sum >= target) {
                    minLen = Math.min(minLen, right - left + 1);
                    sum -= nums[left++];
                }
            }
            
            return minLen == Integer.MAX_VALUE ? 0 : minLen;
        }
    }
}