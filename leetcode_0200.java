public class leetcode_0200 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        char[][] grid1 = {
            { '1', '1', '1', '1', '0' },
            { '1', '1', '0', '1', '0' },
            { '1', '1', '0', '0', '0' },
            { '0', '0', '0', '0', '0' }
        };
        System.out.println("输入:");
        printGrid(grid1);
        System.out.println("输出: " + solution.numIslands(grid1));
        System.out.println();
        
        // 测试用例2: 多个岛屿
        char[][] grid2 = {
            { '1', '1', '0', '0', '0' },
            { '1', '1', '0', '0', '0' },
            { '0', '0', '1', '0', '0' },
            { '0', '0', '0', '1', '1' }
        };
        System.out.println("输入:");
        printGrid(grid2);
        System.out.println("输出: " + solution.numIslands(grid2));
        System.out.println();
        
        // 测试用例3: 空网格
        char[][] grid3 = {};
        System.out.println("输入:");
        printGrid(grid3);
        System.out.println("输出: " + solution.numIslands(grid3));
    }
    
    // 打印网格
    private static void printGrid(char[][] grid) {
        for (char[] row : grid) {
            for (char c : row) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }
    
    // 提交代码
    static class Submission1 {
        public int numIslands(char[][] grid) {
            if (grid == null || grid.length == 0) return 0;
            int count = 0;
            int m = grid.length, n = grid[0].length;
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (grid[i][j] == '1') {
                        count++;
                        dfs(grid, i, j);
                    }
                }
            }
            return count;
        }
        
        private void dfs(char[][] grid, int i, int j) {
            int m = grid.length, n = grid[0].length;
            if (i < 0 || i >= m || j < 0 || j >= n || grid[i][j] != '1') return;
            grid[i][j] = '0';
            dfs(grid, i + 1, j);
            dfs(grid, i - 1, j);
            dfs(grid, i, j + 1);
            dfs(grid, i, j - 1);
        }
    }
    
    // 解答
    static class Solution {
        public int numIslands(char[][] grid) {
            if (grid == null || grid.length == 0) return 0;
            int count = 0;
            int m = grid.length, n = grid[0].length;
            
            // 遍历整个网格
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    // 发现岛屿，计数并进行DFS
                    if (grid[i][j] == '1') {
                        count++;
                        dfs(grid, i, j);
                    }
                }
            }
            
            return count;
        }
        
        private void dfs(char[][] grid, int i, int j) {
            int m = grid.length, n = grid[0].length;
            
            // 边界条件检查
            if (i < 0 || i >= m || j < 0 || j >= n || grid[i][j] != '1') return;
            
            // 标记为已访问
            grid[i][j] = '0';
            
            // 向四个方向递归
            dfs(grid, i + 1, j);
            dfs(grid, i - 1, j);
            dfs(grid, i, j + 1);
            dfs(grid, i, j - 1);
        }
    }
}