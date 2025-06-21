// https://leetcode.com/problems/letter-combinations-of-a-phone-number/
/**
 * 题目: 17. Letter Combinations of a Phone Number
 * 类型: Backtracking
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.length() == 0) return result;
        String[] mapping = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        backtrack(result, digits, mapping, "", 0);
        return result;
    }

    private void backtrack(List<String> result, String digits, String[] mapping, String current, int index) {
        if (index == digits.length()) {
            result.add(current);
            return;
        }
        String letters = mapping[digits.charAt(index) - '0'];
        for (char c : letters.toCharArray()) {
            backtrack(result, digits, mapping, current + c, index + 1);
        }
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0017 {
    /**
     * 解决 Letter Combinations of a Phone Number 问题
     * 算法思路: 回溯法，遍历每个数字对应的字母组合
     * 时间复杂度: O(4^n)，空间复杂度: O(n)
     */
    public List<String> solve(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.length() == 0) return result;
        String[] mapping = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        backtrack(result, digits, mapping, "", 0);
        return result;
    }

    private void backtrack(List<String> result, String digits, String[] mapping, String current, int index) {
        if (index == digits.length()) {
            result.add(current);
            return;
        }
        String letters = mapping[digits.charAt(index) - '0'];
        for (char c : letters.toCharArray()) {
            backtrack(result, digits, mapping, current + c, index + 1);
        }
    }

    public static void main(String[] args) {
        leetcode_0017 solution = new leetcode_0017();

        // 测试用例1: 基本情况
        // 输入: "23"
        // 预期输出: ["ad","ae","af","bd","be","bf","cd","ce","cf"]
        String digits1 = "23";
        List<String> result1 = solution.solve(digits1);
        System.out.println("测试1: " + result1);

        // 测试用例2: 空字符串
        // 输入: ""
        // 预期输出: []
        String digits2 = "";
        List<String> result2 = solution.solve(digits2);
        System.out.println("测试2: " + result2);

        // 测试用例3: 单个数字
        // 输入: "2"
        // 预期输出: ["a","b","c"]
        String digits3 = "2";
        List<String> result3 = solution.solve(digits3);
        System.out.println("测试3: " + result3);

        // 测试用例4: 三个数字(含7和9，四字母)
        // 输入: "79"
        // 预期输出: ["pw","px","py","pz","qw","qx","qy","qz","rw","rx","ry","rz","sw","sx","sy","sz"]
        String digits4 = "79";
        List<String> result4 = solution.solve(digits4);
        System.out.println("测试4: " + result4);

        // 测试用例5: 包含0和1
        // 输入: "01"
        // 预期输出: []
        String digits5 = "01";
        List<String> result5 = solution.solve(digits5);
        System.out.println("测试5: " + result5);

        // 测试用例6: 四个数字
        // 输入: "234"
        // 预期输出: 27种组合
        String digits6 = "234";
        List<String> result6 = solution.solve(digits6);
        System.out.println("测试6: " + result6);
    }
}