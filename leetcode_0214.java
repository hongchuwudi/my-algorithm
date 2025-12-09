public class leetcode_0214 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String s1 = "aacecaaa";
        System.out.println("输入: \"" + s1 + "\"");
        System.out.println("输出: \"" + solution.shortestPalindrome(s1) + "\"");
        System.out.println();
        
        // 测试用例2: 无回文前缀
        String s2 = "abcd";
        System.out.println("输入: \"" + s2 + "\"");
        System.out.println("输出: \"" + solution.shortestPalindrome(s2) + "\"");
        System.out.println();
        
        // 测试用例3: 本身就是回文
        String s3 = "racecar";
        System.out.println("输入: \"" + s3 + "\"");
        System.out.println("输出: \"" + solution.shortestPalindrome(s3) + "\"");
    }
    
    // 提交代码
    static class Submission1 {
        public String shortestPalindrome(String s) {
            String rev = new StringBuilder(s).reverse().toString();
            String combined = s + "#" + rev;
            int[] prefix = new int[combined.length()];
            
            for (int i = 1; i < combined.length(); i++) {
                int j = prefix[i - 1];
                while (j > 0 && combined.charAt(i) != combined.charAt(j)) j = prefix[j - 1];
                if (combined.charAt(i) == combined.charAt(j)) j++;
                prefix[i] = j;
            }
            
            return rev.substring(0, s.length() - prefix[combined.length() - 1]) + s;
        }
    }
    
    // 解答
    static class Solution {
        public String shortestPalindrome(String s) {
            if (s == null || s.isEmpty()) return s;
            
            // 反转字符串
            String rev = new StringBuilder(s).reverse().toString();
            // 构造组合字符串，用#分隔避免重叠
            String combined = s + "#" + rev;
            // 计算前缀函数
            int[] prefix = new int[combined.length()];
            
            for (int i = 1; i < combined.length(); i++) {
                int j = prefix[i - 1];
                while (j > 0 && combined.charAt(i) != combined.charAt(j)) j = prefix[j - 1];
                if (combined.charAt(i) == combined.charAt(j)) j++;
                prefix[i] = j;
            }
            
            // 找到最长前缀回文的长度，然后拼接结果
            return rev.substring(0, s.length() - prefix[combined.length() - 1]) + s;
        }
    }
}