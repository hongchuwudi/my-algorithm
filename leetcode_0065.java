import java.util.*;

public class leetcode_0065 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 整数
        System.out.println("Test 1: \"0\"");
        System.out.println(solution.isNumber("0"));
        
        // 测试用例2: 小数
        System.out.println("Test 2: \" 0.1 \"");
        System.out.println(solution.isNumber(" 0.1 "));
        
        // 测试用例3: 科学计数法
        System.out.println("Test 3: \"2e10\"");
        System.out.println(solution.isNumber("2e10"));
        
        // 测试用例4: 无效数字
        System.out.println("Test 4: \"abc\"");
        System.out.println(solution.isNumber("abc"));
        
        // 测试用例5: 无效科学计数法
        System.out.println("Test 5: \"1a\"");
        System.out.println(solution.isNumber("1a"));
        
        // 测试用例6: 符号
        System.out.println("Test 6: \"-123\"");
        System.out.println(solution.isNumber("-123"));
        
        // 测试用例7: 小数点
        System.out.println("Test 7: \"123.456\"");
        System.out.println(solution.isNumber("123.456"));
        
        // 测试用例8: 科学计数法带符号
        System.out.println("Test 8: \"1e-10\"");
        System.out.println(solution.isNumber("1e-10"));
    }
}

class Solution {
    public boolean isNumber(String s) {
        // 去除首尾空格
        s = s.trim();
        
        boolean hasNumber = false;
        boolean hasDecimal = false;
        boolean hasExponent = false;
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            
            if (Character.isDigit(c)) {
                hasNumber = true;
            } else if (c == '.') {
                // 小数点不能重复，且不能在指数后面
                if (hasDecimal || hasExponent) {
                    return false;
                }
                hasDecimal = true;
            } else if (c == 'e' || c == 'E') {
                // 指数不能重复，且前面必须有数字
                if (hasExponent || !hasNumber) {
                    return false;
                }
                hasExponent = true;
                hasNumber = false; // 指数后面必须有数字
            } else if (c == '+' || c == '-') {
                // 符号只能出现在开头或指数后面
                if (i != 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') {
                    return false;
                }
            } else {
                // 其他字符都是无效的
                return false;
            }
        }
        
        // 最后必须有数字
        return hasNumber;
    }
}

// 提交答案
class Submission1 {
    public boolean isNumber(String s) {
        s = s.trim();
        boolean hasNumber = false;
        boolean hasDecimal = false;
        boolean hasExponent = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                hasNumber = true;
            } else if (c == '.') {
                if (hasDecimal || hasExponent) {
                    return false;
                }
                hasDecimal = true;
            } else if (c == 'e' || c == 'E') {
                if (hasExponent || !hasNumber) {
                    return false;
                }
                hasExponent = true;
                hasNumber = false;
            } else if (c == '+' || c == '-') {
                if (i != 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') {
                    return false;
                }
            } else {
                return false;
            }
        }
        return hasNumber;
    }
}