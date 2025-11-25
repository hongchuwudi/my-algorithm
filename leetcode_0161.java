public class leetcode_0161 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 替换操作
        System.out.println("测试用例1: 替换操作");
        System.out.println("s = 'ab', t = 'ac' → " + solution.isOneEditDistance("ab", "ac"));
        System.out.println();
        
        // 测试用例2: 插入操作
        System.out.println("测试用例2: 插入操作");
        System.out.println("s = 'ab', t = 'abc' → " + solution.isOneEditDistance("ab", "abc"));
        System.out.println();
        
        // 测试用例3: 删除操作
        System.out.println("测试用例3: 删除操作");
        System.out.println("s = 'abc', t = 'ab' → " + solution.isOneEditDistance("abc", "ab"));
        System.out.println();
        
        // 测试用例4: 相同字符串
        System.out.println("测试用例4: 相同字符串");
        System.out.println("s = 'abc', t = 'abc' → " + solution.isOneEditDistance("abc", "abc"));
        System.out.println();
        
        // 测试用例5: 距离大于1
        System.out.println("测试用例5: 距离大于1");
        System.out.println("s = 'abc', t = 'def' → " + solution.isOneEditDistance("abc", "def"));
        System.out.println();
        
        // 测试用例6: 长度差大于1
        System.out.println("测试用例6: 长度差大于1");
        System.out.println("s = 'a', t = 'abc' → " + solution.isOneEditDistance("a", "abc"));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean isOneEditDistance(String s, String t) {
            int len1 = s.length(), len2 = t.length();
            if (Math.abs(len1 - len2) > 1) return false;
            
            for (int i = 0; i < Math.min(len1, len2); i++) {
                if (s.charAt(i) != t.charAt(i)) {
                    if (len1 == len2) return s.substring(i + 1).equals(t.substring(i + 1));
                    else if (len1 < len2) return s.substring(i).equals(t.substring(i + 1));
                    else return s.substring(i + 1).equals(t.substring(i));
                }
            }
            
            return Math.abs(len1 - len2) == 1;
        }
    }
    
    // 解答
    static class Solution {
        public boolean isOneEditDistance(String s, String t) {
            int len1 = s.length(), len2 = t.length();
            
            // 如果长度差大于1，直接返回false
            if (Math.abs(len1 - len2) > 1) return false;
            
            // 遍历两个字符串，找到第一个不同的字符
            for (int i = 0; i < Math.min(len1, len2); i++) {
                if (s.charAt(i) != t.charAt(i)) {
                    // 分情况处理：
                    // 1. 长度相同：检查剩余部分是否相同（替换操作）
                    if (len1 == len2) return s.substring(i + 1).equals(t.substring(i + 1));
                    // 2. s较短：检查s的剩余部分是否等于t从i+1开始的部分（插入操作）
                    else if (len1 < len2) return s.substring(i).equals(t.substring(i + 1));
                    // 3. s较长：检查s从i+1开始的部分是否等于t的剩余部分（删除操作）
                    else return s.substring(i + 1).equals(t.substring(i));
                }
            }
            
            // 如果前面都相同，检查长度差是否为1（处理一个字符串是另一个的前缀的情况）
            return Math.abs(len1 - len2) == 1;
        }
    }
}