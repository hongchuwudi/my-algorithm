public class leetcode_0162 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {1, 2, 3, 1};
        System.out.println("输入: [1, 2, 3, 1]");
        System.out.println("输出: " + solution.findPeakElement(nums1));
        System.out.println();
        
        // 测试用例2: 多个峰值
        int[] nums2 = {1, 2, 1, 3, 5, 6, 4};
        System.out.println("输入: [1, 2, 1, 3, 5, 6, 4]");
        System.out.println("输出: " + solution.findPeakElement(nums2));
        System.out.println();
        
        // 测试用例3: 递增数组
        int[] nums3 = {1, 2, 3, 4, 5};
        System.out.println("输入: [1, 2, 3, 4, 5]");
        System.out.println("输出: " + solution.findPeakElement(nums3));
        System.out.println();
        
        // 测试用例4: 递减数组
        int[] nums4 = {5, 4, 3, 2, 1};
        System.out.println("输入: [5, 4, 3, 2, 1]");
        System.out.println("输出: " + solution.findPeakElement(nums4));
        System.out.println();
        
        // 测试用例5: 单元素数组
        int[] nums5 = {1};
        System.out.println("输入: [1]");
        System.out.println("输出: " + solution.findPeakElement(nums5));
    }
    
    // 提交代码
    static class Submission1 {
        public int findPeakElement(int[] nums) {
            int left = 0, right = nums.length - 1;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (nums[mid] < nums[mid + 1]) left = mid + 1;
                else right = mid;
            }
            return left;
        }
    }
    
    // 解答
    static class Solution {
        public int findPeakElement(int[] nums) {
            int left = 0, right = nums.length - 1;
            
            // 二分查找
            while (left < right) {
                int mid = left + (right - left) / 2;
                
                // 如果中间元素小于右侧元素，说明峰值在右侧
                if (nums[mid] < nums[mid + 1]) left = mid + 1;
                // 否则峰值在左侧（包括mid）
                else right = mid;
            }
            
            return left;
        }
    }
}