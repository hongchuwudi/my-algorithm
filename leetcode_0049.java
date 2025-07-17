// https://leetcode.com/problems/group-anagrams/
/**
 * 题目: 49. Group Anagrams
 * 类型: Hash Table
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(map.values());
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0049 {
    /**
     * 解决 Group Anagrams 问题
     * 算法思路: 将每个字符串排序后的结果作为key，具有相同key的字符串即为变位词
     * 时间复杂度: O(n * k log k)，空间复杂度: O(n * k)
     */
    public List<List<String>> solve(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
        leetcode_0049 solution = new leetcode_0049();

        // 测试用例1: 基本情况
        // 输入: ["eat","tea","tan","ate","nat","bat"]
        // 预期输出: [["bat"],["nat","tan"],["ate","eat","tea"]]
        String[] strs1 = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> result1 = solution.solve(strs1);
        System.out.println("测试1: " + result1);

        // 测试用例2: 无变位词
        // 输入: ["abc","def","ghi"]
        // 预期输出: [["abc"],["def"],["ghi"]]
        String[] strs2 = {"abc", "def", "ghi"};
        List<List<String>> result2 = solution.solve(strs2);
        System.out.println("测试2: " + result2);

        // 测试用例3: 全部是变位词
        // 输入: ["a","a","a"]
        // 预期输出: [["a","a","a"]]
        String[] strs3 = {"a", "a", "a"};
        List<List<String>> result3 = solution.solve(strs3);
        System.out.println("测试3: " + result3);

        // 测试用例4: 空字符串
        // 输入: [""]
        // 预期输出: [[""]]
        String[] strs4 = {""};
        List<List<String>> result4 = solution.solve(strs4);
        System.out.println("测试4: " + result4);

        // 测试用例5: 包含空字符串
        // 输入: ["","b",""]
        // 预期输出: [["",""],["b"]]
        String[] strs5 = {"", "b", ""};
        List<List<String>> result5 = solution.solve(strs5);
        System.out.println("测试5: " + result5);

        // 测试用例6: 长字符串
        // 输入: ["abcd","bcad","adcb","xyz","yzx","zyx"]
        // 预期输出: 两组变位词
        String[] strs6 = {"abcd", "bcad", "adcb", "xyz", "yzx", "zyx"};
        List<List<String>> result6 = solution.solve(strs6);
        System.out.println("测试6: " + result6);

        // 测试用例7: 复杂情况
        // 输入: ["cab","tin","pew","duh","bill","mis","tom","lap","xi","ann","lib","toc","waf","tah","iri"]
        // 预期输出: 多组变位词
        String[] strs7 = {"cab", "tin", "pew", "duh", "bill", "mis", "tom", "lap", "xi", "ann", "lib", "toc", "waf", "tah", "iri"};
        List<List<String>> result7 = solution.solve(strs7);
        System.out.println("测试7: " + result7);
    }
}