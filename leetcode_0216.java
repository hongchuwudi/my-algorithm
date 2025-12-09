import java.util.ArrayList;
import java.util.List;

public class leetcode_0216 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        int k1 = 3, n1 = 7;
        System.out.println("输入: k = " + k1 + ", n = " + n1);
        System.out.println("输出: " + solution.combinationSum3(k1, n1));
        System.out.println();
        
        // 测试用例2: 另一个情况
        int k2 = 3, n2 = 9;
        System.out.println("输入: k = " + k2 + ", n = " + n2);
        System.out.println("输出: " + solution.combinationSum3(k2, n2));
        System.out.println();
        
        // 测试用例3: 无结果
        int k3 = 4, n3 = 1;
        System.out.println("输入: k = " + k3 + ", n = " + n3);
        System.out.println("输出: " + solution.combinationSum3(k3, n3));
    }
    
    // 提交代码
    static class Submission1 {
        public List<List<Integer>> combinationSum3(int k, int n) {
            List<List<Integer>> result = new ArrayList<>();
            backtrack(result, new ArrayList<>(), k, n, 1);
            return result;
        }
        
        private void backtrack(List<List<Integer>> result, List<Integer> current, int k, int n, int start) {
            if (current.size() == k) {
                if (n == 0) result.add(new ArrayList<>(current));
                return;
            }
            for (int i = start; i <= 9; i++) {
                if (i > n) break;
                current.add(i);
                backtrack(result, current, k, n - i, i + 1);
                current.remove(current.size() - 1);
            }
        }
    }
    
    // 解答
    static class Solution {
        public List<List<Integer>> combinationSum3(int k, int n) {
            List<List<Integer>> result = new ArrayList<>();
            backtrack(result, new ArrayList<>(), k, n, 1);
            return result;
        }
        
        private void backtrack(List<List<Integer>> result, List<Integer> current, int k, int n, int start) {
            // 终止条件：已经选了k个数
            if (current.size() == k) {
                if (n == 0) result.add(new ArrayList<>(current));
                return;
            }
            
            // 从start开始遍历，避免重复
            for (int i = start; i <= 9; i++) {
                if (i > n) break; // 剪枝，i大于剩余值时停止
                current.add(i);
                backtrack(result, current, k, n - i, i + 1);
                current.remove(current.size() - 1); // 回溯
            }
        }
    }
}