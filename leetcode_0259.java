import java.util.Arrays;

public class leetcode_0259 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {-2, 0, 1, 3};
        int target1 = 2;
        System.out.println("输入: nums = [-2, 0, 1, 3], target = 2");
        System.out.println("输出: " + solution.threeSumSmaller(nums1, target1));
        System.out.println();
        
        // 测试用例2: 边界情况
        int[] nums2 = {};
        int target2 = 0;
        System.out.println("输入: nums = [], target = 0");
        System.out.println("输出: " + solution.threeSumSmaller(nums2, target2));
    }
    
    // 提交代码
    static class Submission1 {
        public int threeSumSmaller(int[] nums, int target) {
            if (nums == null || nums.length < 3) return 0;
            Arrays.sort(nums);
            int count = 0;
            for (int i = 0; i < nums.length - 2; i++) {
                int left = i + 1, right = nums.length - 1;
                while (left < right) {
                    int sum = nums[i] + nums[left] + nums[right];
                    if (sum < target) {
                        count += right - left;
                        left++;
                    } else {
                        right--;
                    }
                }
            }
            return count;
        }
    }
    
    // 解答
    static class Solution {
        public int threeSumSmaller(int[] nums, int target) {
            if (nums == null || nums.length < 3) return 0;
            
            // 排序数组
            Arrays.sort(nums);
            int count = 0;
            
            // 固定第一个元素
            for (int i = 0; i < nums.length - 2; i++) {
                int left = i + 1, right = nums.length - 1;
                
                // 双指针查找
                while (left < right) {
                    int sum = nums[i] + nums[left] + nums[right];
                    if (sum < target) {
                        // 当sum < target时，所有right >= left的组合都满足条件
                        count += right - left;
                        left++;
                    } else {
                        right--;
                    }
                }
            }
            
            return count;
        }
    }
}