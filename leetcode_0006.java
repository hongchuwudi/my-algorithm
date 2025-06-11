// https://leetcode.com/problems/zigzag-conversion/
/**
 * 题目: 6. ZigZag Conversion
 * 类型: String
 */



/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) return s;
        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) rows[i] = new StringBuilder();
        int curRow = 0;
        boolean goingDown = false;
        for (char c : s.toCharArray()) {
            rows[curRow].append(c);
            if (curRow == 0 || curRow == numRows - 1) goingDown = !goingDown;
            curRow += goingDown ? 1 : -1;
        }
        StringBuilder result = new StringBuilder();
        for (StringBuilder row : rows) result.append(row);
        return result.toString();
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0006 {
    /**
     * 解决 ZigZag Conversion 问题
     * 算法思路: 按行访问，使用StringBuilder数组存储各行字符
     * 时间复杂度: O(n)，空间复杂度: O(n)
     */
    public String solve(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) return s;
        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) rows[i] = new StringBuilder();
        int curRow = 0;
        boolean goingDown = false;
        for (char c : s.toCharArray()) {
            rows[curRow].append(c);
            if (curRow == 0 || curRow == numRows - 1) goingDown = !goingDown;
            curRow += goingDown ? 1 : -1;
        }
        StringBuilder result = new StringBuilder();
        for (StringBuilder row : rows) result.append(row);
        return result.toString();
    }

    public static void main(String[] args) {
        leetcode_0006 solution = new leetcode_0006();

        // 测试用例1: 基本情况
        // 输入: s = "PAYPALISHIRING", numRows = 3
        // 预期输出: "PAHNAPLSIIGYIR"
        String s1 = "PAYPALISHIRING";
        int numRows1 = 3;
        String result1 = solution.solve(s1, numRows1);
        System.out.println("测试1: " + result1); // "PAHNAPLSIIGYIR"

        // 测试用例2: 4行
        // 输入: s = "PAYPALISHIRING", numRows = 4
        // 预期输出: "PINALSIGYAHRPI"
        String s2 = "PAYPALISHIRING";
        int numRows2 = 4;
        String result2 = solution.solve(s2, numRows2);
        System.out.println("测试2: " + result2); // "PINALSIGYAHRPI"

        // 测试用例3: 只有一行
        // 输入: s = "ABC", numRows = 1
        // 预期输出: "ABC"
        String s3 = "ABC";
        int numRows3 = 1;
        String result3 = solution.solve(s3, numRows3);
        System.out.println("测试3: " + result3); // "ABC"

        // 测试用例4: 行数大于字符串长度
        // 输入: s = "AB", numRows = 5
        // 预期输出: "AB"
        String s4 = "AB";
        int numRows4 = 5;
        String result4 = solution.solve(s4, numRows4);
        System.out.println("测试4: " + result4); // "AB"

        // 测试用例5: 两行
        // 输入: s = "PAYPALISHIRING", numRows = 2
        // 预期输出: "PYAIHRNAPLSIIG"
        String s5 = "PAYPALISHIRING";
        int numRows5 = 2;
        String result5 = solution.solve(s5, numRows5);
        System.out.println("测试5: " + result5); // "PYAIHRNAPL"

        // 测试用例6: 单个字符
        // 输入: s = "A", numRows = 3
        // 预期输出: "A"
        String s6 = "A";
        int numRows6 = 3;
        String result6 = solution.solve(s6, numRows6);
        System.out.println("测试6: " + result6); // "A"
    }
}