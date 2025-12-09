import java.util.HashSet;
import java.util.Set;

public class leetcode_0217 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 有重复元素
        int[] nums1 = {1, 2, 3, 1};
        System.out.println("输入: [1, 2, 3, 1]");
        System.out.println("输出: " + solution.containsDuplicate(nums1));
        System.out.println();
        
        // 测试用例2: 无重复元素
        int[] nums2 = {1, 2, 3, 4};
        System.out.println("输入: [1, 2, 3, 4]");
        System.out.println("输出: " + solution.containsDuplicate(nums2));
        System.out.println();
        
        // 测试用例3: 空数组
        int[] nums3 = {};
        System.out.println("输入: []");
        System.out.println("输出: " + solution.containsDuplicate(nums3));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean containsDuplicate(int[] nums) {
            Set<Integer> set = new HashSet<>();
            for (int num : nums) {
                if (!set.add(num)) return true;
            }
            return false;
        }
    }
    
    // 解答
    static class Solution {
        public boolean containsDuplicate(int[] nums) {
            Set<Integer> set = new HashSet<>();
            for (int num : nums) {
                // 如果元素已存在于集合中，add方法会返回false
                if (!set.add(num)) return true;
            }
            return false;
        }
    }
}