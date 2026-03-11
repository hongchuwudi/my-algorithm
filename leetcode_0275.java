public class leetcode_0275 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int[] citations1 = {0, 1, 3, 5, 6};
        System.out.println("输入: [0, 1, 3, 5, 6]");
        System.out.println("输出: " + solution.hIndex(citations1));
        System.out.println();
        
        // 测试用例2: 边界情况
        int[] citations2 = {1, 2, 100};
        System.out.println("输入: [1, 2, 100]");
        System.out.println("输出: " + solution.hIndex(citations2));
    }
    
    // 提交代码
    static class Submission1 {
        public int hIndex(int[] citations) {
            int n = citations.length;
            int left = 0, right = n - 1;
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (citations[mid] == n - mid) return n - mid;
                else if (citations[mid] < n - mid) left = mid + 1;
                else right = mid - 1;
            }
            return n - left;
        }
    }
    
    // 解答
    static class Solution {
        public int hIndex(int[] citations) {
            int n = citations.length;
            int left = 0, right = n - 1;
            
            // 二分查找
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (citations[mid] == n - mid) return n - mid;
                else if (citations[mid] < n - mid) left = mid + 1;
                else right = mid - 1;
            }
            
            return n - left;
        }
    }
}