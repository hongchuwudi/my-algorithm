import java.util.*;

public class leetcode_0067 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        System.out.println("Test 1: a=\"11\", b=\"1\"");
        System.out.println(solution.addBinary("11", "1"));
        
        // 测试用例2: 进位测试
        System.out.println("Test 2: a=\"1010\", b=\"1011\"");
        System.out.println(solution.addBinary("1010", "1011"));
        
        // 测试用例3: 空字符串
        System.out.println("Test 3: a=\"\", b=\"1\"");
        System.out.println(solution.addBinary("", "1"));
        
        // 测试用例4: 等长
        System.out.println("Test 4: a=\"101\", b=\"110\"");
        System.out.println(solution.addBinary("101", "110"));
        
        // 测试用例5: 全零
        System.out.println("Test 5: a=\"0\", b=\"0\"");
        System.out.println(solution.addBinary("0", "0"));
    }
}

class Solution {
    public String addBinary(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) {
                sum += a.charAt(i--) - '0';
            }
            if (j >= 0) {
                sum += b.charAt(j--) - '0';
            }
            
            sb.append(sum % 2);
            carry = sum / 2;
        }
        
        return sb.reverse().toString();
    }
}

// 提交答案
class Submission1 {
    public String addBinary(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) {
                sum += a.charAt(i--) - '0';
            }
            if (j >= 0) {
                sum += b.charAt(j--) - '0';
            }
            sb.append(sum % 2);
            carry = sum / 2;
        }
        return sb.reverse().toString();
    }
}