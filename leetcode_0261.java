import java.util.ArrayList;
import java.util.List;

public class leetcode_0261 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 有效的树
        int n1 = 5;
        int[][] edges1 = {{0, 1}, {0, 2}, {0, 3}, {1, 4}};
        System.out.println("输入: n = 5, edges = [[0,1],[0,2],[0,3],[1,4]]");
        System.out.println("输出: " + solution.validTree(n1, edges1));
        System.out.println();
        
        // 测试用例2: 无效的树（有环）
        int n2 = 5;
        int[][] edges2 = {{0, 1}, {1, 2}, {2, 3}, {1, 3}, {1, 4}};
        System.out.println("输入: n = 5, edges = [[0,1],[1,2],[2,3],[1,3],[1,4]]");
        System.out.println("输出: " + solution.validTree(n2, edges2));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean validTree(int n, int[][] edges) {
            if (edges.length != n - 1) return false;
            List<List<Integer>> adj = new ArrayList<>();
            for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
            for (int[] edge : edges) {
                adj.get(edge[0]).add(edge[1]);
                adj.get(edge[1]).add(edge[0]);
            }
            boolean[] visited = new boolean[n];
            dfs(adj, 0, visited);
            for (boolean v : visited) if (!v) return false;
            return true;
        }
        
        private void dfs(List<List<Integer>> adj, int node, boolean[] visited) {
            visited[node] = true;
            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) dfs(adj, neighbor, visited);
            }
        }
    }
    
    // 解答
    static class Solution {
        public boolean validTree(int n, int[][] edges) {
            // 树的条件1: 边数等于节点数-1
            if (edges.length != n - 1) return false;
            
            // 构建邻接表
            List<List<Integer>> adj = new ArrayList<>();
            for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
            for (int[] edge : edges) {
                adj.get(edge[0]).add(edge[1]);
                adj.get(edge[1]).add(edge[0]);
            }
            
            // 深度优先搜索检查连通性
            boolean[] visited = new boolean[n];
            dfs(adj, 0, visited);
            
            // 检查所有节点是否都被访问
            for (boolean v : visited) if (!v) return false;
            
            return true;
        }
        
        private void dfs(List<List<Integer>> adj, int node, boolean[] visited) {
            visited[node] = true;
            for (int neighbor : adj.get(node)) {
                if (!visited[neighbor]) dfs(adj, neighbor, visited);
            }
        }
    }
}