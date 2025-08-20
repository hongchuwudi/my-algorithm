import java.util.*;

public class leetcode_0079 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        char[][] board1 = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
        String word1 = "ABCCED";
        System.out.println("Test 1: board=[[A,B,C,E],[S,F,C,S],[A,D,E,E]], word=\"ABCCED\"");
        System.out.println(solution.exist(board1, word1));
        
        // 测试用例2: 存在路径
        char[][] board2 = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
        String word2 = "SEE";
        System.out.println("Test 2: board=[[A,B,C,E],[S,F,C,S],[A,D,E,E]], word=\"SEE\"");
        System.out.println(solution.exist(board2, word2));
        
        // 测试用例3: 不存在路径
        char[][] board3 = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
        String word3 = "ABCB";
        System.out.println("Test 3: board=[[A,B,C,E],[S,F,C,S],[A,D,E,E]], word=\"ABCB\"");
        System.out.println(solution.exist(board3, word3));
        
        // 测试用例4: 单个字符
        char[][] board4 = {{'A'}};
        String word4 = "A";
        System.out.println("Test 4: board=[[A]], word=\"A\"");
        System.out.println(solution.exist(board4, word4));
        
        // 测试用例5: 空矩阵
        char[][] board5 = {};
        String word5 = "ABC";
        System.out.println("Test 5: board=[], word=\"ABC\"");
        System.out.println(solution.exist(board5, word5));
    }
}

class Solution {
    public boolean exist(char[][] board, String word) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            return false;
        }
        
        int m = board.length;
        int n = board[0].length;
        boolean[][] visited = new boolean[m][n];
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (backtrack(board, word, 0, i, j, visited)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    private boolean backtrack(char[][] board, String word, int index, int i, int j, boolean[][] visited) {
        // 终止条件：找到所有字符
        if (index == word.length()) {
            return true;
        }
        
        // 边界检查
        int m = board.length;
        int n = board[0].length;
        if (i < 0 || i >= m || j < 0 || j >= n || visited[i][j] || board[i][j] != word.charAt(index)) {
            return false;
        }
        
        // 标记当前位置为已访问
        visited[i][j] = true;
        
        // 向四个方向搜索
        boolean found = backtrack(board, word, index + 1, i + 1, j, visited) ||
                       backtrack(board, word, index + 1, i - 1, j, visited) ||
                       backtrack(board, word, index + 1, i, j + 1, visited) ||
                       backtrack(board, word, index + 1, i, j - 1, visited);
        
        // 回溯：恢复当前位置为未访问
        visited[i][j] = false;
        
        return found;
    }
}

// 提交答案
class Submission1 {
    public boolean exist(char[][] board, String word) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            return false;
        }
        int m = board.length;
        int n = board[0].length;
        boolean[][] visited = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (backtrack(board, word, 0, i, j, visited)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private boolean backtrack(char[][] board, String word, int index, int i, int j, boolean[][] visited) {
        if (index == word.length()) {
            return true;
        }
        int m = board.length;
        int n = board[0].length;
        if (i < 0 || i >= m || j < 0 || j >= n || visited[i][j] || board[i][j] != word.charAt(index)) {
            return false;
        }
        visited[i][j] = true;
        boolean found = backtrack(board, word, index + 1, i + 1, j, visited) ||
                       backtrack(board, word, index + 1, i - 1, j, visited) ||
                       backtrack(board, word, index + 1, i, j + 1, visited) ||
                       backtrack(board, word, index + 1, i, j - 1, visited);
        visited[i][j] = false;
        return found;
    }
}