import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class leetcode_0187 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        
        // 测试用例1: 基本情况
        String s1 = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT";
        System.out.println("输入: " + s1);
        System.out.println("输出: " + solution.findRepeatedDnaSequences(s1));
        System.out.println();
        
        // 测试用例2: 无重复
        String s2 = "AAAAAAAAAAAAA";
        System.out.println("输入: " + s2);
        System.out.println("输出: " + solution.findRepeatedDnaSequences(s2));
        System.out.println();
        
        // 测试用例3: 长度不足10
        String s3 = "AAAAA";
        System.out.println("输入: " + s3);
        System.out.println("输出: " + solution.findRepeatedDnaSequences(s3));
    }
    
    // 提交代码
    static class Submission1 {
        public List<String> findRepeatedDnaSequences(String s) {
            List<String> result = new ArrayList<>();
            if (s.length() < 10) return result;
            
            Map<String, Integer> map = new HashMap<>();
            for (int i = 0; i <= s.length() - 10; i++) {
                String sub = s.substring(i, i + 10);
                map.put(sub, map.getOrDefault(sub, 0) + 1);
            }
            
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                if (entry.getValue() > 1) result.add(entry.getKey());
            }
            
            return result;
        }
    }
    
    // 解答
    static class Solution {
        public List<String> findRepeatedDnaSequences(String s) {
            List<String> result = new ArrayList<>();
            if (s.length() < 10) return result;
            
            // 用哈希表记录每个10长度子串的出现次数
            Map<String, Integer> map = new HashMap<>();
            
            // 遍历所有可能的10长度子串
            for (int i = 0; i <= s.length() - 10; i++) {
                String sub = s.substring(i, i + 10);
                map.put(sub, map.getOrDefault(sub, 0) + 1);
            }
            
            // 找出出现次数大于1的子串
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                if (entry.getValue() > 1) result.add(entry.getKey());
            }
            
            return result;
        }
    }
}