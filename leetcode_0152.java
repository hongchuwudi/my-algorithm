public class leetcode_0152 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {2, 3, -2, 4};
        System.out.println("输入: [2, 3, -2, 4]");
        System.out.println("输出: " + solution.maxProduct(nums1));
        System.out.println();
        
        // 测试用例2: 全负数
        int[] nums2 = {-2, -3, -4};
        System.out.println("输入: [-2, -3, -4]");
        System.out.println("输出: " + solution.maxProduct(nums2));
        System.out.println();
        
        // 测试用例3: 包含0
        int[] nums3 = {0, 2, -3, 4, 0};
        System.out.println("输入: [0, 2, -3, 4, 0]");
        System.out.println("输出: " + solution.maxProduct(nums3));
        System.out.println();
        
        // 测试用例4: 单个元素
        int[] nums4 = {-1};
        System.out.println("输入: [-1]");
        System.out.println("输出: " + solution.maxProduct(nums4));
        System.out.println();
        
        // 测试用例5: 混合情况
        int[] nums5 = {-2, 0, -1};
        System.out.println("输入: [-2, 0, -1]");
        System.out.println("输出: " + solution.maxProduct(nums5));
    }
    
    // 提交代码
    static class Submission1 {
        public int maxProduct(int[] nums) {
            if (nums == null || nums.length == 0) return 0;
            
            int max = nums[0], min = nums[0], result = nums[0];
            
            for (int i = 1; i < nums.length; i++) {
                int temp = max;
                max = Math.max(Math.max(max * nums[i], min * nums[i]), nums[i]);
                min = Math.min(Math.min(temp * nums[i], min * nums[i]), nums[i]);
                result = Math.max(result, max);
            }
            
            return result;
        }
    }
    
    // 解答
    static class Solution {
        public int maxProduct(int[] nums) {
            if (nums == null || nums.length == 0) return 0;
            
            // 同时记录当前最大和最小乘积（因为负数可能导致最小变最大）
            int max = nums[0], min = nums[0], result = nums[0];
            
            for (int i = 1; i < nums.length; i++) {
                int temp = max; // 保存当前最大值，因为下面会修改max
                // 更新最大值：当前值、当前值*之前的最大值、当前值*之前的最小值
                max = Math.max(Math.max(max * nums[i], min * nums[i]), nums[i]);
                // 更新最小值：当前值、当前值*之前的最大值（可能为负）、当前值*之前的最小值
                min = Math.min(Math.min(temp * nums[i], min * nums[i]), nums[i]);
                // 更新全局结果
                result = Math.max(result, max);
            }
            
            return result;
        }
    }
}