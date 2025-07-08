// https://leetcode.com/problems/count-and-say/
/**
 * 题目: 38. Count and Say
 * 类型: String
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public String countAndSay(int n) {
        String result = "1";
        for (int i = 1; i < n; i++) {
            StringBuilder sb = new StringBuilder();
            int count = 1;
            for (int j = 1; j < result.length(); j++) {
                if (result.charAt(j) == result.charAt(j - 1)) {
                    count++;
                } else {
                    sb.append(count).append(result.charAt(j - 1));
                    count = 1;
                }
            }
            sb.append(count).append(result.charAt(result.length() - 1));
            result = sb.toString();
        }
        return result;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0038 {
    /**
     * 解决 Count and Say 问题
     * 算法思路: 迭代生成，从"1"开始，每次读取上一次的字符串并压缩描述
     * 时间复杂度: O(n * m)，空间复杂度: O(m)，m为最终字符串长度
     */
    public String solve(int n) {
        String result = "1";
        for (int i = 1; i < n; i++) {
            StringBuilder sb = new StringBuilder();
            int count = 1;
            for (int j = 1; j < result.length(); j++) {
                if (result.charAt(j) == result.charAt(j - 1)) {
                    count++;
                } else {
                    sb.append(count).append(result.charAt(j - 1));
                    count = 1;
                }
            }
            sb.append(count).append(result.charAt(result.length() - 1));
            result = sb.toString();
        }
        return result;
    }

    public static void main(String[] args) {
        leetcode_0038 solution = new leetcode_0038();

        // 测试用例1: n = 1
        // 输入: 1
        // 预期输出: "1"
        String result1 = solution.solve(1);
        System.out.println("测试1: " + result1);

        // 测试用例2: n = 2
        // 输入: 2
        // 预期输出: "11"
        String result2 = solution.solve(2);
        System.out.println("测试2: " + result2);

        // 测试用例3: n = 3
        // 输入: 3
        // 预期输出: "21"
        String result3 = solution.solve(3);
        System.out.println("测试3: " + result3);

        // 测试用例4: n = 4
        // 输入: 4
        // 预期输出: "1211"
        String result4 = solution.solve(4);
        System.out.println("测试4: " + result4);

        // 测试用例5: n = 5
        // 输入: 5
        // 预期输出: "111221"
        String result5 = solution.solve(5);
        System.out.println("测试5: " + result5);

        // 测试用例6: n = 6
        // 输入: 6
        // 预期输出: "312211"
        String result6 = solution.solve(6);
        System.out.println("测试6: " + result6);

        // 测试用例7: n = 7
        // 输入: 7
        // 预期输出: "13112221"
        String result7 = solution.solve(7);
        System.out.println("测试7: " + result7);

        // 测试用例8: n = 8
        // 输入: 8
        // 预期输出: "1113213211"
        String result8 = solution.solve(8);
        System.out.println("测试8: " + result8);
    }
}