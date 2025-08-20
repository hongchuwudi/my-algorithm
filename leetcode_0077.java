import java.util.*;

public class leetcode_0077 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        System.out.println("Test 1: n=4, k=2");
        System.out.println(solution.combine(4, 2));
        
        // 测试用例2: 边界值
        System.out.println("Test 2: n=1, k=1");
        System.out.println(solution.combine(1, 1));
        
        // 测试用例3: 全部选择
        System.out.println("Test 3: n=3, k=3");
        System.out.println(solution.combine(3, 3));
        
        // 测试用例4: 选择一个
        System.out.println("Test 4: n=5, k=1");
        System.out.println(solution.combine(5, 1));
        
        // 测试用例5: 较大的n
        System.out.println("Test 5: n=5, k=2");
        System.out.println(solution.combine(5, 2));
    }
}

class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), n, k, 1);
        return result;
    }
    
    private void backtrack(List<List<Integer>> result, List<Integer> current, int n, int k, int start) {
        // 终止条件：当前组合长度等于k
        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }
        
        // 从start开始，避免重复
        for (int i = start; i <= n; i++) {
            current.add(i);
            backtrack(result, current, n, k, i + 1);
            current.remove(current.size() - 1); // 回溯
        }
    }
}

// 提交答案
class Submission1 {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), n, k, 1);
        return result;
    }
    
    private void backtrack(List<List<Integer>> result, List<Integer> current, int n, int k, int start) {
        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i = start; i <= n; i++) {
            current.add(i);
            backtrack(result, current, n, k, i + 1);
            current.remove(current.size() - 1);
        }
    }
}