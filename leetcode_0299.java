public class leetcode_0299 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String secret1 = "1807";
        String guess1 = "7810";
        System.out.println("输入: secret = \"1807\", guess = \"7810\"");
        System.out.println("输出: " + solution.getHint(secret1, guess1));
        System.out.println();
        
        // 测试用例2: 边界情况
        String secret2 = "1123";
        String guess2 = "0111";
        System.out.println("输入: secret = \"1123\", guess = \"0111\"");
        System.out.println("输出: " + solution.getHint(secret2, guess2));
    }
    
    // 提交代码
    static class Submission1 {
        public String getHint(String secret, String guess) {
            int bulls = 0, cows = 0;
            int[] count = new int[10];
            for (int i = 0; i < secret.length(); i++) {
                int s = secret.charAt(i) - '0';
                int g = guess.charAt(i) - '0';
                if (s == g) {
                    bulls++;
                } else {
                    if (count[s] < 0) cows++;
                    if (count[g] > 0) cows++;
                    count[s]++;
                    count[g]--;
                }
            }
            return bulls + "A" + cows + "B";
        }
    }
    
    // 解答
    static class Solution {
        public String getHint(String secret, String guess) {
            int bulls = 0, cows = 0;
            int[] count = new int[10];
            
            for (int i = 0; i < secret.length(); i++) {
                int s = secret.charAt(i) - '0';
                int g = guess.charAt(i) - '0';
                
                if (s == g) {
                    // 数字和位置都正确，bulls++
                    bulls++;
                } else {
                    // 检查是否在之前的猜测中出现过
                    if (count[s] < 0) cows++;
                    // 检查是否在之前的秘密中出现过
                    if (count[g] > 0) cows++;
                    // 更新计数
                    count[s]++;
                    count[g]--;
                }
            }
            
            return bulls + "A" + cows + "B";
        }
    }
}