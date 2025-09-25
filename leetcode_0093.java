import java.util.*;

public class leetcode_0093 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        System.out.println("Test 1: s=\"25525511135\"");
        System.out.println(solution.restoreIpAddresses("25525511135"));
        
        // 测试用例2: 较短的字符串
        System.out.println("Test 2: s=\"0000\"");
        System.out.println(solution.restoreIpAddresses("0000"));
        
        // 测试用例3: 较长的字符串
        System.out.println("Test 3: s=\"101023\"");
        System.out.println(solution.restoreIpAddresses("101023"));
        
        // 测试用例4: 边界值
        System.out.println("Test 4: s=\"010010\"");
        System.out.println(solution.restoreIpAddresses("010010"));
        
        // 测试用例5: 无效输入
        System.out.println("Test 5: s=\"1234567890\"");
        System.out.println(solution.restoreIpAddresses("1234567890"));
    }
}

class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        if (s == null || s.length() < 4 || s.length() > 12) {
            return result;
        }
        backtrack(result, new StringBuilder(), s, 0, 0);
        return result;
    }
    
    private void backtrack(List<String> result, StringBuilder current, String s, int start, int segments) {
        // 终止条件：找到4个段且用完所有字符
        if (segments == 4 && start == s.length()) {
            result.add(current.toString());
            return;
        }
        // 剪枝：剩余字符过多或过少
        if (segments == 4 || start >= s.length()) {
            return;
        }
        
        // 尝试1-3位数字
        for (int i = 1; i <= 3; i++) {
            if (start + i > s.length()) {
                break;
            }
            String segment = s.substring(start, start + i);
            // 检查是否有效：不能以0开头（除非是0本身），且值在0-255之间
            if ((segment.length() > 1 && segment.charAt(0) == '0') || Integer.parseInt(segment) > 255) {
                continue;
            }
            
            int length = current.length();
            if (segments > 0) {
                current.append('.');
            }
            current.append(segment);
            backtrack(result, current, s, start + i, segments + 1);
            current.setLength(length); // 回溯
        }
    }
}

// 提交答案
class Submission1 {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        if (s == null || s.length() < 4 || s.length() > 12) {
            return result;
        }
        backtrack(result, new StringBuilder(), s, 0, 0);
        return result;
    }
    
    private void backtrack(List<String> result, StringBuilder current, String s, int start, int segments) {
        if (segments == 4 && start == s.length()) {
            result.add(current.toString());
            return;
        }
        if (segments == 4 || start >= s.length()) {
            return;
        }
        for (int i = 1; i <= 3; i++) {
            if (start + i > s.length()) {
                break;
            }
            String segment = s.substring(start, start + i);
            if ((segment.length() > 1 && segment.charAt(0) == '0') || Integer.parseInt(segment) > 255) {
                continue;
            }
            int length = current.length();
            if (segments > 0) {
                current.append('.');
            }
            current.append(segment);
            backtrack(result, current, s, start + i, segments + 1);
            current.setLength(length);
        }
    }
}