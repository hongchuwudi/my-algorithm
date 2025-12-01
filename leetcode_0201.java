public class leetcode_0201 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int m1 = 5, n1 = 7;
        System.out.println("输入: m = " + m1 + ", n = " + n1);
        System.out.println("输出: " + solution.rangeBitwiseAnd(m1, n1));
        System.out.println();
        
        // 测试用例2: 边界情况
        int m2 = 0, n2 = 1;
        System.out.println("输入: m = " + m2 + ", n = " + n2);
        System.out.println("输出: " + solution.rangeBitwiseAnd(m2, n2));
        System.out.println();
        
        // 测试用例3: 相同数字
        int m3 = 10, n3 = 10;
        System.out.println("输入: m = " + m3 + ", n = " + n3);
        System.out.println("输出: " + solution.rangeBitwiseAnd(m3, n3));
    }
    
    // 提交代码
    static class Submission1 {
        public int rangeBitwiseAnd(int m, int n) {
            int shift = 0;
            while (m < n) {
                m >>= 1;
                n >>= 1;
                shift++;
            }
            return m << shift;
        }
    }
    
    // 解答
    static class Solution {
        public int rangeBitwiseAnd(int m, int n) {
            int shift = 0;
            
            // 找到m和n的公共前缀
            // 当m小于n时，说明有某个位不同，结果该位为0
            while (m < n) {
                m >>= 1;
                n >>= 1;
                shift++;
            }
            
            // 左移回来
            return m << shift;
        }
    }
}