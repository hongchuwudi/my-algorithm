public class leetcode_0154 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {1, 3, 5};
        System.out.println("输入: [1, 3, 5]");
        System.out.println("输出: " + solution.findMin(nums1));
        System.out.println();
        
        // 测试用例2: 包含重复元素
        int[] nums2 = {2, 2, 2, 0, 1};
        System.out.println("输入: [2, 2, 2, 0, 1]");
        System.out.println("输出: " + solution.findMin(nums2));
        System.out.println();
        
        // 测试用例3: 所有元素相同
        int[] nums3 = {3, 3, 3, 3, 3};
        System.out.println("输入: [3, 3, 3, 3, 3]");
        System.out.println("输出: " + solution.findMin(nums3));
        System.out.println();
        
        // 测试用例4: 只有两个元素
        int[] nums4 = {1, 1};
        System.out.println("输入: [1, 1]");
        System.out.println("输出: " + solution.findMin(nums4));
        System.out.println();
        
        // 测试用例5: 多个重复元素
        int[] nums5 = {1, 1, 2, 0, 0, 1};
        System.out.println("输入: [1, 1, 2, 0, 0, 1]");
        System.out.println("输出: " + solution.findMin(nums5));
    }
    
    // 提交代码
    static class Submission1 {
        public int findMin(int[] nums) {
            int left = 0, right = nums.length - 1;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (nums[mid] > nums[right]) left = mid + 1;
                else if (nums[mid] < nums[right]) right = mid;
                else right--;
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
                
                if (nums[mid] > nums[right]) left = mid + 1; // 最小值在右侧
                else if (nums[mid] < nums[right]) right = mid; // 最小值在左侧
                else right--; // 无法判断，缩小范围
            }
            
            return nums[left];
        }
    }
}