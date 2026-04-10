import java.util.HashMap;
import java.util.Map;

public class leetcode_0294 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String s1 = "++++";
        System.out.println("输入: \"++++\"");
        System.out.println("输出: " + solution.canWin(s1));
        System.out.println();
        
        // 测试用例2: 边界情况
        String s2 = "++";
        System.out.println("输入: \"++\"");
        System.out.println("输出: " + solution.canWin(s2));
    }
    
    // 提交代码
    static class Submission1 {
        private Map<String, Boolean> memo = new HashMap<>();
        
        public boolean canWin(String s) {
            if (memo.containsKey(s)) return memo.get(s);
            for (int i = 0; i < s.length() - 1; i++) {
                if (s.charAt(i) == '+' && s.charAt(i + 1) == '+') {
                    String next = s.substring(0, i) + "--" + s.substring(i + 2);
                    if (!canWin(next)) {
                        memo.put(s, true);
                        return true;
                    }
                }
            }
            memo.put(s, false);
            return false;
        }
    }
    
    // 解答
    static class Solution {
        private Map<String, Boolean> memo = new HashMap<>();
        
        public boolean canWin(String s) {
            if (memo.containsKey(s)) return memo.get(s);
            
            // 遍历所有可能的移动
            for (int i = 0; i < s.length() - 1; i++) {
                if (s.charAt(i) == '+' && s.charAt(i + 1) == '+') {
                    // 生成下一个状态
                    String next = s.substring(0, i) + "--" + s.substring(i + 2);
                    // 如果对手不能赢，那么当前玩家能赢
                    if (!canWin(next)) {
                        memo.put(s, true);
                        return true;
                    }
                }
            }
            
            // 没有可移动的位置，当前玩家输
            memo.put(s, false);
            return false;
        }
    }
}