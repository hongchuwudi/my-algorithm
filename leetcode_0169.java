public class leetcode_0169 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {3, 2, 3};
        System.out.println("输入: [3, 2, 3]");
        System.out.println("输出: " + solution.majorityElement(nums1));
        System.out.println();
        
        // 测试用例2: 其他情况
        int[] nums2 = {2, 2, 1, 1, 1, 2, 2};
        System.out.println("输入: [2, 2, 1, 1, 1, 2, 2]");
        System.out.println("输出: " + solution.majorityElement(nums2));
        System.out.println();
        
        // 测试用例3: 单元素数组
        int[] nums3 = {5};
        System.out.println("输入: [5]");
        System.out.println("输出: " + solution.majorityElement(nums3));
    }
    
    // 提交代码
    static class Submission1 {
        public int majorityElement(int[] nums) {
            int count = 0, candidate = 0;
            for (int num : nums) {
                if (count == 0) candidate = num;
                count += (num == candidate) ? 1 : -1;
            }
            return candidate;
        }
    }
    
    // 解答
    static class Solution {
        public int majorityElement(int[] nums) {
            // 摩尔投票法
            int count = 0, candidate = 0;
            
            for (int num : nums) {
                // 如果计数为0，选择当前元素为候选
                if (count == 0) candidate = num;
                // 如果当前元素等于候选，计数加1，否则减1
                count += (num == candidate) ? 1 : -1;
            }
            
            return candidate;
        }
    }
}