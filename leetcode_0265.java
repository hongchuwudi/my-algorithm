public class leetcode_0265 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[][] costs1 = {{1, 5, 3}, {2, 9, 4}};
        System.out.println("输入: [[1, 5, 3], [2, 9, 4]]");
        System.out.println("输出: " + solution.minCostII(costs1));
    }
    
    // 提交代码
    static class Submission1 {
        public int minCostII(int[][] costs) {
            if (costs == null || costs.length == 0) return 0;
            int n = costs.length, k = costs[0].length;
            for (int i = 1; i < n; i++) {
                int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;
                int idx1 = -1;
                for (int j = 0; j < k; j++) {
                    if (costs[i-1][j] < min1) {
                        min2 = min1;
                        min1 = costs[i-1][j];
                        idx1 = j;
                    } else if (costs[i-1][j] < min2) {
                        min2 = costs[i-1][j];
                    }
                }
                for (int j = 0; j < k; j++) {
                    if (j == idx1) costs[i][j] += min2;
                    else costs[i][j] += min1;
                }
            }
            int result = Integer.MAX_VALUE;
            for (int j = 0; j < k; j++) {
                result = Math.min(result, costs[n-1][j]);
            }
            return result;
        }
    }
    
    // 解答
    static class Solution {
        public int minCostII(int[][] costs) {
            if (costs == null || costs.length == 0) return 0;
            
            int n = costs.length, k = costs[0].length;
            
            for (int i = 1; i < n; i++) {
                // 找到上一行的最小和次小值
                int min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;
                int idx1 = -1;
                for (int j = 0; j < k; j++) {
                    if (costs[i-1][j] < min1) {
                        min2 = min1;
                        min1 = costs[i-1][j];
                        idx1 = j;
                    } else if (costs[i-1][j] < min2) {
                        min2 = costs[i-1][j];
                    }
                }
                
                // 更新当前行的成本
                for (int j = 0; j < k; j++) {
                    if (j == idx1) costs[i][j] += min2; // 如果当前颜色与最小成本颜色相同，使用次小值
                    else costs[i][j] += min1; // 否则使用最小值
                }
            }
            
            // 找到最后一行的最小值
            int result = Integer.MAX_VALUE;
            for (int j = 0; j < k; j++) {
                result = Math.min(result, costs[n-1][j]);
            }
            
            return result;
        }
    }
}