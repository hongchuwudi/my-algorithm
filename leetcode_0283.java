import java.util.Arrays;

public class leetcode_0283 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {0, 1, 0, 3, 12};
        System.out.println("输入: [0, 1, 0, 3, 12]");
        solution.moveZeroes(nums1);
        System.out.println("输出: " + Arrays.toString(nums1));
        System.out.println();
        
        // 测试用例2: 边界情况
        int[] nums2 = {0};
        System.out.println("输入: [0]");
        solution.moveZeroes(nums2);
        System.out.println("输出: " + Arrays.toString(nums2));
    }
    
    // 提交代码
    static class Submission1 {
        public void moveZeroes(int[] nums) {
            int j = 0;
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] != 0) {
                    nums[j++] = nums[i];
                }
            }
            while (j < nums.length) {
                nums[j++] = 0;
            }
        }
    }
    
    // 解答
    static class Solution {
        public void moveZeroes(int[] nums) {
            // j 指向非零元素应该放置的位置
            int j = 0;
            // 遍历数组，将非零元素移到前面
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] != 0) {
                    nums[j++] = nums[i];
                }
            }
            // 将剩余位置填充为0
            while (j < nums.length) {
                nums[j++] = 0;
            }
        }
    }
}