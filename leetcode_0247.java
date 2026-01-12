import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class leetcode_0247 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: n=2
        int n1 = 2;
        System.out.println("输入: n = " + n1);
        System.out.println("输出: " + solution.findStrobogrammatic(n1));
        System.out.println();
        
        // 测试用例2: n=3
        int n2 = 3;
        System.out.println("输入: n = " + n2);
        System.out.println("输出: " + solution.findStrobogrammatic(n2));
    }
    
    // 提交代码
    static class Submission1 {
        public List<String> findStrobogrammatic(int n) {
            return helper(n, n);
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
        public List<String> findStrobogrammatic(int n) {
            return helper(n, n);
        }
        
        private List<String> helper(int n, int m) {
            if (n == 0) return new ArrayList<>(List.of(""));
            if (n == 1) return new ArrayList<>(List.of("0", "1", "8"));
            
            List<String> list = helper(n - 2, m);
            List<String> result = new ArrayList<>();
            
            for (String s : list) {
                // 当n != m时，说明不是最外层，可以添加0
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