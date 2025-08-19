import java.util.*;

public class leetcode_0076 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 标准测试
        System.out.println("Test 1: s=\"ADOBECODEBANC\", t=\"ABC\"");
        System.out.println(solution.minWindow("ADOBECODEBANC", "ABC"));
        
        // 测试用例2: 不存在的情况
        System.out.println("Test 2: s=\"a\", t=\"aa\"");
        System.out.println(solution.minWindow("a", "aa"));
        
        // 测试用例3: 完全匹配
        System.out.println("Test 3: s=\"a\", t=\"a\"");
        System.out.println(solution.minWindow("a", "a"));
        
        // 测试用例4: 包含多个匹配
        System.out.println("Test 4: s=\"aa\", t=\"aa\"");
        System.out.println(solution.minWindow("aa", "aa"));
        
        // 测试用例5: 子串在开头
        System.out.println("Test 5: s=\"ABCDEFG\", t=\"ABC\"");
        System.out.println(solution.minWindow("ABCDEFG", "ABC"));
    }
}

class Solution {
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }
        
        // 统计t中各字符的出现次数
        int[] target = new int[128];
        for (char c : t.toCharArray()) {
            target[c]++;
        }
        
        int[] window = new int[128];
        int left = 0;
        int right = 0;
        int count = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;
        
        while (right < s.length()) {
            char c = s.charAt(right);
            window[c]++;
            
            // 如果当前字符在t中且窗口中的数量不超过t中的数量，增加计数
            if (target[c] > 0 && window[c] <= target[c]) {
                count++;
            }
            
            // 当窗口包含所有t中的字符时，尝试缩小窗口
            while (count == t.length()) {
                // 更新最小窗口
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }
                
                // 缩小窗口左边界
                char leftChar = s.charAt(left);
                window[leftChar]--;
                if (target[leftChar] > 0 && window[leftChar] < target[leftChar]) {
                    count--;
                }
                left++;
            }
            
            right++;
        }
        
        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}

// 提交答案
class Submission1 {
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }
        int[] target = new int[128];
        for (char c : t.toCharArray()) {
            target[c]++;
        }
        int[] window = new int[128];
        int left = 0;
        int right = 0;
        int count = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;
        while (right < s.length()) {
            char c = s.charAt(right);
            window[c]++;
            if (target[c] > 0 && window[c] <= target[c]) {
                count++;
            }
            while (count == t.length()) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }
                char leftChar = s.charAt(left);
                window[leftChar]--;
                if (target[leftChar] > 0 && window[leftChar] < target[leftChar]) {
                    count--;
                }
                left++;
            }
            right++;
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}