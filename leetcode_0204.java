public class leetcode_0204 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int n1 = 10;
        System.out.println("输入: n = " + n1);
        System.out.println("输出: " + solution.countPrimes(n1));
        System.out.println();
        
        // 测试用例2: 0和1
        int n2 = 1;
        System.out.println("输入: n = " + n2);
        System.out.println("输出: " + solution.countPrimes(n2));
        System.out.println();
        
        // 测试用例3: 较大的数
        int n3 = 20;
        System.out.println("输入: n = " + n3);
        System.out.println("输出: " + solution.countPrimes(n3));
    }
    
    // 提交代码
    static class Submission1 {
        public int countPrimes(int n) {
            if (n <= 2) return 0;
            boolean[] isPrime = new boolean[n];
            for (int i = 2; i < n; i++) isPrime[i] = true;
            
            for (int i = 2; i * i < n; i++) {
                if (isPrime[i]) {
                    for (int j = i * i; j < n; j += i) {
                        isPrime[j] = false;
                    }
                }
            }
            
            int count = 0;
            for (int i = 2; i < n; i++) {
                if (isPrime[i]) count++;
            }
            return count;
        }
    }
    
    // 解答
    static class Solution {
        public int countPrimes(int n) {
            if (n <= 2) return 0;
            
            // 埃拉托斯特尼筛法
            boolean[] isPrime = new boolean[n];
            for (int i = 2; i < n; i++) isPrime[i] = true;
            
            // 从2开始筛选
            for (int i = 2; i * i < n; i++) {
                if (isPrime[i]) {
                    // 将i的倍数标记为非素数
                    for (int j = i * i; j < n; j += i) {
                        isPrime[j] = false;
                    }
                }
            }
            
            // 统计素数个数
            int count = 0;
            for (int i = 2; i < n; i++) {
                if (isPrime[i]) count++;
            }
            return count;
        }
    }
}