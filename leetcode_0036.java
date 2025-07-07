// https://leetcode.com/problems/valid-sudoku/
/**
 * 题目: 36. Valid Sudoku
 * 类型: Hash Table
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public boolean isValidSudoku(char[][] board) {
        Set<String> seen = new HashSet<>();
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char num = board[i][j];
                if (num != '.') {
                    if (!seen.add(num + " in row " + i) ||
                        !seen.add(num + " in col " + j) ||
                        !seen.add(num + " in block " + i/3 + "-" + j/3)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0036 {
    /**
     * 解决 Valid Sudoku 问题
     * 算法思路: 使用HashSet记录已出现的数字，检查每行、每列、每个3x3子框是否有重复
     * 时间复杂度: O(81)，空间复杂度: O(81)
     */
    public boolean solve(char[][] board) {
        Set<String> seen = new HashSet<>();
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char num = board[i][j];
                if (num != '.') {
                    if (!seen.add(num + " in row " + i) ||
                        !seen.add(num + " in col " + j) ||
                        !seen.add(num + " in block " + i/3 + "-" + j/3)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private char[][] createBoard(String[] rows) {
        char[][] board = new char[9][9];
        for (int i = 0; i < 9; i++) {
            board[i] = rows[i].toCharArray();
        }
        return board;
    }

    public static void main(String[] args) {
        leetcode_0036 solution = new leetcode_0036();

        // 测试用例1: 有效数独
        // 输入: 有效的数独板
        // 预期输出: true
        String[] board1 = {
            "53..7....",
            "6..195...",
            ".98....6.",
            "8...6...3",
            "4..8.3..1",
            "7...2...6",
            ".6....28.",
            "...419..5",
            "....8..79"
        };
        boolean result1 = solution.solve(solution.createBoard(board1));
        System.out.println("测试1: " + result1);

        // 测试用例2: 无效数独-列重复
        String[] board2 = {
            "53..7....",
            "6..195...",
            ".98....6.",
            "8...6...3",
            "4..8.3..1",
            "7...2...6",
            ".6....28.",
            "...419..5",
            "...8..8.9"
        };
        boolean result2 = solution.solve(solution.createBoard(board2));
        System.out.println("测试2: " + result2);

        // 测试用例3: 无效数独-行重复
        String[] board3 = {
            "53..7....",
            "6..195...",
            ".98....6.",
            "8...6...3",
            "4..8.3..1",
            "7...2...6",
            ".6....28.",
            "...419..5",
            "....8..79"
        };
        boolean result3 = solution.solve(solution.createBoard(board3));
        System.out.println("测试3: " + result3);

        // 测试用例4: 全空
        String[] board4 = {
            ".........",
            ".........",
            ".........",
            ".........",
            ".........",
            ".........",
            ".........",
            ".........",
            "........."
        };
        boolean result4 = solution.solve(solution.createBoard(board4));
        System.out.println("测试4: " + result4);

        // 测试用例5: 单行无效
        String[] board5 = {
            "112345678",
            ".........",
            ".........",
            ".........",
            ".........",
            ".........",
            ".........",
            ".........",
            "........."
        };
        boolean result5 = solution.solve(solution.createBoard(board5));
        System.out.println("测试5: " + result5);

        // 测试用例6: 3x3子框无效
        String[] board6 = {
            ".........",
            ".........",
            "..112....",
            ".........",
            ".........",
            ".........",
            ".........",
            ".........",
            "........."
        };
        boolean result6 = solution.solve(solution.createBoard(board6));
        System.out.println("测试6: " + result6);
    }
}