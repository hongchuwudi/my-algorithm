public class leetcode_0233 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int n1 = 13;
        System.out.println("输入: " + n1);
        System.out.println("输出: " + solution.countDigitOne(n1));
        System.out.println();
        
        // 测试用例2: 边界情况
        int n2 = 0;
        System.out.println("输入: " + n2);
        System.out.println("输出: " + solution.countDigitOne(n2));
        System.out.println();
        
        // 测试用例3: 较大的数
        int n3 = 100;
        System.out.println("输入: " + n3);
        System.out.println("输出: " + solution.countDigitOne(n3));
    }
    
    // 提交代码
    static class Submission1 {
        public int countDigitOne(int n) {
            int count = 0;
            for (long i = 1; i <= n; i *= 10) {
                long divider = i * 10;
                count += (n / divider) * i + Math.min(Math.max(n % divider - i + 1, 0), i);
            }
            return count;
        }
    }
    
    // 解答
    static class Solution {
        public int countDigitOne(int n) {
            int count = 0;
            // 从个位开始，逐位计算1的个数
            for (long i = 1; i <= n; i *= 10) {
                long divider = i * 10;
                // 高位部分
                count += (n / divider) * i;
                // 低位部分
                count += Math.min(Math.max(n % divider - i + 1, 0), i);
            }
            return count;
        }
    }
}