import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class leetcode_0249 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String[] strings1 = {"abc", "bcd", "acef", "xyz", "az", "ba", "a", "z"};
        System.out.println("输入: [\"abc\", \"bcd\", \"acef\", \"xyz\", \"az\", \"ba\", \"a\", \"z\"]");
        System.out.println("输出: " + solution.groupStrings(strings1));
    }
    
    // 提交代码
    static class Submission1 {
        public List<List<String>> groupStrings(String[] strings) {
            Map<String, List<String>> map = new HashMap<>();
            for (String s : strings) {
                String key = getKey(s);
                map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
            }
            return new ArrayList<>(map.values());
        }
        
        private String getKey(String s) {
            if (s.length() == 0) return "";
            char[] chars = s.toCharArray();
            int offset = chars[0] - 'a';
            for (int i = 0; i < chars.length; i++) {
                chars[i] = (char) ((chars[i] - offset + 26) % 26);
            }
            return new String(chars);
        }
    }
    
    // 解答
    static class Solution {
        public List<List<String>> groupStrings(String[] strings) {
            Map<String, List<String>> map = new HashMap<>();
            for (String s : strings) {
                // 计算每个字符串的特征键
                String key = getKey(s);
                map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
            }
            return new ArrayList<>(map.values());
        }
        
        private String getKey(String s) {
            if (s.length() == 0) return "";
            char[] chars = s.toCharArray();
            // 计算偏移量，将第一个字符调整为'a'
            int offset = chars[0] - 'a';
            for (int i = 0; i < chars.length; i++) {
                // 调整每个字符，确保结果在'a'-'z'范围内
                chars[i] = (char) ((chars[i] - offset + 26) % 26);
            }
            return new String(chars);
        }
    }
}