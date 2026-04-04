import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class leetcode_0291 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String pattern1 = "abab";
        String str1 = "redblueredblue";
        System.out.println("输入: pattern = \"abab\", str = \"redblueredblue\"");
        System.out.println("输出: " + solution.wordPatternMatch(pattern1, str1));
        System.out.println();
        
        // 测试用例2: 边界情况
        String pattern2 = "aaaa";
        String str2 = "asdasdasdasd";
        System.out.println("输入: pattern = \"aaaa\", str = \"asdasdasdasd\"");
        System.out.println("输出: " + solution.wordPatternMatch(pattern2, str2));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean wordPatternMatch(String pattern, String str) {
            Map<Character, String> map = new HashMap<>();
            Set<String> set = new HashSet<>();
            return backtrack(pattern, 0, str, 0, map, set);
        }
        
        private boolean backtrack(String pattern, int pIdx, String str, int sIdx, Map<Character, String> map, Set<String> set) {
            if (pIdx == pattern.length() && sIdx == str.length()) return true;
            if (pIdx == pattern.length() || sIdx == str.length()) return false;
            
            char c = pattern.charAt(pIdx);
            if (map.containsKey(c)) {
                String word = map.get(c);
                if (sIdx + word.length() > str.length() || !str.substring(sIdx, sIdx + word.length()).equals(word)) {
                    return false;
                }
                return backtrack(pattern, pIdx + 1, str, sIdx + word.length(), map, set);
            } else {
                for (int i = sIdx + 1; i <= str.length(); i++) {
                    String word = str.substring(sIdx, i);
                    if (set.contains(word)) continue;
                    map.put(c, word);
                    set.add(word);
                    if (backtrack(pattern, pIdx + 1, str, i, map, set)) {
                        return true;
                    }
                    map.remove(c);
                    set.remove(word);
                }
                return false;
            }
        }
    }
    
    // 解答
    static class Solution {
        public boolean wordPatternMatch(String pattern, String str) {
            Map<Character, String> map = new HashMap<>();
            Set<String> set = new HashSet<>();
            return backtrack(pattern, 0, str, 0, map, set);
        }
        
        private boolean backtrack(String pattern, int pIdx, String str, int sIdx, Map<Character, String> map, Set<String> set) {
            // 终止条件
            if (pIdx == pattern.length() && sIdx == str.length()) return true;
            if (pIdx == pattern.length() || sIdx == str.length()) return false;
            
            char c = pattern.charAt(pIdx);
            
            if (map.containsKey(c)) {
                // 字符已映射，检查是否匹配
                String word = map.get(c);
                if (sIdx + word.length() > str.length() || !str.substring(sIdx, sIdx + word.length()).equals(word)) {
                    return false;
                }
                return backtrack(pattern, pIdx + 1, str, sIdx + word.length(), map, set);
            } else {
                // 字符未映射，尝试所有可能的子串
                for (int i = sIdx + 1; i <= str.length(); i++) {
                    String word = str.substring(sIdx, i);
                    // 避免不同字符映射到同一单词
                    if (set.contains(word)) continue;
                    
                    // 建立映射
                    map.put(c, word);
                    set.add(word);
                    
                    if (backtrack(pattern, pIdx + 1, str, i, map, set)) {
                        return true;
                    }
                    
                    // 回溯
                    map.remove(c);
                    set.remove(word);
                }
                return false;
            }
        }
    }
}