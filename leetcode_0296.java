import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class leetcode_0296 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例
        int[][] grid = {
            {1, 0, 0, 0, 1},
            {0, 0, 0, 0, 0},
            {0, 0, 1, 0, 0}
        };
        System.out.println("输入:");
        for (int[] row : grid) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
        System.out.println("输出: " + solution.minTotalDistance(grid));
    }
    
    // 提交代码
    static class Submission1 {
        public int minTotalDistance(int[][] grid) {
            List<Integer> rows = new ArrayList<>();
            List<Integer> cols = new ArrayList<>();
            for (int i = 0; i < grid.length; i++) {
                for (int j = 0; j < grid[0].length; j++) {
                    if (grid[i][j] == 1) {
                        rows.add(i);
                        cols.add(j);
                    }
                }
            }
            return getMinDistance(rows) + getMinDistance(cols);
        }
        
        private int getMinDistance(List<Integer> list) {
            Collections.sort(list);
            int i = 0, j = list.size() - 1, distance = 0;
            while (i < j) {
                distance += list.get(j) - list.get(i);
                i++;
                j--;
            }
            return distance;
        }
    }
    
    // 解答
    static class Solution {
        public int minTotalDistance(int[][] grid) {
            List<Integer> rows = new ArrayList<>();
            List<Integer> cols = new ArrayList<>();
            
            // 收集所有1的坐标
            for (int i = 0; i < grid.length; i++) {
                for (int j = 0; j < grid[0].length; j++) {
                    if (grid[i][j] == 1) {
                        rows.add(i);
                        cols.add(j);
                    }
                }
            }
            
            // 计算行和列的最小距离之和
            return getMinDistance(rows) + getMinDistance(cols);
        }
        
        private int getMinDistance(List<Integer> list) {
            Collections.sort(list);
            int i = 0, j = list.size() - 1, distance = 0;
            // 双指针计算最小距离
            while (i < j) {
                distance += list.get(j) - list.get(i);
                i++;
                j--;
            }
            return distance;
        }
    }
}