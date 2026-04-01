import java.util.Arrays;

public class leetcode_0289 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例
        int[][] board = {
            {0, 1, 0},
            {0, 0, 1},
            {1, 1, 1},
            {0, 0, 0}
        };
        System.out.println("输入:");
        printMatrix(board);
        solution.gameOfLife(board);
        System.out.println("输出:");
        printMatrix(board);
    }
    
    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }
    
    // 提交代码
    static class Submission1 {
        public void gameOfLife(int[][] board) {
            int m = board.length, n = board[0].length;
            int[][] dirs = {{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    int liveNeighbors = 0;
                    for (int[] dir : dirs) {
                        int r = i + dir[0], c = j + dir[1];
                        if (r >= 0 && r < m && c >= 0 && c < n && (board[r][c] == 1 || board[r][c] == 2)) {
                            liveNeighbors++;
                        }
                    }
                    if (board[i][j] == 1 && (liveNeighbors < 2 || liveNeighbors > 3)) {
                        board[i][j] = 2; // 标记为死亡
                    } else if (board[i][j] == 0 && liveNeighbors == 3) {
                        board[i][j] = 3; // 标记为存活
                    }
                }
            }
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    board[i][j] %= 2;
                }
            }
        }
    }
    
    // 解答
    static class Solution {
        public void gameOfLife(int[][] board) {
            int m = board.length, n = board[0].length;
            // 八个方向
            int[][] dirs = {{-1, -1}, {-1, 0}, {-1, 1}, {0, -1}, {0, 1}, {1, -1}, {1, 0}, {1, 1}};
            
            // 第一次遍历，标记状态变化
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    int liveNeighbors = 0;
                    // 计算活邻居数量
                    for (int[] dir : dirs) {
                        int r = i + dir[0], c = j + dir[1];
                        if (r >= 0 && r < m && c >= 0 && c < n && (board[r][c] == 1 || board[r][c] == 2)) {
                            liveNeighbors++;
                        }
                    }
                    
                    // 根据规则标记状态
                    if (board[i][j] == 1 && (liveNeighbors < 2 || liveNeighbors > 3)) {
                        board[i][j] = 2; // 1→0
                    } else if (board[i][j] == 0 && liveNeighbors == 3) {
                        board[i][j] = 3; // 0→1
                    }
                }
            }
            
            // 第二次遍历，更新状态
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    board[i][j] %= 2;
                }
            }
        }
    }
}