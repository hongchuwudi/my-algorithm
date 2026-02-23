public class leetcode_0268 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {3, 0, 1};
        System.out.println("输入: [3, 0, 1]");
        System.out.println("输出: " + solution.missingNumber(nums1));
        System.out.println();
        
        // 测试用例2: 包含0的情况
        int[] nums2 = {0, 1};
        System.out.println("输入: [0, 1]");
        System.out.println("输出: " + solution.missingNumber(nums2));
        System.out.println();
        
        // 测试用例3: 边界情况
        int[] nums3 = {9, 6, 4, 2, 3, 5, 7, 0, 1};
        System.out.println("输入: [9, 6, 4, 2, 3, 5, 7, 0, 1]");
        System.out.println("输出: " + solution.missingNumber(nums3));
    }
    
    // 提交代码
    static class Submission1 {
        public int missingNumber(int[] nums) {
            int n = nums.length;
            int sum = n * (n + 1) / 2;
            for (int num : nums) sum -= num;
            return sum;
        }
    }
    
    // 解答
    static class Solution {
        public int missingNumber(int[] nums) {
            int n = nums.length;
            // 计算0到n的和
            int sum = n * (n + 1) / 2;
            // 减去数组中所有元素的和，得到缺失的数
            for (int num : nums) sum -= num;
            return sum;
        }
    }
}