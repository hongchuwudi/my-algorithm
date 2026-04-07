public class leetcode_0292 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int n1 = 4;
        System.out.println("输入: " + n1);
        System.out.println("输出: " + solution.canWinNim(n1));
        System.out.println();
        
        // 测试用例2: 边界情况
        int n2 = 5;
        System.out.println("输入: " + n2);
        System.out.println("输出: " + solution.canWinNim(n2));
    }
    
    // 提交代码
    static class Submission1 {
        public boolean canWinNim(int n) {
            return n % 4 != 0;
        }
    }
    
    // 解答
    static class Solution {
        public boolean canWinNim(int n) {
            // 数学规律：当n是4的倍数时，必败；否则必胜
            return n % 4 != 0;
        }
    }
}