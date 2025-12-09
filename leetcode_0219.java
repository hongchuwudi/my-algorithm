import java.util.HashMap;
import java.util.Map;

public class leetcode_0219 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 有重复且距离小于k
        int[] nums1 = {1, 2, 3, 1};
        int k1 = 3;
        System.out.println("输入: nums = [1, 2, 3, 1], k = " + k1);
        System.out.println("输出: " + solution.containsNearbyDuplicate(nums1, k1));
        System.out.println();
        
        // 测试用例2: 有重复但距离大于k
        int[] nums2 = {1, 0, 1, 1};
        int k2 = 1;
        System.out.println("输入: nums = [1, 0, 1, 1], k = " + k2);
        System.out.println("输出: " + solution.containsNearbyDuplicate(nums2, k2));
        System.out.println();
        
        // 测试用例3: 无重复
        int[] nums3 = {1, 2, 3, 4};
        int k3 = 2;
        System.out.println("输入: nums = [1, 2, 3, 4], k = " + k3);
        System.out.println("输出: " + solution.containsNearbyDuplicate(nums3, k3));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean containsNearbyDuplicate(int[] nums, int k) {
            Map<Integer, Integer> map = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                if (map.containsKey(nums[i]) && i - map.get(nums[i]) <= k) return true;
                map.put(nums[i], i);
            }
            return false;
        }
    }
    
    // 解答
    static class Solution {
        public boolean containsNearbyDuplicate(int[] nums, int k) {
            Map<Integer, Integer> map = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                // 如果当前元素已存在于map中，并且索引差小于等于k
                if (map.containsKey(nums[i]) && i - map.get(nums[i]) <= k) return true;
                // 更新元素的最新索引
                map.put(nums[i], i);
            }
            return false;
        }
    }
}