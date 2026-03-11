public class leetcode_0278 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例
        int n = 5;
        System.out.println("输入: n = 5");
        System.out.println("输出: " + solution.firstBadVersion(n));
    }
    
    // 提交代码
    static class Submission1 {
        public int firstBadVersion(int n) {
            int left = 1, right = n;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (isBadVersion(mid)) right = mid;
                else left = mid + 1;
            }
            return left;
        }
        
        private boolean isBadVersion(int version) {
            // 这里是模拟实现，实际题目中会提供
            return version >= 4;
        }
    }
    
    // 解答
    static class Solution {
        public int firstBadVersion(int n) {
            int left = 1, right = n;
            
            // 二分查找
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (isBadVersion(mid)) right = mid;
                else left = mid + 1;
            }
            
            return left;
        }
        
        private boolean isBadVersion(int version) {
            // 这里是模拟实现，实际题目中会提供
            return version >= 4;
        }
    }
}