public class leetcode_0242 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 是异位词
        String s1 = "anagram", t1 = "nagaram";
        System.out.println("输入: s = \"" + s1 + "\", t = \"" + t1 + "\"");
        System.out.println("输出: " + solution.isAnagram(s1, t1));
        System.out.println();
        
        // 测试用例2: 不是异位词
        String s2 = "rat", t2 = "car";
        System.out.println("输入: s = \"" + s2 + "\", t = \"" + t2 + "\"");
        System.out.println("输出: " + solution.isAnagram(s2, t2));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean isAnagram(String s, String t) {
            if (s.length() != t.length()) return false;
            int[] count = new int[26];
            for (int i = 0; i < s.length(); i++) {
                count[s.charAt(i) - 'a']++;
                count[t.charAt(i) - 'a']--;
            }
            for (int c : count) {
                if (c != 0) return false;
            }
            return true;
        }
    }
    
    // 解答
    static class Solution {
        public boolean isAnagram(String s, String t) {
            if (s.length() != t.length()) return false;
            // 统计每个字符的出现次数
            int[] count = new int[26];
            for (int i = 0; i < s.length(); i++) {
                count[s.charAt(i) - 'a']++;
                count[t.charAt(i) - 'a']--;
            }
            // 检查所有字符的计数是否为0
            for (int c : count) {
                if (c != 0) return false;
            }
            return true;
        }
    }
}