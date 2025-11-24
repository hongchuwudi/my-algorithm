public class leetcode_0153 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {3, 4, 5, 1, 2};
        System.out.println("输入: [3, 4, 5, 1, 2]");
        System.out.println("输出: " + solution.findMin(nums1));
        System.out.println();
        
        // 测试用例2: 无旋转
        int[] nums2 = {1, 2, 3, 4, 5};
        System.out.println("输入: [1, 2, 3, 4, 5]");
        System.out.println("输出: " + solution.findMin(nums2));
        System.out.println();
        
        // 测试用例3: 只有两个元素
        int[] nums3 = {2, 1};
        System.out.println("输入: [2, 1]");
        System.out.println("输出: " + solution.findMin(nums3));
        System.out.println();
        
        // 测试用例4: 只有一个元素
        int[] nums4 = {1};
        System.out.println("输入: [1]");
        System.out.println("输出: " + solution.findMin(nums4));
        System.out.println();
        
        // 测试用例5: 多个元素旋转
        int[] nums5 = {4, 5, 6, 7, 0, 1, 2};
        System.out.println("输入: [4, 5, 6, 7, 0, 1, 2]");
        System.out.println("输出: " + solution.findMin(nums5));
    }
    
    // 提交代码
    static class Submission1 {
        public int findMin(int[] nums) {
            int left = 0, right = nums.length - 1;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (nums[mid] > nums[right]) left = mid + 1;
                else right = mid;
            }
            return nums[left];
        }
    }
    
    // 解答
    static class Solution {
        public int findMin(int[] nums) {
            int left = 0, right = nums.length - 1;
            
            // 二分查找
            while (left < right) {
                int mid = left + (right - left) / 2;
                
                // 如果中间元素大于右侧元素，说明最小值在右侧
                if (nums[mid] > nums[right]) left = mid + 1;
                // 否则最小值在左侧（包括mid）
                else right = mid;
            }
            
            return nums[left];
        }
    }
}