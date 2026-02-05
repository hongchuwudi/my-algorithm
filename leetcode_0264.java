public class leetcode_0264 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int n1 = 10;
        System.out.println("输入: " + n1);
        System.out.println("输出: " + solution.nthUglyNumber(n1));
    }
    
    // 提交代码
    static class Submission1 {
        public int nthUglyNumber(int n) {
            int[] ugly = new int[n];
            ugly[0] = 1;
            int i2 = 0, i3 = 0, i5 = 0;
            int next2 = 2, next3 = 3, next5 = 5;
            for (int i = 1; i < n; i++) {
                int min = Math.min(Math.min(next2, next3), next5);
                ugly[i] = min;
                if (min == next2) next2 = 2 * ugly[++i2];
                if (min == next3) next3 = 3 * ugly[++i3];
                if (min == next5) next5 = 5 * ugly[++i5];
            }
            return ugly[n-1];
        }
    }
    
    // 解答
    static class Solution {
        public int nthUglyNumber(int n) {
            // 初始化丑数数组
            int[] ugly = new int[n];
            ugly[0] = 1;
            
            // 三个指针分别对应2、3、5的倍数
            int i2 = 0, i3 = 0, i5 = 0;
            int next2 = 2, next3 = 3, next5 = 5;
            
            for (int i = 1; i < n; i++) {
                // 选择最小的下一个丑数
                int min = Math.min(Math.min(next2, next3), next5);
                ugly[i] = min;
                
                // 更新对应指针
                if (min == next2) next2 = 2 * ugly[++i2];
                if (min == next3) next3 = 3 * ugly[++i3];
                if (min == next5) next5 = 5 * ugly[++i5];
            }
            
            return ugly[n-1];
        }
    }
}