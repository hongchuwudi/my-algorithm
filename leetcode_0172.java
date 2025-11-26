public class leetcode_0172 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        System.out.println("测试用例1: 基本情况");
        System.out.println("3 → " + solution.trailingZeroes(3));
        System.out.println("5 → " + solution.trailingZeroes(5));
        System.out.println("10 → " + solution.trailingZeroes(10));
        System.out.println();
        
        // 测试用例2: 较大的数
        System.out.println("测试用例2: 较大的数");
        System.out.println("30 → " + solution.trailingZeroes(30));
        System.out.println("100 → " + solution.trailingZeroes(100));
    }
    
    // 提交代码
    static class Submission1 {
        public int trailingZeroes(int n) {
            int count = 0;
            while (n > 0) {
                n /= 5;
                count += n;
            }
            return count;
        }
    }
    
    // 解答
    static class Solution {
        public int trailingZeroes(int n) {
            int count = 0;
            
            // 统计5的倍数的个数
            while (n > 0) {
                n /= 5;
                count += n;
            }
            
            return count;
        }
    }
}