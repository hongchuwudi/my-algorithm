public class leetcode_0186 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        char[] s1 = { 't', 'h', 'e', ' ', 's', 'k', 'y', ' ', 'i', 's', ' ', 'b', 'l', 'u', 'e' };
        System.out.println("输入: " + new String(s1));
        solution.reverseWords(s1);
        System.out.println("输出: " + new String(s1));
        System.out.println();
        
        // 测试用例2: 单个单词
        char[] s2 = { 'h', 'e', 'l', 'l', 'o' };
        System.out.println("输入: " + new String(s2));
        solution.reverseWords(s2);
        System.out.println("输出: " + new String(s2));
        System.out.println();
        
        // 测试用例3: 多个空格
        char[] s3 = { 'a', ' ', 'b', ' ', 'c' };
        System.out.println("输入: " + new String(s3));
        solution.reverseWords(s3);
        System.out.println("输出: " + new String(s3));
    }
    
    // 提交代码
    static class Submission1 {
        public void reverseWords(char[] s) {
            reverse(s, 0, s.length - 1);
            int start = 0;
            for (int i = 0; i <= s.length; i++) {
                if (i == s.length || s[i] == ' ') {
                    reverse(s, start, i - 1);
                    start = i + 1;
                }
            }
        }
        
        private void reverse(char[] s, int start, int end) {
            while (start < end) {
                char temp = s[start];
                s[start] = s[end];
                s[end] = temp;
                start++;
                end--;
            }
        }
    }
    
    // 解答
    static class Solution {
        public void reverseWords(char[] s) {
            // 先反转整个字符串
            reverse(s, 0, s.length - 1);
            
            // 再反转每个单词
            int start = 0;
            for (int i = 0; i <= s.length; i++) {
                if (i == s.length || s[i] == ' ') {
                    reverse(s, start, i - 1);
                    start = i + 1;
                }
            }
        }
        
        // 反转字符数组的指定范围
        private void reverse(char[] s, int start, int end) {
            while (start < end) {
                char temp = s[start];
                s[start] = s[end];
                s[end] = temp;
                start++;
                end--;
            }
        }
    }
}