// https://leetcode.com/problems/implement-strstr/
/**
 * 题目: 28. Implement strStr()
 * 类型: String
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public int strStr(String haystack, String needle) {
        if (needle == null || needle.length() == 0) return 0;
        if (haystack == null || haystack.length() < needle.length()) return -1;
        for (int i = 0; i <= haystack.length() - needle.length(); i++) {
            if (haystack.substring(i, i + needle.length()).equals(needle)) {
                return i;
            }
        }
        return -1;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0028 {
    /**
     * 解决 Implement strStr() 问题
     * 算法思路: 朴素字符串匹配，逐个位置检查是否匹配
     * 时间复杂度: O(m*n)，空间复杂度: O(1)
     */
    public int solve(String haystack, String needle) {
        if (needle == null || needle.length() == 0) return 0;
        if (haystack == null || haystack.length() < needle.length()) return -1;
        for (int i = 0; i <= haystack.length() - needle.length(); i++) {
            if (haystack.substring(i, i + needle.length()).equals(needle)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        leetcode_0028 solution = new leetcode_0028();

        // 测试用例1: 基本情况
        // 输入: haystack = "hello", needle = "ll"
        // 预期输出: 2
        int result1 = solution.solve("hello", "ll");
        System.out.println("测试1: " + result1);

        // 测试用例2: 不存在
        // 输入: haystack = "aaaaa", needle = "bba"
        // 预期输出: -1
        int result2 = solution.solve("aaaaa", "bba");
        System.out.println("测试2: " + result2);

        // 测试用例3: 空needle
        // 输入: haystack = "hello", needle = ""
        // 预期输出: 0
        int result3 = solution.solve("hello", "");
        System.out.println("测试3: " + result3);

        // 测试用例4: 完全匹配
        // 输入: haystack = "hello", needle = "hello"
        // 预期输出: 0
        int result4 = solution.solve("hello", "hello");
        System.out.println("测试4: " + result4);

        // 测试用例5: 在末尾
        // 输入: haystack = "hello", needle = "lo"
        // 预期输出: 3
        int result5 = solution.solve("hello", "lo");
        System.out.println("测试5: " + result5);

        // 测试用例6: needle比haystack长
        // 输入: haystack = "hi", needle = "hello"
        // 预期输出: -1
        int result6 = solution.solve("hi", "hello");
        System.out.println("测试6: " + result6);

        // 测试用例7: 开头匹配
        // 输入: haystack = "mississippi", needle = "miss"
        // 预期输出: 0
        int result7 = solution.solve("mississippi", "miss");
        System.out.println("测试7: " + result7);
    }
}