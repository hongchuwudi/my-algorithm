import java.util.Stack;

public class leetcode_0224 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String s1 = "1 + 1";
        System.out.println("输入: \"" + s1 + "\"");
        System.out.println("输出: " + solution.calculate(s1));
        System.out.println();
        
        // 测试用例2: 带括号
        String s2 = " 2-1 + 2 ";
        System.out.println("输入: \"" + s2 + "\"");
        System.out.println("输出: " + solution.calculate(s2));
        System.out.println();
        
        // 测试用例3: 复杂表达式
        String s3 = "(1+(4+5+2)-3)+(6+8)";
        System.out.println("输入: \"" + s3 + "\"");
        System.out.println("输出: " + solution.calculate(s3));
    }
    
    // 提交代码
    static class Submission1 {
        public int calculate(String s) {
            Stack<Integer> stack = new Stack<>();
            int result = 0;
            int sign = 1;
            int i = 0;
            
            while (i < s.length()) {
                char c = s.charAt(i);
                if (Character.isDigit(c)) {
                    int num = 0;
                    while (i < s.length() && Character.isDigit(s.charAt(i))) {
                        num = num * 10 + (s.charAt(i) - '0');
                        i++;
                    }
                    result += sign * num;
                    i--;
                } else if (c == '+') {
                    sign = 1;
                } else if (c == '-') {
                    sign = -1;
                } else if (c == '(') {
                    stack.push(result);
                    stack.push(sign);
                    result = 0;
                    sign = 1;
                } else if (c == ')') {
                    result = stack.pop() * result + stack.pop();
                }
                i++;
            }
            return result;
        }
    }
    
    // 解答
    static class Solution {
        public int calculate(String s) {
            Stack<Integer> stack = new Stack<>();
            int result = 0;
            int sign = 1; // 符号
            int i = 0;
            
            while (i < s.length()) {
                char c = s.charAt(i);
                if (Character.isDigit(c)) {
                    // 解析数字
                    int num = 0;
                    while (i < s.length() && Character.isDigit(s.charAt(i))) {
                        num = num * 10 + (s.charAt(i) - '0');
                        i++;
                    }
                    result += sign * num;
                    i--; // 回退一位，因为循环会自动i++
                } else if (c == '+') {
                    sign = 1;
                } else if (c == '-') {
                    sign = -1;
                } else if (c == '(') {
                    // 保存当前结果和符号，开始新的计算
                    stack.push(result);
                    stack.push(sign);
                    result = 0;
                    sign = 1;
                } else if (c == ')') {
                    // 计算括号内的结果，并与括号外的结果合并
                    result = stack.pop() * result + stack.pop();
                }
                i++;
            }
            return result;
        }
    }
}