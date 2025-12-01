public class leetcode_0191 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int n1 = 00000000000000000000000000001011;
        System.out.println("输入: 00000000000000000000000000001011");
        System.out.println("输出: " + solution.hammingWeight(n1));
        System.out.println();
        
        // 测试用例2: 全1
        int n2 = 00000000000000000000000010000000;
        System.out.println("输入: 00000000000000000000000010000000");
        System.out.println("输出: " + solution.hammingWeight(n2));
        System.out.println();
        
        // 测试用例3: 负数
        int n3 = -3;
        System.out.println("输入: -3");
        System.out.println("输出: " + solution.hammingWeight(n3));
    }
    
    // 提交代码
    static class Submission1 {
        public int hammingWeight(int n) {
            int count = 0;
            for (int i = 0; i < 32; i++) {
                if ((n & 1) == 1) count++;
                n >>>= 1;
            }
            return count;
        }
    }
    
    // 解答
    static class Solution {
        public int hammingWeight(int n) {
            int count = 0;
            
            // 遍历32位
            for (int i = 0; i < 32; i++) {
                // 检查最低位是否为1
                if ((n & 1) == 1) count++;
                // 无符号右移一位
                n >>>= 1;
            }
            
            return count;
        }
    }
}