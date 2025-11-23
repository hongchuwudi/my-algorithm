public class leetcode_0151 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String s1 = "the sky is blue";
        System.out.println("输入: \"" + s1 + "\"");
        System.out.println("输出: \"" + solution.reverseWords(s1) + "\"");
        System.out.println();
        
        // 测试用例2: 多个空格
        String s2 = "  hello world  ";
        System.out.println("输入: \"" + s2 + "\"");
        System.out.println("输出: \"" + solution.reverseWords(s2) + "\"");
        System.out.println();
        
        // 测试用例3: 单个单词
        String s3 = "a";
        System.out.println("输入: \"" + s3 + "\"");
        System.out.println("输出: \"" + solution.reverseWords(s3) + "\"");
        System.out.println();
        
        // 测试用例4: 空字符串
        String s4 = "";
        System.out.println("输入: \"" + s4 + "\"");
        System.out.println("输出: \"" + solution.reverseWords(s4) + "\"");
        System.out.println();
        
        // 测试用例5: 只有空格
        String s5 = "   ";
        System.out.println("输入: \"" + s5 + "\"");
        System.out.println("输出: \"" + solution.reverseWords(s5) + "\"");
    }
    
    // 提交代码
    static class Submission1 {
        public String reverseWords(String s) {
            if (s == null || s.length() == 0) return "";
            
            String[] words = s.trim().split("\\s+");
            StringBuilder sb = new StringBuilder();
            
            for (int i = words.length - 1; i >= 0; i--) {
                sb.append(words[i]);
                if (i > 0) sb.append(" ");
            }
            
            return sb.toString();
        }
    }
    
    // 解答
    static class Solution {
        public String reverseWords(String s) {
            if (s == null || s.length() == 0) return "";
            
            // 去除首尾空格并按空格分割
            String[] words = s.trim().split("\\s+");
            StringBuilder sb = new StringBuilder();
            
            // 从后往前遍历，拼接单词
            for (int i = words.length - 1; i >= 0; i--) {
                sb.append(words[i]);
                if (i > 0) sb.append(" ");
            }
            
            return sb.toString();
        }
    }
}