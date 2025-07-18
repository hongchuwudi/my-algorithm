import java.util.*;

public class leetcode_0053 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        int[] nums1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Test 1: [-2, 1, -3, 4, -1, 2, 1, -5, 4]");
        System.out.println(solution.maxSubArray(nums1));
        
        // 测试用例2: 全负数
        int[] nums2 = {-1, -2, -3, -4};
        System.out.println("Test 2: [-1, -2, -3, -4]");
        System.out.println(solution.maxSubArray(nums2));
        
        // 测试用例3: 全正数
        int[] nums3 = {1, 2, 3, 4, 5};
        System.out.println("Test 3: [1, 2, 3, 4, 5]");
        System.out.println(solution.maxSubArray(nums3));
        
        // 测试用例4: 单个元素
        int[] nums4 = {5};
        System.out.println("Test 4: [5]");
        System.out.println(solution.maxSubArray(nums4));
        
        // 测试用例5: 包含0
        int[] nums5 = {-2, 0, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Test 5: [-2, 0, -3, 4, -1, 2, 1, -5, 4]");
        System.out.println(solution.maxSubArray(nums5));
    }
}

class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        int currentSum = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            // 如果当前和为负数，就重新开始计算
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            // 更新最大和
            maxSum = Math.max(maxSum, currentSum);
        }
        
        return maxSum;
    }
}

// 提交答案
class Submission1 {
    public int maxSubArray(int[] nums) {
        int maxSum = nums[0];
        int currentSum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }
}