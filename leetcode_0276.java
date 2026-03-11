public class leetcode_0276 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int n1 = 3, k1 = 2;
        System.out.println("输入: n = 3, k = 2");
        System.out.println("输出: " + solution.numWays(n1, k1));
        System.out.println();
        
        // 测试用例2: 边界情况
        int n2 = 1, k2 = 5;
        System.out.println("输入: n = 1, k = 5");
        System.out.println("输出: " + solution.numWays(n2, k2));
    }
    
    // 提交代码
    static class Submission1 {
        public int numWays(int n, int k) {
            if (n == 0) return 0;
            if (n == 1) return k;
            int same = k, diff = k * (k - 1);
            for (int i = 2; i < n; i++) {
                int temp = diff;
                diff = (same + diff) * (k - 1);
                same = temp;
            }
            return same + diff;
        }
    }
    
    // 解答
    static class Solution {
        public int numWays(int n, int k) {
            if (n == 0) return 0;
            if (n == 1) return k;
            
            // same: 最后两个篱笆颜色相同的情况
            // diff: 最后两个篱笆颜色不同的情况
            int same = k, diff = k * (k - 1);
            
            for (int i = 2; i < n; i++) {
                int temp = diff;
                // 新的diff = (之前的same + 之前的diff) * (k-1)
                diff = (same + diff) * (k - 1);
                // 新的same = 之前的diff
                same = temp;
            }
            
            return same + diff;
        }
    }
}