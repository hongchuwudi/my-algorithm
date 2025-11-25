import java.util.ArrayList;
import java.util.List;

public class leetcode_0163 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {0, 1, 3, 50, 75};
        int lower1 = 0, upper1 = 99;
        System.out.println("输入: nums = [0, 1, 3, 50, 75], lower = 0, upper = 99");
        System.out.println("输出: " + solution.findMissingRanges(nums1, lower1, upper1));
        System.out.println();
        
        // 测试用例2: 空数组
        int[] nums2 = {};
        int lower2 = 1, upper2 = 1;
        System.out.println("输入: nums = [], lower = 1, upper = 1");
        System.out.println("输出: " + solution.findMissingRanges(nums2, lower2, upper2));
        System.out.println();
        
        // 测试用例3: 连续数组
        int[] nums3 = {1, 2, 3, 4, 5};
        int lower3 = 1, upper3 = 5;
        System.out.println("输入: nums = [1, 2, 3, 4, 5], lower = 1, upper = 5");
        System.out.println("输出: " + solution.findMissingRanges(nums3, lower3, upper3));
        System.out.println();
        
        // 测试用例4: 范围在两端
        int[] nums4 = {2, 3, 4};
        int lower4 = 0, upper4 = 5;
        System.out.println("输入: nums = [2, 3, 4], lower = 0, upper = 5");
        System.out.println("输出: " + solution.findMissingRanges(nums4, lower4, upper4));
    }
    
    // 提交代码
    static class Submission1 {
        public List<String> findMissingRanges(int[] nums, int lower, int upper) {
            List<String> result = new ArrayList<>();
            long prev = lower - 1;
            
            for (int i = 0; i <= nums.length; i++) {
                long curr = (i < nums.length) ? nums[i] : upper + 1;
                if (curr - prev > 1) {
                    result.add(formatRange(prev + 1, curr - 1));
                }
                prev = curr;
            }
            
            return result;
        }
        
        private String formatRange(long start, long end) {
            return (start == end) ? String.valueOf(start) : start + "->" + end;
        }
    }
    
    // 解答
    static class Solution {
        public List<String> findMissingRanges(int[] nums, int lower, int upper) {
            List<String> result = new ArrayList<>();
            long prev = lower - 1; // 前一个元素，初始为lower-1
            
            // 遍历数组，包括处理末尾情况
            for (int i = 0; i <= nums.length; i++) {
                // 当前元素：如果是数组末尾，则为upper+1
                long curr = (i < nums.length) ? nums[i] : upper + 1;
                
                // 如果当前元素与前一个元素的差大于1，说明有缺失区间
                if (curr - prev > 1) {
                    result.add(formatRange(prev + 1, curr - 1));
                }
                
                prev = curr;
            }
            
            return result;
        }
        
        // 格式化区间
        private String formatRange(long start, long end) {
            return (start == end) ? String.valueOf(start) : start + "->" + end;
        }
    }
}