import java.util.HashMap;
import java.util.Map;

public class leetcode_0205 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String s1 = "egg", t1 = "add";
        System.out.println("输入: s = \"" + s1 + "\", t = \"" + t1 + "\"");
        System.out.println("输出: " + solution.isIsomorphic(s1, t1));
        System.out.println();
        
        // 测试用例2: 不是同构
        String s2 = "foo", t2 = "bar";
        System.out.println("输入: s = \"" + s2 + "\", t = \"" + t2 + "\"");
        System.out.println("输出: " + solution.isIsomorphic(s2, t2));
        System.out.println();
        
        // 测试用例3: 相同字符串
        String s3 = "abc", t3 = "abc";
        System.out.println("输入: s = \"" + s3 + "\", t = \"" + t3 + "\"");
        System.out.println("输出: " + solution.isIsomorphic(s3, t3));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean isIsomorphic(String s, String t) {
            if (s.length() != t.length()) return false;
            
            Map<Character, Character> s2t = new HashMap<>();
            Map<Character, Character> t2s = new HashMap<>();
            
            for (int i = 0; i < s.length(); i++) {
                char c1 = s.charAt(i);
                char c2 = t.charAt(i);
                
                if (s2t.containsKey(c1) && s2t.get(c1) != c2) return false;
                if (t2s.containsKey(c2) && t2s.get(c2) != c1) return false;
                
                s2t.put(c1, c2);
                t2s.put(c2, c1);
            }
            
            return true;
        }
    }
    
    // 解答
    static class Solution {
        public boolean isIsomorphic(String s, String t) {
            if (s.length() != t.length()) return false;
            
            Map<Character, Character> s2t = new HashMap<>();
            Map<Character, Character> t2s = new HashMap<>();
            
            for (int i = 0; i < s.length(); i++) {
                char c1 = s.charAt(i);
                char c2 = t.charAt(i);
                
                // 检查s到t的映射
                if (s2t.containsKey(c1) && s2t.get(c1) != c2) return false;
                // 检查t到s的映射（双向映射确保一一对应）
                if (t2s.containsKey(c2) && t2s.get(c2) != c1) return false;
                
                s2t.put(c1, c2);
                t2s.put(c2, c1);
            }
            
            return true;
        }
    }
}