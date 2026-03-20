import java.util.LinkedList;
import java.util.Queue;

public class leetcode_0286 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例
        int[][] rooms = {
            {Integer.MAX_VALUE, -1, 0, Integer.MAX_VALUE},
            {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, -1},
            {Integer.MAX_VALUE, -1, Integer.MAX_VALUE, -1},
            {0, -1, Integer.MAX_VALUE, Integer.MAX_VALUE}
        };
        System.out.println("输入:");
        printMatrix(rooms);
        solution.wallsAndGates(rooms);
        System.out.println("输出:");
        printMatrix(rooms);
    }
    
    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                if (val == Integer.MAX_VALUE) System.out.print("INF ");
                else System.out.print(val + " ");
            }
            System.out.println();
        }
    }
    
    // 提交代码
    static class Submission1 {
        public void wallsAndGates(int[][] rooms) {
            if (rooms == null || rooms.length == 0) return;
            int m = rooms.length, n = rooms[0].length;
            Queue<int[]> queue = new LinkedList<>();
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (rooms[i][j] == 0) queue.offer(new int[]{i, j});
                }
            }
            int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
            while (!queue.isEmpty()) {
                int[] cell = queue.poll();
                int row = cell[0], col = cell[1];
                for (int[] dir : dirs) {
                    int r = row + dir[0], c = col + dir[1];
                    if (r >= 0 && r < m && c >= 0 && c < n && rooms[r][c] == Integer.MAX_VALUE) {
                        rooms[r][c] = rooms[row][col] + 1;
                        queue.offer(new int[]{r, c});
                    }
                }
            }
        }
    }
    
    // 解答
    static class Solution {
        public void wallsAndGates(int[][] rooms) {
            if (rooms == null || rooms.length == 0) return;
            int m = rooms.length, n = rooms[0].length;
            Queue<int[]> queue = new LinkedList<>();
            
            // 将所有门的位置加入队列
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (rooms[i][j] == 0) queue.offer(new int[]{i, j});
                }
            }
            
            // 四个方向
            int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
            
            // BFS
            while (!queue.isEmpty()) {
                int[] cell = queue.poll();
                int row = cell[0], col = cell[1];
                
                for (int[] dir : dirs) {
                    int r = row + dir[0], c = col + dir[1];
                    // 检查边界和是否是空格
                    if (r >= 0 && r < m && c >= 0 && c < n && rooms[r][c] == Integer.MAX_VALUE) {
                        rooms[r][c] = rooms[row][col] + 1;
                        queue.offer(new int[]{r, c});
                    }
                }
            }
        }
    }
}