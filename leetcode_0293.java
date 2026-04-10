import java.util.ArrayList;
import java.util.List;

public class leetcode_0293 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例
        String s = "++++";
        System.out.println("输入: \"++++\"");
        System.out.println("输出: " + solution.generatePossibleNextMoves(s));
    }
    
    // 提交代码
    static class Submission1 {
        public List<String> generatePossibleNextMoves(String s) {
            List<String> result = new ArrayList<>();
            char[] chars = s.toCharArray();
            for (int i = 0; i < chars.length - 1; i++) {
                if (chars[i] == '+' && chars[i + 1] == '+') {
                    chars[i] = '-';
                    chars[i + 1] = '-';
                    result.add(new String(chars));
                    chars[i] = '+';
                    chars[i + 1] = '+';
                }
            }
            return result;
        }
    }
    
    // 解答
    static class Solution {
        public List<String> generatePossibleNextMoves(String s) {
            List<String> result = new ArrayList<>();
            char[] chars = s.toCharArray();
            
            // 遍历字符串，寻找连续的两个'+'
            for (int i = 0; i < chars.length - 1; i++) {
                if (chars[i] == '+' && chars[i + 1] == '+') {
                    // 翻转
                    chars[i] = '-';
                    chars[i + 1] = '-';
                    result.add(new String(chars));
                    // 恢复
                    chars[i] = '+';
                    chars[i + 1] = '+';
                }
            }
            
            return result;
        }
    }
}