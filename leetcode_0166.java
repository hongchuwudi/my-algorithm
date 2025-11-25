import java.util.HashMap;
import java.util.Map;

public class leetcode_0166 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        System.out.println("测试用例1: 基本情况");
        System.out.println("numerator = 1, denominator = 2 → " + solution.fractionToDecimal(1, 2));
        System.out.println();
        
        // 测试用例2: 循环小数
        System.out.println("测试用例2: 循环小数");
        System.out.println("numerator = 1, denominator = 3 → " + solution.fractionToDecimal(1, 3));
        System.out.println("numerator = 2, denominator = 11 → " + solution.fractionToDecimal(2, 11));
        System.out.println();
        
        // 测试用例3: 负数
        System.out.println("测试用例3: 负数");
        System.out.println("numerator = -1, denominator = 2 → " + solution.fractionToDecimal(-1, 2));
        System.out.println("numerator = 1, denominator = -2 → " + solution.fractionToDecimal(1, -2));
        System.out.println("numerator = -1, denominator = -2 → " + solution.fractionToDecimal(-1, -2));
        System.out.println();
        
        // 测试用例4: 整数
        System.out.println("测试用例4: 整数");
        System.out.println("numerator = 4, denominator = 2 → " + solution.fractionToDecimal(4, 2));
        System.out.println("numerator = 0, denominator = 1 → " + solution.fractionToDecimal(0, 1));
    }
    
    // 提交代码
    static class Submission1 {
        public String fractionToDecimal(int numerator, int denominator) {
            if (numerator == 0) return "0";
            
            StringBuilder sb = new StringBuilder();
            if ((numerator < 0) ^ (denominator < 0)) sb.append('-');
            
            long num = Math.abs((long) numerator);
            long den = Math.abs((long) denominator);
            
            sb.append(num / den);
            long remainder = num % den;
            if (remainder == 0) return sb.toString();
            
            sb.append('.');
            Map<Long, Integer> map = new HashMap<>();
            while (remainder != 0) {
                if (map.containsKey(remainder)) {
                    sb.insert(map.get(remainder), "(");
                    sb.append(")");
                    break;
                }
                map.put(remainder, sb.length());
                remainder *= 10;
                sb.append(remainder / den);
                remainder %= den;
            }
            
            return sb.toString();
        }
    }
    
    // 解答
    static class Solution {
        public String fractionToDecimal(int numerator, int denominator) {
            if (numerator == 0) return "0";
            
            StringBuilder sb = new StringBuilder();
            // 处理符号
            if ((numerator < 0) ^ (denominator < 0)) sb.append('-');
            
            // 转换为长整型避免溢出
            long num = Math.abs((long) numerator);
            long den = Math.abs((long) denominator);
            
            // 整数部分
            sb.append(num / den);
            long remainder = num % den;
            if (remainder == 0) return sb.toString();
            
            // 小数部分
            sb.append('.');
            Map<Long, Integer> map = new HashMap<>(); // 记录余数和对应的位置
            
            while (remainder != 0) {
                // 如果余数重复出现，说明开始循环
                if (map.containsKey(remainder)) {
                    sb.insert(map.get(remainder), "(");
                    sb.append(")");
                    break;
                }
                // 记录当前余数的位置
                map.put(remainder, sb.length());
                // 余数乘以10继续计算
                remainder *= 10;
                sb.append(remainder / den);
                remainder %= den;
            }
            
            return sb.toString();
        }
    }
}