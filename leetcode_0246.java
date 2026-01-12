import java.util.HashMap;
import java.util.Map;

public class leetcode_0246 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 是中心对称数
        String num1 = "69";
        System.out.println("输入: \"" + num1 + "\"");
        System.out.println("输出: " + solution.isStrobogrammatic(num1));
        System.out.println();
        
        // 测试用例2: 不是中心对称数
        String num2 = "88";
        System.out.println("输入: \"" + num2 + "\"");
        System.out.println("输出: " + solution.isStrobogrammatic(num2));
        System.out.println();
        
        // 测试用例3: 包含无效字符
        String num3 = "25";
        System.out.println("输入: \"" + num3 + "\"");
        System.out.println("输出: " + solution.isStrobogrammatic(num3));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean isStrobogrammatic(String num) {
            Map<Character, Character> map = new HashMap<>();
            map.put('0', '0');
            map.put('1', '1');
            map.put('6', '9');
            map.put('8', '8');
            map.put('9', '6');
            
            int left = 0, right = num.length() - 1;
            while (left <= right) {
                char c1 = num.charAt(left);
                char c2 = num.charAt(right);
                if (!map.containsKey(c1) || map.get(c1) != c2) return false;
                left++;
                right--;
            }
            return true;
        }
    }
    
    // 解答
    static class Solution {
        public boolean isStrobogrammatic(String num) {
            // 定义中心对称的字符映射
            Map<Character, Character> map = new HashMap<>();
            map.put('0', '0');
            map.put('1', '1');
            map.put('6', '9');
            map.put('8', '8');
            map.put('9', '6');
            
            // 双指针判断
            int left = 0, right = num.length() - 1;
            while (left <= right) {
                char c1 = num.charAt(left);
                char c2 = num.charAt(right);
                if (!map.containsKey(c1) || map.get(c1) != c2) return false;
                left++;
                right--;
            }
            return true;
        }
    }
}