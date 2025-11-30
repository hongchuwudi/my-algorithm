public class leetcode_0190 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int n1 = 43261596; // 二进制: 00000010100101000001111010011100
        System.out.println("输入: 43261596");
        System.out.println("输出: " + solution.reverseBits(n1)); // 964176192
        System.out.println();
        
        // 测试用例2: 全1
        int n2 = -1; // 二进制: 11111111111111111111111111111111
        System.out.println("输入: -1");
        System.out.println("输出: " + solution.reverseBits(n2));
        System.out.println();
        
        // 测试用例3: 全0
        int n3 = 0;
        System.out.println("输入: 0");
        System.out.println("输出: " + solution.reverseBits(n3));
    }
    
    // 提交代码
    static class Submission1 {
        public int reverseBits(int n) {
            int result = 0;
            for (int i = 0; i < 32; i++) {
                result <<= 1;
                result |= (n & 1);
                n >>>= 1;
            }
            return result;
        }
    }
    
    // 解答
    static class Solution {
        public int reverseBits(int n) {
            int result = 0;
            
            // 遍历32位
            for (int i = 0; i < 32; i++) {
                // 结果左移一位，为新位腾出空间
                result <<= 1;
                // 取n的最低位，加到结果中
                result |= (n & 1);
                // n右移一位（无符号右移）
                n >>>= 1;
            }
            
            return result;
        }
    }
}