import java.util.HashMap;
import java.util.Map;

public class leetcode_0290 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String pattern1 = "abba";
        String str1 = "dog cat cat dog";
        System.out.println("输入: pattern = \"abba\", str = \"dog cat cat dog\"");
        System.out.println("输出: " + solution.wordPattern(pattern1, str1));
        System.out.println();
        
        // 测试用例2: 边界情况
        String pattern2 = "abba";
        String str2 = "dog cat cat fish";
        System.out.println("输入: pattern = \"abba\", str = \"dog cat cat fish\"");
        System.out.println("输出: " + solution.wordPattern(pattern2, str2));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean wordPattern(String pattern, String str) {
            String[] words = str.split(" ");
            if (pattern.length() != words.length) return false;
            Map<Character, String> charMap = new HashMap<>();
            Map<String, Character> wordMap = new HashMap<>();
            for (int i = 0; i < pattern.length(); i++) {
                char c = pattern.charAt(i);
                String word = words[i];
                if (!charMap.containsKey(c)) {
                    if (wordMap.containsKey(word)) return false;
                    charMap.put(c, word);
                    wordMap.put(word, c);
                } else {
                    if (!charMap.get(c).equals(word)) return false;
                }
            }
            return true;
        }
    }
    
    // 解答
    static class Solution {
        public boolean wordPattern(String pattern, String str) {
            String[] words = str.split(" ");
            // 长度不一致，直接返回false
            if (pattern.length() != words.length) return false;
            
            // 双向映射
            Map<Character, String> charMap = new HashMap<>();
            Map<String, Character> wordMap = new HashMap<>();
            
            for (int i = 0; i < pattern.length(); i++) {
                char c = pattern.charAt(i);
                String word = words[i];
                
                if (!charMap.containsKey(c)) {
                    // 字符未映射，但单词已被映射，返回false
                    if (wordMap.containsKey(word)) return false;
                    // 建立双向映射
                    charMap.put(c, word);
                    wordMap.put(word, c);
                } else {
                    // 字符已映射，检查映射是否一致
                    if (!charMap.get(c).equals(word)) return false;
                }
            }
            
            return true;
        }
    }
}