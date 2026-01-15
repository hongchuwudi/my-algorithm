import java.util.ArrayList;
import java.util.List;

public class leetcode_0254 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int n1 = 12;
        System.out.println("输入: " + n1);
        System.out.println("输出: " + solution.getFactors(n1));
        System.out.println();
        
        // 测试用例2: 质数
        int n2 = 37;
        System.out.println("输入: " + n2);
        System.out.println("输出: " + solution.getFactors(n2));
    }
    
    // 提交代码
    static class Submission1 {
        public List<List<Integer>> getFactors(int n) {
            List<List<Integer>> result = new ArrayList<>();
            backtrack(result, new ArrayList<>(), n, 2);
            return result;
        }
        
        private void backtrack(List<List<Integer>> result, List<Integer> current, int n, int start) {
            if (n == 1) {
                if (current.size() > 1) result.add(new ArrayList<>(current));
                return;
            }
            for (int i = start; i <= n; i++) {
                if (n % i == 0) {
                    current.add(i);
                    backtrack(result, current, n / i, i);
                    current.remove(current.size() - 1);
                }
            }
        }
    }
    
    // 解答
    static class Solution {
        public List<List<Integer>> getFactors(int n) {
            List<List<Integer>> result = new ArrayList<>();
            backtrack(result, new ArrayList<>(), n, 2);
            return result;
        }
        
        private void backtrack(List<List<Integer>> result, List<Integer> current, int n, int start) {
            if (n == 1) {
                if (current.size() > 1) result.add(new ArrayList<>(current));
                return;
            }
            
            for (int i = start; i <= n; i++) {
                if (n % i == 0) {
                    current.add(i);
                    backtrack(result, current, n / i, i);
                    current.remove(current.size() - 1);
                }
            }
        }
    }
}