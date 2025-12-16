import java.util.ArrayList;
import java.util.List;

public class leetcode_0229 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {3, 2, 3};
        System.out.println("输入: [3, 2, 3]");
        System.out.println("输出: " + solution.majorityElement(nums1));
        System.out.println();
        
        // 测试用例2: 有两个多数元素
        int[] nums2 = {1, 1, 1, 3, 3, 2, 2, 2};
        System.out.println("输入: [1, 1, 1, 3, 3, 2, 2, 2]");
        System.out.println("输出: " + solution.majorityElement(nums2));
        System.out.println();
        
        // 测试用例3: 无多数元素
        int[] nums3 = {1, 2, 3, 4};
        System.out.println("输入: [1, 2, 3, 4]");
        System.out.println("输出: " + solution.majorityElement(nums3));
    }
    
    // 提交代码
    static class Submission1 {
        public List<Integer> majorityElement(int[] nums) {
            List<Integer> result = new ArrayList<>();
            if (nums == null || nums.length == 0) return result;
            
            int candidate1 = 0, candidate2 = 0;
            int count1 = 0, count2 = 0;
            
            for (int num : nums) {
                if (num == candidate1) count1++;
                else if (num == candidate2) count2++;
                else if (count1 == 0) { candidate1 = num; count1 = 1; }
                else if (count2 == 0) { candidate2 = num; count2 = 1; }
                else { count1--; count2--; }
            }
            
            count1 = 0; count2 = 0;
            for (int num : nums) {
                if (num == candidate1) count1++;
                else if (num == candidate2) count2++;
            }
            
            if (count1 > nums.length / 3) result.add(candidate1);
            if (count2 > nums.length / 3) result.add(candidate2);
            
            return result;
        }
    }
    
    // 解答
    static class Solution {
        public List<Integer> majorityElement(int[] nums) {
            List<Integer> result = new ArrayList<>();
            if (nums == null || nums.length == 0) return result;
            
            // 摩尔投票法，最多有两个元素可能超过n/3
            int candidate1 = 0, candidate2 = 0;
            int count1 = 0, count2 = 0;
            
            for (int num : nums) {
                if (num == candidate1) count1++;
                else if (num == candidate2) count2++;
                else if (count1 == 0) { candidate1 = num; count1 = 1; }
                else if (count2 == 0) { candidate2 = num; count2 = 1; }
                else { count1--; count2--; }
            }
            
            // 验证候选元素是否真的超过n/3
            count1 = 0; count2 = 0;
            for (int num : nums) {
                if (num == candidate1) count1++;
                else if (num == candidate2) count2++;
            }
            
            if (count1 > nums.length / 3) result.add(candidate1);
            if (count2 > nums.length / 3) result.add(candidate2);
            
            return result;
        }
    }
}