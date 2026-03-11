import java.util.Arrays;

public class leetcode_0274 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] citations1 = {3, 0, 6, 1, 5};
        System.out.println("输入: [3, 0, 6, 1, 5]");
        System.out.println("输出: " + solution.hIndex(citations1));
        System.out.println();
        
        // 测试用例2: 边界情况
        int[] citations2 = {1, 3, 1};
        System.out.println("输入: [1, 3, 1]");
        System.out.println("输出: " + solution.hIndex(citations2));
    }
    
    // 提交代码
    static class Submission1 {
        public int hIndex(int[] citations) {
            Arrays.sort(citations);
            int n = citations.length;
            for (int i = 0; i < n; i++) {
                if (citations[i] >= n - i) return n - i;
            }
            return 0;
        }
    }
    
    // 解答
    static class Solution {
        public int hIndex(int[] citations) {
            // 排序数组
            Arrays.sort(citations);
            int n = citations.length;
            
            // 从后往前查找最大的h
            for (int i = 0; i < n; i++) {
                if (citations[i] >= n - i) return n - i;
            }
            
            return 0;
        }
    }
}