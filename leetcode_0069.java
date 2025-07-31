import java.util.*;

public class leetcode_0069 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        System.out.println("Test 1: x=4");
        System.out.println(solution.mySqrt(4));
        
        // 测试用例2: 非完全平方数
        System.out.println("Test 2: x=8");
        System.out.println(solution.mySqrt(8));
        
        // 测试用例3: 零
        System.out.println("Test 3: x=0");
        System.out.println(solution.mySqrt(0));
        
        // 测试用例4: 大数字
        System.out.println("Test 4: x=2147395599");
        System.out.println(solution.mySqrt(2147395599));
        
        // 测试用例5: 1
        System.out.println("Test 5: x=1");
        System.out.println(solution.mySqrt(1));
    }
}

class Solution {
    public int mySqrt(int x) {
        if (x == 0) return 0;
        if (x == 1) return 1;
        
        int left = 1;
        int right = x;
        int result = 0;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            // 避免溢出，使用除法而不是乘法
            if (mid <= x / mid) {
                result = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return result;
    }
}

// 提交答案
class Submission1 {
    public int mySqrt(int x) {
        if (x == 0) return 0;
        if (x == 1) return 1;
        int left = 1;
        int right = x;
        int result = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (mid <= x / mid) {
                result = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return result;
    }
}