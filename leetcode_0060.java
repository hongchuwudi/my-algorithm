import java.util.*;

public class leetcode_0060 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: n=3, k=3
        System.out.println("Test 1: n=3, k=3");
        System.out.println(solution.getPermutation(3, 3));
        
        // 测试用例2: n=4, k=9
        System.out.println("Test 2: n=4, k=9");
        System.out.println(solution.getPermutation(4, 9));
        
        // 测试用例3: n=1, k=1
        System.out.println("Test 3: n=1, k=1");
        System.out.println(solution.getPermutation(1, 1));
        
        // 测试用例4: n=2, k=1
        System.out.println("Test 4: n=2, k=1");
        System.out.println(solution.getPermutation(2, 1));
        
        // 测试用例5: n=2, k=2
        System.out.println("Test 5: n=2, k=2");
        System.out.println(solution.getPermutation(2, 2));
    }
}

class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> numbers = new ArrayList<>();
        int[] factorial = new int[n + 1];
        StringBuilder sb = new StringBuilder();
        
        // 计算阶乘
        factorial[0] = 1;
        for (int i = 1; i <= n; i++) {
            factorial[i] = factorial[i - 1] * i;
            numbers.add(i);
        }
        
        // 转换为0-based索引
        k--;
        
        for (int i = 1; i <= n; i++) {
            int index = k / factorial[n - i];
            sb.append(numbers.get(index));
            numbers.remove(index);
            k = k % factorial[n - i];
        }
        
        return sb.toString();
    }
}

// 提交答案
class Submission1 {
    public String getPermutation(int n, int k) {
        List<Integer> numbers = new ArrayList<>();
        int[] factorial = new int[n + 1];
        StringBuilder sb = new StringBuilder();
        factorial[0] = 1;
        for (int i = 1; i <= n; i++) {
            factorial[i] = factorial[i - 1] * i;
            numbers.add(i);
        }
        k--;
        for (int i = 1; i <= n; i++) {
            int index = k / factorial[n - i];
            sb.append(numbers.get(index));
            numbers.remove(index);
            k = k % factorial[n - i];
        }
        return sb.toString();
    }
}