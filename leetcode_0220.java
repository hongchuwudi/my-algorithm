import java.util.TreeSet;

public class leetcode_0220 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {1, 2, 3, 1};
        int k1 = 3, t1 = 0;
        System.out.println("输入: nums = [1, 2, 3, 1], k = " + k1 + ", t = " + t1);
        System.out.println("输出: " + solution.containsNearbyAlmostDuplicate(nums1, k1, t1));
        System.out.println();
        
        // 测试用例2: 有符合条件的
        int[] nums2 = {1, 0, 1, 1};
        int k2 = 1, t2 = 2;
        System.out.println("输入: nums = [1, 0, 1, 1], k = " + k2 + ", t = " + t2);
        System.out.println("输出: " + solution.containsNearbyAlmostDuplicate(nums2, k2, t2));
        System.out.println();
        
        // 测试用例3: 无符合条件的
        int[] nums3 = {1, 5, 9, 1, 5, 9};
        int k3 = 2, t3 = 3;
        System.out.println("输入: nums = [1, 5, 9, 1, 5, 9], k = " + k3 + ", t = " + t3);
        System.out.println("输出: " + solution.containsNearbyAlmostDuplicate(nums3, k3, t3));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean containsNearbyAlmostDuplicate(int[] nums, int k, int t) {
            if (k < 1 || t < 0) return false;
            TreeSet<Long> set = new TreeSet<>();
            for (int i = 0; i < nums.length; i++) {
                Long floor = set.floor((long) nums[i] + t);
                Long ceiling = set.ceiling((long) nums[i] - t);
                if ((floor != null && floor >= nums[i]) || (ceiling != null && ceiling <= nums[i])) return true;
                set.add((long) nums[i]);
                if (i >= k) set.remove((long) nums[i - k]);
            }
            return false;
        }
    }
    
    // 解答
    static class Solution {
        public boolean containsNearbyAlmostDuplicate(int[] nums, int k, int t) {
            if (k < 1 || t < 0) return false;
            // 使用TreeSet来维护滑动窗口内的元素
            TreeSet<Long> set = new TreeSet<>();
            
            for (int i = 0; i < nums.length; i++) {
                // 查找是否存在元素在 [nums[i]-t, nums[i]+t] 范围内
                Long floor = set.floor((long) nums[i] + t);
                Long ceiling = set.ceiling((long) nums[i] - t);
                
                if ((floor != null && floor >= nums[i]) || (ceiling != null && ceiling <= nums[i])) return true;
                
                set.add((long) nums[i]);
                // 保持窗口大小为k
                if (i >= k) set.remove((long) nums[i - k]);
            }
            return false;
        }
    }
}