import java.util.ArrayList;
import java.util.List;

public class leetcode_0210 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[][] prerequisites1 = {{1, 0}};
        System.out.println("输入: numCourses = 2, prerequisites = [[1,0]]");
        int[] result1 = solution.findOrder(2, prerequisites1);
        System.out.println("输出: " + arrayToString(result1));
        System.out.println();
        
        // 测试用例2: 有循环依赖
        int[][] prerequisites2 = {{1, 0}, {0, 1}};
        System.out.println("输入: numCourses = 2, prerequisites = [[1,0],[0,1]]");
        int[] result2 = solution.findOrder(2, prerequisites2);
        System.out.println("输出: " + arrayToString(result2));
        System.out.println();
        
        // 测试用例3: 多门课程
        int[][] prerequisites3 = {{1, 0}, {2, 0}, {3, 1}, {3, 2}};
        System.out.println("输入: numCourses = 4, prerequisites = [[1,0],[2,0],[3,1],[3,2]]");
        int[] result3 = solution.findOrder(4, prerequisites3);
        System.out.println("输出: " + arrayToString(result3));
    }
    
    private static String arrayToString(int[] arr) {
        if (arr == null || arr.length == 0) return "[]";
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < arr.length; i++) {
            sb.append(arr[i]);
            if (i < arr.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
    
    // 提交代码
    static class Submission1 {
        public int[] findOrder(int numCourses, int[][] prerequisites) {
            List<Integer>[] graph = new ArrayList[numCourses];
            for (int i = 0; i < numCourses; i++) graph[i] = new ArrayList<>();
            
            for (int[] p : prerequisites) {
                graph[p[1]].add(p[0]);
            }
            
            int[] visited = new int[numCourses];
            List<Integer> result = new ArrayList<>();
            
            for (int i = 0; i < numCourses; i++) {
                if (hasCycle(graph, visited, i, result)) return new int[0];
            }
            
            int[] res = new int[numCourses];
            for (int i = 0; i < numCourses; i++) res[i] = result.get(i);
            return res;
        }
        
        private boolean hasCycle(List<Integer>[] graph, int[] visited, int course, List<Integer> result) {
            if (visited[course] == 1) return true;
            if (visited[course] == 2) return false;
            
            visited[course] = 1;
            for (int next : graph[course]) {
                if (hasCycle(graph, visited, next, result)) return true;
            }
            visited[course] = 2;
            result.add(course);
            return false;
        }
    }
    
    // 解答
    static class Solution {
        public int[] findOrder(int numCourses, int[][] prerequisites) {
            // 构建邻接表
            List<Integer>[] graph = new ArrayList[numCourses];
            for (int i = 0; i < numCourses; i++) graph[i] = new ArrayList<>();
            
            for (int[] p : prerequisites) {
                graph[p[1]].add(p[0]);
            }
            
            int[] visited = new int[numCourses];
            List<Integer> result = new ArrayList<>();
            
            // DFS检测环并生成拓扑排序
            for (int i = 0; i < numCourses; i++) {
                if (hasCycle(graph, visited, i, result)) return new int[0];
            }
            
            int[] res = new int[numCourses];
            for (int i = 0; i < numCourses; i++) res[i] = result.get(i);
            return res;
        }
        
        private boolean hasCycle(List<Integer>[] graph, int[] visited, int course, List<Integer> result) {
            if (visited[course] == 1) return true;  // 正在访问中发现环
            if (visited[course] == 2) return false; // 已完成
            
            visited[course] = 1;
            for (int next : graph[course]) {
                if (hasCycle(graph, visited, next, result)) return true;
            }
            visited[course] = 2;
            result.add(course); // 后序添加，实现逆序拓扑排序
            return false;
        }
    }
}