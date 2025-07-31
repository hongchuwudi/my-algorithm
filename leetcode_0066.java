import java.util.*;

public class leetcode_0066 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        int[] digits1 = {1, 2, 3};
        System.out.println("Test 1: [1,2,3]");
        System.out.println(Arrays.toString(solution.plusOne(digits1)));
        
        // 测试用例2: 末尾有9
        int[] digits2 = {1, 2, 9};
        System.out.println("Test 2: [1,2,9]");
        System.out.println(Arrays.toString(solution.plusOne(digits2)));
        
        // 测试用例3: 全9
        int[] digits3 = {9, 9, 9};
        System.out.println("Test 3: [9,9,9]");
        System.out.println(Arrays.toString(solution.plusOne(digits3)));
        
        // 测试用例4: 单个元素
        int[] digits4 = {9};
        System.out.println("Test 4: [9]");
        System.out.println(Arrays.toString(solution.plusOne(digits4)));
        
        // 测试用例5: 零
        int[] digits5 = {0};
        System.out.println("Test 5: [0]");
        System.out.println(Arrays.toString(solution.plusOne(digits5)));
    }
}

class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        
        // 从最后一位开始处理
        for (int i = n - 1; i >= 0; i--) {
            // 如果当前位不是9，直接加1返回
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            // 如果是9，设置为0，继续处理前一位
            digits[i] = 0;
        }
        
        // 如果所有位都是9，需要扩展数组
        int[] newDigits = new int[n + 1];
        newDigits[0] = 1;
        return newDigits;
    }
}

// 提交答案
class Submission1 {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        for (int i = n - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] newDigits = new int[n + 1];
        newDigits[0] = 1;
        return newDigits;
    }
}