// https://leetcode.com/problems/substring-with-concatenation-of-all-words/
/**
 * 题目: 30. Substring with Concatenation of All Words
 * 类型: Sliding Window
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (s == null || words == null || words.length == 0) return result;
        int wordLen = words[0].length();
        int numWords = words.length;
        int totalLen = wordLen * numWords;
        if (s.length() < totalLen) return result;
        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        for (int i = 0; i < wordLen; i++) {
            Map<String, Integer> seen = new HashMap<>();
            int left = i, right = i;
            while (right + wordLen <= s.length()) {
                String word = s.substring(right, right + wordLen);
                right += wordLen;
                if (wordCount.containsKey(word)) {
                    seen.put(word, seen.getOrDefault(word, 0) + 1);
                    while (seen.get(word) > wordCount.get(word)) {
                        String leftWord = s.substring(left, left + wordLen);
                        seen.put(leftWord, seen.get(leftWord) - 1);
                        left += wordLen;
                    }
                    if (right - left == totalLen) {
                        result.add(left);
                        String leftWord = s.substring(left, left + wordLen);
                        seen.put(leftWord, seen.get(leftWord) - 1);
                        left += wordLen;
                    }
                } else {
                    seen.clear();
                    left = right;
                }
            }
        }
        return result;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0030 {
    /**
     * 解决 Substring with Concatenation of All Words 问题
     * 算法思路: 滑动窗口，将字符串分成wordLen个组，对每个起点使用双指针
     * 时间复杂度: O(n * m)，空间复杂度: O(m)，n为字符串长度，m为单词数
     */
    public List<Integer> solve(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (s == null || words == null || words.length == 0) return result;
        int wordLen = words[0].length();
        int numWords = words.length;
        int totalLen = wordLen * numWords;
        if (s.length() < totalLen) return result;
        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        for (int i = 0; i < wordLen; i++) {
            Map<String, Integer> seen = new HashMap<>();
            int left = i, right = i;
            while (right + wordLen <= s.length()) {
                String word = s.substring(right, right + wordLen);
                right += wordLen;
                if (wordCount.containsKey(word)) {
                    seen.put(word, seen.getOrDefault(word, 0) + 1);
                    while (seen.get(word) > wordCount.get(word)) {
                        String leftWord = s.substring(left, left + wordLen);
                        seen.put(leftWord, seen.get(leftWord) - 1);
                        left += wordLen;
                    }
                    if (right - left == totalLen) {
                        result.add(left);
                        String leftWord = s.substring(left, left + wordLen);
                        seen.put(leftWord, seen.get(leftWord) - 1);
                        left += wordLen;
                    }
                } else {
                    seen.clear();
                    left = right;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        leetcode_0030 solution = new leetcode_0030();

        // 测试用例1: 基本情况
        // 输入: s = "barfoothefoobarman", words = ["foo","bar"]
        // 预期输出: [0,9]
        String s1 = "barfoothefoobarman";
        String[] words1 = {"foo", "bar"};
        List<Integer> result1 = solution.solve(s1, words1);
        System.out.println("测试1: " + result1);

        // 测试用例2: 无结果
        // 输入: s = "wordgoodgoodgoodbestword", words = ["word","good","best","word"]
        // 预期输出: []
        String s2 = "wordgoodgoodgoodbestword";
        String[] words2 = {"word", "good", "best", "word"};
        List<Integer> result2 = solution.solve(s2, words2);
        System.out.println("测试2: " + result2);

        // 测试用例3: 重复单词
        // 输入: s = "barfoofoobarthefoobarman", words = ["bar","foo","the"]
        // 预期输出: [6,9,12]
        String s3 = "barfoofoobarthefoobarman";
        String[] words3 = {"bar", "foo", "the"};
        List<Integer> result3 = solution.solve(s3, words3);
        System.out.println("测试3: " + result3);

        // 测试用例4: 空字符串
        // 输入: s = "", words = ["foo"]
        // 预期输出: []
        String s4 = "";
        String[] words4 = {"foo"};
        List<Integer> result4 = solution.solve(s4, words4);
        System.out.println("测试4: " + result4);

        // 测试用例5: 单个单词
        // 输入: s = "foobar", words = ["foobar"]
        // 预期输出: [0]
        String s5 = "foobar";
        String[] words5 = {"foobar"};
        List<Integer> result5 = solution.solve(s5, words5);
        System.out.println("测试5: " + result5);

        // 测试用例6: 三个单词
        // 输入: s = "lingmindraboofooowingdingbarrwingmonkeypoundcake", words = ["fooo","barr","wing","ding","wing"]
        // 预期输出: [13]
        String s6 = "lingmindraboofooowingdingbarrwingmonkeypoundcake";
        String[] words6 = {"fooo", "barr", "wing", "ding", "wing"};
        List<Integer> result6 = solution.solve(s6, words6);
        System.out.println("测试6: " + result6);
    }
}