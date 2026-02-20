import java.util.HashMap;
import java.util.Map;

public class leetcode_0266 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 可以构成回文
        String s1 = "code";
        System.out.println("输入: \"" + s1 + "\"");
        System.out.println("输出: " + solution.canPermutePalindrome(s1));
        System.out.println();
        
        // 测试用例2: 可以构成回文
        String s2 = "aab";
        System.out.println("输入: \"" + s2 + "\"");
        System.out.println("输出: " + solution.canPermutePalindrome(s2));
        System.out.println();
        
        // 测试用例3: 可以构成回文
        String s3 = "carerac";
        System.out.println("输入: \"" + s3 + "\"");
        System.out.println("输出: " + solution.canPermutePalindrome(s3));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean canPermutePalindrome(String s) {
            Map<Character, Integer> map = new HashMap<>();
            for (char c : s.toCharArray()) {
                map.put(c, map.getOrDefault(c, 0) + 1);
            }
            int count = 0;
            for (int value : map.values()) {
                if (value % 2 == 1) count++;
            }
            return count <= 1;
        }
    }
    
    // 解答
    static class Solution {
        public boolean canPermutePalindrome(String s) {
            // 统计每个字符出现的次数
            Map<Character, Integer> map = new HashMap<>();
            for (char c : s.toCharArray()) {
                map.put(c, map.getOrDefault(c, 0) + 1);
            }
            
            // 计算出现奇数次的字符个数
            int count = 0;
            for (int value : map.values()) {
                if (value % 2 == 1) count++;
            }
            
            // 回文排列的条件：出现奇数次的字符个数不超过1
            return count <= 1;
        }
    }
}