import java.util.ArrayList;
import java.util.List;

public class leetcode_0241 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String expression1 = "2-1-1";
        System.out.println("输入: \"" + expression1 + "\"");
        System.out.println("输出: " + solution.diffWaysToCompute(expression1));
        System.out.println();
        
        // 测试用例2: 包含乘法
        String expression2 = "2*3-4*5";
        System.out.println("输入: \"" + expression2 + "\"");
        System.out.println("输出: " + solution.diffWaysToCompute(expression2));
    }
    
    // 提交代码
    static class Submission1 {
        public List<Integer> diffWaysToCompute(String input) {
            List<Integer> result = new ArrayList<>();
            for (int i = 0; i < input.length(); i++) {
                char c = input.charAt(i);
                if (c == '+' || c == '-' || c == '*') {
                    List<Integer> left = diffWaysToCompute(input.substring(0, i));
                    List<Integer> right = diffWaysToCompute(input.substring(i + 1));
                    for (int l : left) {
                        for (int r : right) {
                            switch (c) {
                                case '+': result.add(l + r); break;
                                case '-': result.add(l - r); break;
                                case '*': result.add(l * r); break;
                            }
                        }
                    }
                }
            }
            if (result.isEmpty()) result.add(Integer.parseInt(input));
            return result;
        }
    }
    
    // 解答
    static class Solution {
        public List<Integer> diffWaysToCompute(String input) {
            List<Integer> result = new ArrayList<>();
            // 遍历字符串，找到运算符
            for (int i = 0; i < input.length(); i++) {
                char c = input.charAt(i);
                if (c == '+' || c == '-' || c == '*') {
                    // 递归计算左右两部分
                    List<Integer> left = diffWaysToCompute(input.substring(0, i));
                    List<Integer> right = diffWaysToCompute(input.substring(i + 1));
                    // 组合左右结果
                    for (int l : left) {
                        for (int r : right) {
                            switch (c) {
                                case '+': result.add(l + r); break;
                                case '-': result.add(l - r); break;
                                case '*': result.add(l * r); break;
                            }
                        }
                    }
                }
            }
            // 如果没有运算符，直接返回数字
            if (result.isEmpty()) result.add(Integer.parseInt(input));
            return result;
        }
    }
}