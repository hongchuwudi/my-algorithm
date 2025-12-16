import java.util.ArrayList;
import java.util.List;

public class leetcode_0228 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {0, 1, 2, 4, 5, 7};
        System.out.println("输入: [0, 1, 2, 4, 5, 7]");
        System.out.println("输出: " + solution.summaryRanges(nums1));
        System.out.println();
        
        // 测试用例2: 所有元素都不连续
        int[] nums2 = {0, 2, 4, 6, 8};
        System.out.println("输入: [0, 2, 4, 6, 8]");
        System.out.println("输出: " + solution.summaryRanges(nums2));
        System.out.println();
        
        // 测试用例3: 空数组
        int[] nums3 = {};
        System.out.println("输入: []");
        System.out.println("输出: " + solution.summaryRanges(nums3));
    }
    
    // 提交代码
    static class Submission1 {
        public List<String> summaryRanges(int[] nums) {
            List<String> result = new ArrayList<>();
            if (nums.length == 0) return result;
            
            int start = nums[0];
            for (int i = 1; i < nums.length; i++) {
                if (nums[i] != nums[i-1] + 1) {
                    if (start == nums[i-1]) result.add(String.valueOf(start));
                    else result.add(start + "->" + nums[i-1]);
                    start = nums[i];
                }
            }
            if (start == nums[nums.length-1]) result.add(String.valueOf(start));
            else result.add(start + "->" + nums[nums.length-1]);
            
            return result;
        }
    }
    
    // 解答
    static class Solution {
        public List<String> summaryRanges(int[] nums) {
            List<String> result = new ArrayList<>();
            if (nums.length == 0) return result;
            
            int start = nums[0]; // 记录当前区间的起始值
            
            for (int i = 1; i < nums.length; i++) {
                // 如果当前元素与前一个元素不连续，结束当前区间
                if (nums[i] != nums[i-1] + 1) {
                    if (start == nums[i-1]) result.add(String.valueOf(start));
                    else result.add(start + "->" + nums[i-1]);
                    start = nums[i]; // 开始新的区间
                }
            }
            
            // 处理最后一个区间
            if (start == nums[nums.length-1]) result.add(String.valueOf(start));
            else result.add(start + "->" + nums[nums.length-1]);
            
            return result;
        }
    }
}