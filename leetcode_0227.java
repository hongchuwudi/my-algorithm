import java.util.Stack;

public class leetcode_0227 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String s1 = "3+2*2";
        System.out.println("输入: \"" + s1 + "\"");
        System.out.println("输出: " + solution.calculate(s1));
        System.out.println();
        
        // 测试用例2: 包含除法
        String s2 = " 3/2 ";
        System.out.println("输入: \"" + s2 + "\"");
        System.out.println("输出: " + solution.calculate(s2));
        System.out.println();
        
        // 测试用例3: 混合运算
        String s3 = " 3+5 / 2 ";
        System.out.println("输入: \"" + s3 + "\"");
        System.out.println("输出: " + solution.calculate(s3));
    }
    
    // 提交代码
    static class Submission1 {
        public int calculate(String s) {
            Stack<Integer> stack = new Stack<>();
            int num = 0;
            char sign = '+';
            
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (Character.isDigit(c)) {
                    num = num * 10 + (c - '0');
                }
                if ((!Character.isDigit(c) && c != ' ') || i == s.length() - 1) {
                    switch (sign) {
                        case '+':
                            stack.push(num);
                            break;
                        case '-':
                            stack.push(-num);
                            break;
                        case '*':
                            stack.push(stack.pop() * num);
                            break;
                        case '/':
                            stack.push(stack.pop() / num);
                            break;
                    }
                    sign = c;
                    num = 0;
                }
            }
            
            int result = 0;
            while (!stack.isEmpty()) {
                result += stack.pop();
            }
            return result;
        }
    }
    
    // 解答
    static class Solution {
        public int calculate(String s) {
            Stack<Integer> stack = new Stack<>();
            int num = 0;
            char sign = '+'; // 初始符号为加号
            
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (Character.isDigit(c)) {
                    // 解析数字
                    num = num * 10 + (c - '0');
                }
                // 当遇到运算符或到达字符串末尾时
                if ((!Character.isDigit(c) && c != ' ') || i == s.length() - 1) {
                    switch (sign) {
                        case '+':
                            stack.push(num);
                            break;
                        case '-':
                            stack.push(-num);
                            break;
                        case '*':
                            // 乘法：弹出栈顶元素与当前数字相乘
                            stack.push(stack.pop() * num);
                            break;
                        case '/':
                            // 除法：弹出栈顶元素与当前数字相除
                            stack.push(stack.pop() / num);
                            break;
                    }
                    sign = c;
                    num = 0;
                }
            }
            
            // 计算栈中所有元素的和
            int result = 0;
            while (!stack.isEmpty()) {
                result += stack.pop();
            }
            return result;
        }
    }
}