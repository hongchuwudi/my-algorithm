import java.util.*;

public class leetcode_0081 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        int[] nums1 = {2, 5, 6, 0, 0, 1, 2};
        System.out.println("Test 1: [2, 5, 6, 0, 0, 1, 2], target=0");
        System.out.println(solution.search(nums1, 0));
        
        // 测试用例2: 不存在的目标
        int[] nums2 = {2, 5, 6, 0, 0, 1, 2};
        System.out.println("Test 2: [2, 5, 6, 0, 0, 1, 2], target=3");
        System.out.println(solution.search(nums2, 3));
        
        // 测试用例3: 边界值
        int[] nums3 = {1};
        System.out.println("Test 3: [1], target=0");
        System.out.println(solution.search(nums3, 0));
        
        // 测试用例4: 重复元素
        int[] nums4 = {1, 0, 1, 1, 1};
        System.out.println("Test 4: [1, 0, 1, 1, 1], target=0");
        System.out.println(solution.search(nums4, 0));
        
        // 测试用例5: 完全递增
        int[] nums5 = {1, 2, 3, 4, 5};
        System.out.println("Test 5: [1, 2, 3, 4, 5], target=3");
        System.out.println(solution.search(nums5, 3));
    }
}

class Solution {
    public boolean search(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return false;
        }
        
        int left = 0;
        int right = nums.length - 1;
        
        while (left <= right) {
            // 跳过重复元素
            while (left < right && nums[left] == nums[left + 1]) {
                left++;
            }
            while (left < right && nums[right] == nums[right - 1]) {
                right--;
            }
            
            int mid = left + (right - left) / 2;
            
            if (nums[mid] == target) {
                return true;
            }
            
            // 左半部分有序
            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else { // 右半部分有序
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        
        return false;
    }
}

// 提交答案
class Submission1 {
    public boolean search(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return false;
        }
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            while (left < right && nums[left] == nums[left + 1]) {
                left++;
            }
            while (left < right && nums[right] == nums[right - 1]) {
                right--;
            }
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return true;
            }
            if (nums[left] <= nums[mid]) {
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return false;
    }
}