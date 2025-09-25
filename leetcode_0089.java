import java.util.*;

public class leetcode_0089 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        System.out.println("Test 1: n=2");
        System.out.println(solution.grayCode(2));
        
        // 测试用例2: 边界值
        System.out.println("Test 2: n=0");
        System.out.println(solution.grayCode(0));
        
        // 测试用例3: 较大值
        System.out.println("Test 3: n=3");
        System.out.println(solution.grayCode(3));
        
        // 测试用例4: n=1
        System.out.println("Test 4: n=1");
        System.out.println(solution.grayCode(1));
        
        // 测试用例5: n=4
        System.out.println("Test 5: n=4");
        System.out.println(solution.grayCode(4));
    }
}

class Solution {
    public List<Integer> grayCode(int n) {
        List<Integer> result = new ArrayList<>();
        // 生成2^n个格雷码
        for (int i = 0; i < (1 << n); i++) {
            // 格雷码的计算公式: i ^ (i >> 1)
            result.add(i ^ (i >> 1));
        }
        return result;
    }
}

// 提交答案
class Submission1 {
    public List<Integer> grayCode(int n) {
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < (1 << n); i++) {
            result.add(i ^ (i >> 1));
        }
        return result;
    }
}