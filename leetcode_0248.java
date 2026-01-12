import java.util.ArrayList;
import java.util.List;

public class leetcode_0248 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String low1 = "50", high1 = "100";
        System.out.println("输入: low = \"" + low1 + "\", high = \"" + high1 + "\"");
        System.out.println("输出: " + solution.strobogrammaticInRange(low1, high1));
        System.out.println();
        
        // 测试用例2: 包含边界值
        String low2 = "1", high2 = "1";
        System.out.println("输入: low = \"" + low2 + "\", high = \"" + high2 + "\"");
        System.out.println("输出: " + solution.strobogrammaticInRange(low2, high2));
    }
    
    // 提交代码
    static class Submission1 {
        public int strobogrammaticInRange(String low, String high) {
            int count = 0;
            for (int i = low.length(); i <= high.length(); i++) {
                List<String> list = helper(i, i);
                for (String s : list) {
                    if ((i == low.length() && s.compareTo(low) < 0) || (i == high.length() && s.compareTo(high) > 0)) continue;
                    count++;
                }
            }
            return count;
        }
        
        private List<String> helper(int n, int m) {
            if (n == 0) return new ArrayList<>(List.of(""));
            if (n == 1) return new ArrayList<>(List.of("0", "1", "8"));
            
            List<String> list = helper(n - 2, m);
            List<String> result = new ArrayList<>();
            
            for (String s : list) {
                if (n != m) result.add("0" + s + "0");
                result.add("1" + s + "1");
                result.add("6" + s + "9");
                result.add("8" + s + "8");
                result.add("9" + s + "6");
            }
            
            return result;
        }
    }
    
    // 解答
    static class Solution {
        public int strobogrammaticInRange(String low, String high) {
            int count = 0;
            // 遍历所有长度在[low.length(), high.length()]之间的数
            for (int i = low.length(); i <= high.length(); i++) {
                List<String> list = helper(i, i);
                for (String s : list) {
                    // 检查是否在[low, high]范围内
                    if ((i == low.length() && s.compareTo(low) < 0) || (i == high.length() && s.compareTo(high) > 0)) continue;
                    count++;
                }
            }
            return count;
        }
        
        private List<String> helper(int n, int m) {
            if (n == 0) return new ArrayList<>(List.of(""));
            if (n == 1) return new ArrayList<>(List.of("0", "1", "8"));
            
            List<String> list = helper(n - 2, m);
            List<String> result = new ArrayList<>();
            
            for (String s : list) {
                if (n != m) result.add("0" + s + "0");
                result.add("1" + s + "1");
                result.add("6" + s + "9");
                result.add("8" + s + "8");
                result.add("9" + s + "6");
            }
            
            return result;
        }
    }
}