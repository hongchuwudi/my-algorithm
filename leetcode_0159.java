import java.util.HashMap;
import java.util.Map;

public class leetcode_0159 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String s1 = "eceba";
        System.out.println("输入: " + s1);
        System.out.println("输出: " + solution.lengthOfLongestSubstringTwoDistinct(s1));
        System.out.println();
        
        // 测试用例2: 只有一个字符
        String s2 = "aaaaa";
        System.out.println("输入: " + s2);
        System.out.println("输出: " + solution.lengthOfLongestSubstringTwoDistinct(s2));
        System.out.println();
        
        // 测试用例3: 两个字符交替
        String s3 = "abababab";
        System.out.println("输入: " + s3);
        System.out.println("输出: " + solution.lengthOfLongestSubstringTwoDistinct(s3));
        System.out.println();
        
        // 测试用例4: 空字符串
        String s4 = "";
        System.out.println("输入: " + s4);
        System.out.println("输出: " + solution.lengthOfLongestSubstringTwoDistinct(s4));
        System.out.println();
        
        // 测试用例5: 三个不同字符
        String s5 = "abcabcabc";
        System.out.println("输入: " + s5);
        System.out.println("输出: " + solution.lengthOfLongestSubstringTwoDistinct(s5));
    }
    
    // 提交代码
    static class Submission1 {
        public int lengthOfLongestSubstringTwoDistinct(String s) {
            if (s == null || s.length() == 0) return 0;
            
            Map<Character, Integer> map = new HashMap<>();
            int left = 0, max = 0;
            
            for (int right = 0; right < s.length(); right++) {
                char c = s.charAt(right);
                map.put(c, map.getOrDefault(c, 0) + 1);
                
                while (map.size() > 2) {
                    char leftChar = s.charAt(left);
                    map.put(leftChar, map.get(leftChar) - 1);
                    if (map.get(leftChar) == 0) map.remove(leftChar);
                    left++;
                }
                
                max = Math.max(max, right - left + 1);
            }
            
            return max;
        }
    }
    
    // 解答
    static class Solution {
        public int lengthOfLongestSubstringTwoDistinct(String s) {
            if (s == null || s.length() == 0) return 0;
            
            Map<Character, Integer> map = new HashMap<>(); // 记录每个字符的出现次数
            int left = 0, max = 0; // left是窗口左边界，max是最大长度
            
            for (int right = 0; right < s.length(); right++) {
                char c = s.charAt(right);
                // 更新当前字符的计数
                map.put(c, map.getOrDefault(c, 0) + 1);
                
                // 如果字符种类超过2，移动左边界
                while (map.size() > 2) {
                    char leftChar = s.charAt(left);
                    map.put(leftChar, map.get(leftChar) - 1);
                    // 如果计数为0，从map中移除
                    if (map.get(leftChar) == 0) map.remove(leftChar);
                    left++;
                }
                
                // 更新最大长度
                max = Math.max(max, right - left + 1);
            }
            
            return max;
        }
    }
}