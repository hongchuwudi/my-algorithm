public class leetcode_0231 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 是2的幂
        int n1 = 16;
        System.out.println("输入: " + n1);
        System.out.println("输出: " + solution.isPowerOfTwo(n1));
        System.out.println();
        
        // 测试用例2: 不是2的幂
        int n2 = 218;
        System.out.println("输入: " + n2);
        System.out.println("输出: " + solution.isPowerOfTwo(n2));
        System.out.println();
        
        // 测试用例3: 边界情况
        int n3 = 1;
        System.out.println("输入: " + n3);
        System.out.println("输出: " + solution.isPowerOfTwo(n3));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean isPowerOfTwo(int n) {
            if (n <= 0) return false;
            return (n & (n - 1)) == 0;
        }
    }
    
    // 解答
    static class Solution {
        public boolean isPowerOfTwo(int n) {
            if (n <= 0) return false;
            // 2的幂的二进制表示中只有一个1
            // n & (n-1)会将最低位的1变为0
            return (n & (n - 1)) == 0;
        }
    }
}