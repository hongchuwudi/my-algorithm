import java.util.Arrays;

public class leetcode_0280 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {3, 5, 2, 1, 6, 4};
        System.out.println("输入: [3, 5, 2, 1, 6, 4]");
        solution.wiggleSort(nums1);
        System.out.println("输出: " + Arrays.toString(nums1));
        System.out.println();
        
        // 测试用例2: 边界情况
        int[] nums2 = {1, 2, 3, 4, 5};
        System.out.println("输入: [1, 2, 3, 4, 5]");
        solution.wiggleSort(nums2);
        System.out.println("输出: " + Arrays.toString(nums2));
    }
    
    // 提交代码
    static class Submission1 {
        public void wiggleSort(int[] nums) {
            for (int i = 0; i < nums.length - 1; i++) {
                if (i % 2 == 0 && nums[i] > nums[i + 1]) swap(nums, i, i + 1);
                if (i % 2 == 1 && nums[i] < nums[i + 1]) swap(nums, i, i + 1);
            }
        }
        
        private void swap(int[] nums, int i, int j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }
    
    // 解答
    static class Solution {
        public void wiggleSort(int[] nums) {
            for (int i = 0; i < nums.length - 1; i++) {
                // 偶数位置，确保当前元素小于等于下一个元素
                if (i % 2 == 0 && nums[i] > nums[i + 1]) swap(nums, i, i + 1);
                // 奇数位置，确保当前元素大于等于下一个元素
                if (i % 2 == 1 && nums[i] < nums[i + 1]) swap(nums, i, i + 1);
            }
        }
        
        private void swap(int[] nums, int i, int j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }
}