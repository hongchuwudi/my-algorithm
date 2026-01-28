public class leetcode_0260 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] nums1 = {1, 2, 1, 3, 2, 5};
        System.out.println("输入: [1, 2, 1, 3, 2, 5]");
        int[] result1 = solution.singleNumber(nums1);
        System.out.println("输出: [" + result1[0] + ", " + result1[1] + "]");
    }
    
    // 提交代码
    static class Submission1 {
        public int[] singleNumber(int[] nums) {
            int xor = 0;
            for (int num : nums) xor ^= num;
            int mask = xor & -xor;
            int[] result = {0, 0};
            for (int num : nums) {
                if ((num & mask) == 0) result[0] ^= num;
                else result[1] ^= num;
            }
            return result;
        }
    }
    
    // 解答
    static class Solution {
        public int[] singleNumber(int[] nums) {
            // 计算所有数的异或结果，得到两个不同数的异或值
            int xor = 0;
            for (int num : nums) xor ^= num;
            
            // 找到最低位的1，用于分组
            int mask = xor & -xor;
            
            // 初始化结果数组
            int[] result = {0, 0};
            
            // 按mask分组异或
            for (int num : nums) {
                if ((num & mask) == 0) result[0] ^= num;
                else result[1] ^= num;
            }
            
            return result;
        }
    }
}