// https://leetcode.com/problems/longest-common-prefix/
/**
 * 题目: 14. Longest Common Prefix
 * 类型: String
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) return "";
            }
        }
        return prefix;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0014 {
    /**
     * 解决 Longest Common Prefix 问题
     * 算法思路: 逐个字符串比较，找到公共前缀
     * 时间复杂度: O(S)，空间复杂度: O(1)，S为所有字符串长度之和
     */
    public String solve(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) return "";
            }
        }
        return prefix;
    }

    public static void main(String[] args) {
        leetcode_0014 solution = new leetcode_0014();

        // 测试用例1: 基本情况
        // 输入: ["flower","flow","flight"]
        // 预期输出: "fl"
        String[] strs1 = {"flower", "flow", "flight"};
        String result1 = solution.solve(strs1);
        System.out.println("测试1: " + result1); // "fl"

        // 测试用例2: 无公共前缀
        // 输入: ["dog","racecar","car"]
        // 预期输出: ""
        String[] strs2 = {"dog", "racecar", "car"};
        String result2 = solution.solve(strs2);
        System.out.println("测试2: " + result2); // ""

        // 测试用例3: 全部相同
        // 输入: ["a","a","a"]
        // 预期输出: "a"
        String[] strs3 = {"a", "a", "a"};
        String result3 = solution.solve(strs3);
        System.out.println("测试3: " + result3); // "a"

        // 测试用例4: 空数组
        // 输入: []
        // 预期输出: ""
        String[] strs4 = {};
        String result4 = solution.solve(strs4);
        System.out.println("测试4: " + result4); // ""

        // 测试用例5: 包含空字符串
        // 输入: ["a",""]
        // 预期输出: ""
        String[] strs5 = {"a", ""};
        String result5 = solution.solve(strs5);
        System.out.println("测试5: " + result5); // ""

        // 测试用例6: 单个字符串
        // 输入: ["abc"]
        // 预期输出: "abc"
        String[] strs6 = {"abc"};
        String result6 = solution.solve(strs6);
        System.out.println("测试6: " + result6); // "abc"
    }
}