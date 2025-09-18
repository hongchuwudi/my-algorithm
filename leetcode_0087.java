import java.util.*;

public class leetcode_0087 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        System.out.println("Test 1: s1=\"great\", s2=\"rgeat\"");
        System.out.println(solution.isScramble("great", "rgeat"));
        
        // 测试用例2: 不匹配
        System.out.println("Test 2: s1=\"abcde\", s2=\"caebd\"");
        System.out.println(solution.isScramble("abcde", "caebd"));
        
        // 测试用例3: 相同字符串
        System.out.println("Test 3: s1=\"a\", s2=\"a\"");
        System.out.println(solution.isScramble("a", "a"));
        
        // 测试用例4: 长度不同
        System.out.println("Test 4: s1=\"ab\", s2=\"a\"");
        System.out.println(solution.isScramble("ab", "a"));
        
        // 测试用例5: 长度为2的情况
        System.out.println("Test 5: s1=\"ab\", s2=\"ba\"");
        System.out.println(solution.isScramble("ab", "ba"));
    }
}

class Solution {
    public boolean isScramble(String s1, String s2) {
        if (s1 == null || s2 == null) {
            return false;
        }
        if (s1.equals(s2)) {
            return true;
        }
        if (s1.length() != s2.length()) {
            return false;
        }
        
        // 检查字符是否相同
        int[] count = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            count[s1.charAt(i) - 'a']++;
            count[s2.charAt(i) - 'a']--;
        }
        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }
        
        // 递归检查所有可能的分割点
        for (int i = 1; i < s1.length(); i++) {
            // 情况1: 不交换
            if (isScramble(s1.substring(0, i), s2.substring(0, i)) && 
                isScramble(s1.substring(i), s2.substring(i))) {
                return true;
            }
            // 情况2: 交换
            if (isScramble(s1.substring(0, i), s2.substring(s2.length() - i)) && 
                isScramble(s1.substring(i), s2.substring(0, s2.length() - i))) {
                return true;
            }
        }
        
        return false;
    }
}

// 提交答案
class Submission1 {
    public boolean isScramble(String s1, String s2) {
        if (s1 == null || s2 == null) {
            return false;
        }
        if (s1.equals(s2)) {
            return true;
        }
        if (s1.length() != s2.length()) {
            return false;
        }
        int[] count = new int[26];
        for (int i = 0; i < s1.length(); i++) {
            count[s1.charAt(i) - 'a']++;
            count[s2.charAt(i) - 'a']--;
        }
        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }
        for (int i = 1; i < s1.length(); i++) {
            if (isScramble(s1.substring(0, i), s2.substring(0, i)) && 
                isScramble(s1.substring(i), s2.substring(i))) {
                return true;
            }
            if (isScramble(s1.substring(0, i), s2.substring(s2.length() - i)) && 
                isScramble(s1.substring(i), s2.substring(0, s2.length() - i))) {
                return true;
            }
        }
        return false;
    }
}