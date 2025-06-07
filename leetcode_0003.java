// https://leetcode.com/problems/longest-substring-without-repeating-characters/
/**
 * 题目: 3. Longest Substring Without Repeating Characters
 * 类型: String
 */

import java.util.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0, right = 0, max = 0;
        while (right < s.length()) {
            if (!set.contains(s.charAt(right))) {
                set.add(s.charAt(right++));
                max = Math.max(max, set.size());
            } else {
                set.remove(s.charAt(left++));
            }
        }
        return max;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0003 {
    /**
     * 解决 Longest Substring Without Repeating Characters 问题
     * 算法思路: 滑动窗口，使用HashSet维护不含重复字符的窗口
     * 时间复杂度: O(n)，空间复杂度: O(min(m, n))，其中m为字符集大小
     */
    public int solve(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0, right = 0, max = 0;
        while (right < s.length()) {
            if (!set.contains(s.charAt(right))) {
                set.add(s.charAt(right++));
                max = Math.max(max, set.size());
            } else {
                set.remove(s.charAt(left++));
            }
        }
        return max;
    }

    public static void main(String[] args) {
        leetcode_0003 solution = new leetcode_0003();

        // 测试用例1: 基本情况
        // 输入: "abcabcbb"
        // 预期输出: 3 ("abc")
        String s1 = "abcabcbb";
        int result1 = solution.solve(s1);
        System.out.println("测试1: " + result1); // 3

        // 测试用例2: 全相同字符
        // 输入: "bbbbb"
        // 预期输出: 1 ("b")
        String s2 = "bbbbb";
        int result2 = solution.solve(s2);
        System.out.println("测试2: " + result2); // 1

        // 测试用例3: 无重复
        // 输入: "pwwkew"
        // 预期输出: 3 ("wke")
        String s3 = "pwwkew";
        int result3 = solution.solve(s3);
        System.out.println("测试3: " + result3); // 3

        // 测试用例4: 空字符串
        // 输入: ""
        // 预期输出: 0
        String s4 = "";
        int result4 = solution.solve(s4);
        System.out.println("测试4: " + result4); // 0

        // 测试用例5: 包含空格和特殊字符
        // 输入: "a b a"
        // 预期输出: 3 ("a b")
        String s5 = "a b a";
        int result5 = solution.solve(s5);
        System.out.println("测试5: " + result5); // 3

        // 测试用例6: 全是不同字符
        // 输入: "abcdef"
        // 预期输出: 6
        String s6 = "abcdef";
        int result6 = solution.solve(s6);
        System.out.println("测试6: " + result6); // 6
    }
}