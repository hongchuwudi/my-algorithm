import java.util.*;

public class leetcode_0055 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        int[] nums1 = {2, 3, 1, 1, 4};
        System.out.println("Test 1: [2, 3, 1, 1, 4]");
        System.out.println(solution.canJump(nums1));
        
        // 测试用例2: 无法到达
        int[] nums2 = {3, 2, 1, 0, 4};
        System.out.println("Test 2: [3, 2, 1, 0, 4]");
        System.out.println(solution.canJump(nums2));
        
        // 测试用例3: 单个元素
        int[] nums3 = {0};
        System.out.println("Test 3: [0]");
        System.out.println(solution.canJump(nums3));
        
        // 测试用例4: 全0
        int[] nums4 = {0, 0, 0, 0};
        System.out.println("Test 4: [0, 0, 0, 0]");
        System.out.println(solution.canJump(nums4));
        
        // 测试用例5: 大跳跃
        int[] nums5 = {10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};
        System.out.println("Test 5: [10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1]");
        System.out.println(solution.canJump(nums5));
    }
}

class Solution {
    public boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            // 如果当前位置超过了最大可达位置，说明无法到达
            if (i > maxReach) {
                return false;
            }
            // 更新最大可达位置
            maxReach = Math.max(maxReach, i + nums[i]);
            // 如果已经可以到达最后一个位置，提前返回
            if (maxReach >= nums.length - 1) {
                return true;
            }
        }
        return true;
    }
}

// 提交答案
class Submission1 {
    public boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach) {
                return false;
            }
            maxReach = Math.max(maxReach, i + nums[i]);
            if (maxReach >= nums.length - 1) {
                return true;
            }
        }
        return true;
    }
}