public class leetcode_0277 {
    public static void main(String[] args) {
        // 测试用例
        int n = 3;
        Solution solution = new Solution();
        System.out.println("输入: n = 3");
        System.out.println("输出: " + solution.findCelebrity(n));
    }
    
    // 提交代码
    static class Submission1 {
        public int findCelebrity(int n) {
            int candidate = 0;
            for (int i = 1; i < n; i++) {
                if (knows(candidate, i)) candidate = i;
            }
            for (int i = 0; i < n; i++) {
                if (i != candidate && (knows(candidate, i) || !knows(i, candidate))) return -1;
            }
            return candidate;
        }
        
        private boolean knows(int a, int b) {
            // 这里是模拟实现，实际题目中会提供
            int[][] matrix = {{1, 1, 0}, {0, 1, 0}, {1, 1, 1}};
            return matrix[a][b] == 1;
        }
    }
    
    // 解答
    static class Solution {
        public int findCelebrity(int n) {
            // 首先找到候选名人
            int candidate = 0;
            for (int i = 1; i < n; i++) {
                if (knows(candidate, i)) candidate = i;
            }
            
            // 验证候选名人
            for (int i = 0; i < n; i++) {
                if (i != candidate && (knows(candidate, i) || !knows(i, candidate))) return -1;
            }
            
            return candidate;
        }
        
        private boolean knows(int a, int b) {
            // 这里是模拟实现，实际题目中会提供
            int[][] matrix = {{1, 1, 0}, {0, 1, 0}, {1, 1, 1}};
            return matrix[a][b] == 1;
        }
    }
}