import java.util.*;

public class leetcode_0080 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        int[] nums1 = {1, 1, 1, 2, 2, 3};
        System.out.println("Test 1: [1, 1, 1, 2, 2, 3]");
        System.out.println(solution.removeDuplicates(nums1));
        System.out.println(Arrays.toString(nums1));
        
        // 测试用例2: 边界值
        int[] nums2 = {0, 0, 1, 1, 1, 1, 2, 3, 3};
        System.out.println("Test 2: [0, 0, 1, 1, 1, 1, 2, 3, 3]");
        System.out.println(solution.removeDuplicates(nums2));
        System.out.println(Arrays.toString(nums2));
        
        // 测试用例3: 空数组
        int[] nums3 = {};
        System.out.println("Test 3: []");
        System.out.println(solution.removeDuplicates(nums3));
        System.out.println(Arrays.toString(nums3));
        
        // 测试用例4: 单个元素
        int[] nums4 = {5};
        System.out.println("Test 4: [5]");
        System.out.println(solution.removeDuplicates(nums4));
        System.out.println(Arrays.toString(nums4));
        
        // 测试用例5: 所有元素相同
        int[] nums5 = {2, 2, 2, 2, 2};
        System.out.println("Test 5: [2, 2, 2, 2, 2]");
        System.out.println(solution.removeDuplicates(nums5));
        System.out.println(Arrays.toString(nums5));
    }
}

class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length <= 2) {
            return nums.length;
        }
        
        int slow = 2; // 允许最多两个相同的元素
        
        for (int fast = 2; fast < nums.length; fast++) {
            // 如果当前元素与slow-2位置的元素不同，则可以保留
            if (nums[fast] != nums[slow - 2]) {
                nums[slow] = nums[fast];
                slow++;
            }
        }
        
        return slow;
    }
}

// 提交答案
class Submission1 {
    public int removeDuplicates(int[] nums) {
        if (nums.length <= 2) {
            return nums.length;
        }
        int slow = 2;
        for (int fast = 2; fast < nums.length; fast++) {
            if (nums[fast] != nums[slow - 2]) {
                nums[slow] = nums[fast];
                slow++;
            }
        }
        return slow;
    }
}