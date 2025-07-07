// https://leetcode.com/problems/sudoku-solver/
/**
 * 题目: 37. Sudoku Solver
 * 类型: Backtracking
 */

import java.util.*;
import java.io.*;

/**
 * 提交答案 (无注释)
 */
class Submission1 {
    public void solveSudoku(char[][] board) {
        solve(board);
    }

    private boolean solve(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    for (char c = '1'; c <= '9'; c++) {
                        if (isValid(board, i, j, c)) {
                            board[i][j] = c;
                            if (solve(board)) return true;
                            board[i][j] = '.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isValid(char[][] board, int row, int col, char c) {
        for (int i = 0; i < 9; i++) {
            if (board[i][col] == c) return false;
            if (board[row][i] == c) return false;
            if (board[3 * (row / 3) + i / 3][3 * (col / 3) + i % 3] == c) return false;
        }
        return true;
    }
}

/**
 * 正确答案 (有注释批注)
 */
public class leetcode_0037 {
    /**
     * 解决 Sudoku Solver 问题
     * 算法思路: 回溯法，对每个空格尝试1-9，检查有效性后递归求解
     * 时间复杂度: O(9^m)，空间复杂度: O(81)
     */
    public void solve(char[][] board) {
        solveSudoku(board);
    }

    private boolean solveSudoku(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    for (char c = '1'; c <= '9'; c++) {
                        if (isValid(board, i, j, c)) {
                            board[i][j] = c;
                            if (solveSudoku(board)) return true;
                            board[i][j] = '.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isValid(char[][] board, int row, int col, char c) {
        for (int i = 0; i < 9; i++) {
            if (board[i][col] == c) return false;
            if (board[row][i] == c) return false;
            if (board[3 * (row / 3) + i / 3][3 * (col / 3) + i % 3] == c) return false;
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

    private void printBoard(char[][] board) {
        for (int i = 0; i < 9; i++) {
            System.out.println(new String(board[i]));
        }
    }

    public static void main(String[] args) {
        leetcode_0037 solution = new leetcode_0037();

        // 测试用例1: 基本数独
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
        char[][] b1 = solution.createBoard(board1);
        solution.solve(b1);
        System.out.println("测试1:");
        solution.printBoard(b1);

        // 测试用例2: 另一个数独
        String[] board2 = {
            "..9748...",
            "7........",
            ".2.1.9...",
            "..7...24.",
            ".64.1..59",
            ".1...6...",
            "....4.8.",
            "..2..8...",
            "...6.4.."
        };
        char[][] b2 = solution.createBoard(board2);
        solution.solve(b2);
        System.out.println("\n测试2:");
        solution.printBoard(b2);

        // 测试用例3: 简单数独
        String[] board3 = {
            "..4...6..",
            "8..14.95.",
            ".6....2.5",
            "..17..3..",
            "...1.8...",
            "..9..64..",
            "3.4..1..7",
            ".95..8..2",
            "..8...3.."
        };
        char[][] b3 = solution.createBoard(board3);
        solution.solve(b3);
        System.out.println("\n测试3:");
        solution.printBoard(b3);
    }
}