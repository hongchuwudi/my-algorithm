public class leetcode_0258 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int num1 = 38;
        System.out.println("输入: " + num1);
        System.out.println("输出: " + solution.addDigits(num1));
        System.out.println();
        
        // 测试用例2: 一位数
        int num2 = 0;
        System.out.println("输入: " + num2);
        System.out.println("输出: " + solution.addDigits(num2));
    }
    
    // 提交代码
    static class Submission1 {
        public int addDigits(int num) {
            if (num == 0) return 0;
            if (num % 9 == 0) return 9;
            return num % 9;
        }
    }
    
    // 解答
    static class Solution {
        public int addDigits(int num) {
            if (num == 0) return 0;
            // 数字根公式：如果能被9整除，结果是9，否则是余数
            if (num % 9 == 0) return 9;
            return num % 9;
        }
    }
}