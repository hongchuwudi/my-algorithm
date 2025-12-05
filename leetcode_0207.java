import java.util.ArrayList;
import java.util.List;

public class leetcode_0207 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 可以完成
        int[][] prerequisites1 = {{1, 0}};
        System.out.println("输入: numCourses = 2, prerequisites = [[1,0]]");
        System.out.println("输出: " + solution.canFinish(2, prerequisites1));
        System.out.println();
        
        // 测试用例2: 有循环依赖
        int[][] prerequisites2 = {{1, 0}, {0, 1}};
        System.out.println("输入: numCourses = 2, prerequisites = [[1,0],[0,1]]");
        System.out.println("输出: " + solution.canFinish(2, prerequisites2));
        System.out.println();
        
        // 测试用例3: 无前置课程
        int[][] prerequisites3 = {};
        System.out.println("输入: numCourses = 3, prerequisites = []");
        System.out.println("输出: " + solution.canFinish(3, prerequisites3));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean canFinish(int numCourses, int[][] prerequisites) {
            List<Integer>[] graph = new ArrayList[numCourses];
            for (int i = 0; i < numCourses; i++) graph[i] = new ArrayList<>();
            
            for (int[] p : prerequisites) {
                graph[p[1]].add(p[0]);
            }
            
            int[] visited = new int[numCourses];
            for (int i = 0; i < numCourses; i++) {
                if (hasCycle(graph, visited, i)) return false;
            }
            return true;
        }
        
        private boolean hasCycle(List<Integer>[] graph, int[] visited, int course) {
            if (visited[course] == 1) return true;
            if (visited[course] == 2) return false;
            
            visited[course] = 1;
            for (int next : graph[course]) {
                if (hasCycle(graph, visited, next)) return true;
            }
            visited[course] = 2;
            return false;
        }
    }
    
    // 解答
    static class Solution {
        public boolean canFinish(int numCourses, int[][] prerequisites) {
            // 构建邻接表
            List<Integer>[] graph = new ArrayList[numCourses];
            for (int i = 0; i < numCourses; i++) graph[i] = new ArrayList<>();
            
            for (int[] p : prerequisites) {
                graph[p[1]].add(p[0]);
            }
            
            // 0=未访问, 1=正在访问, 2=已完成
            int[] visited = new int[numCourses];
            
            // 检测每个课程是否有循环
            for (int i = 0; i < numCourses; i++) {
                if (hasCycle(graph, visited, i)) return false;
            }
            return true;
        }
        
        private boolean hasCycle(List<Integer>[] graph, int[] visited, int course) {
            if (visited[course] == 1) return true;  // 正在访问中发现环
            if (visited[course] == 2) return false; // 已完成检查过
            
            visited[course] = 1;
            for (int next : graph[course]) {
                if (hasCycle(graph, visited, next)) return true;
            }
            visited[course] = 2;
            return false;
        }
    }
}