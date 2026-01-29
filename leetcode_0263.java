public class leetcode_0263 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 是丑数
        int num1 = 6;
        System.out.println("输入: " + num1);
        System.out.println("输出: " + solution.isUgly(num1));
        System.out.println();
        
        // 测试用例2: 不是丑数
        int num2 = 8;
        System.out.println("输入: " + num2);
        System.out.println("输出: " + solution.isUgly(num2));
        System.out.println();
        
        // 测试用例3: 不是丑数
        int num3 = 14;
        System.out.println("输入: " + num3);
        System.out.println("输出: " + solution.isUgly(num3));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean isUgly(int num) {
            if (num <= 0) return false;
            while (num % 2 == 0) num /= 2;
            while (num % 3 == 0) num /= 3;
            while (num % 5 == 0) num /= 5;
            return num == 1;
        }
    }
    
    // 解答
    static class Solution {
        public boolean isUgly(int num) {
            if (num <= 0) return false;
            
            // 连续除以2、3、5
            while (num % 2 == 0) num /= 2;
            while (num % 3 == 0) num /= 3;
            while (num % 5 == 0) num /= 5;
            
            // 如果最终结果是1，说明是丑数
            return num == 1;
        }
    }
}